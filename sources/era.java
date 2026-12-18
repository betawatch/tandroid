// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class era {
    public final lac a;
    public final ewc b;

    public era(lac lacVar, ewc ewcVar) {
        lacVar.getClass();
        ewcVar.getClass();
        this.a = lacVar;
        this.b = ewcVar;
    }

    public final xqa a(xqa xqaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = kvb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (xqaVar == null || (str = xqaVar.b) == null) ? lowerCase : str;
        int i = xqaVar != null ? xqaVar.c + 1 : 0;
        this.a.getClass();
        return new xqa(lowerCase, str2, i, lac.a().b);
    }
}
