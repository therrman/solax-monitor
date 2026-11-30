package cz.solax.monitor.data

/**
 * Uložená nabíječka. Adresu přiděluje DHCP a může se změnit, sériové číslo ne -
 * podle něj se nabíječka po změně adresy v síti znovu dohledá.
 * [serial] je null u ručně zadané adresy, dokud se nabíječka poprvé nepřečte.
 */
data class Charger(val host: String, val serial: String? = null) {

    val storage: String get() = if (serial == null) host else "$host|$serial"

    companion object {
        fun parse(line: String): Charger? {
            val parts = line.trim().split('|')
            val host = parts[0].trim()
            if (host.isEmpty()) return null
            return Charger(host, parts.getOrNull(1)?.trim()?.ifEmpty { null })
        }
    }
}
