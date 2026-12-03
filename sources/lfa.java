// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lfa {
    public final oxb a;
    public final vic b;

    public lfa(oxb oxbVar, vic vicVar) {
        oxbVar.getClass();
        vicVar.getClass();
        this.a = oxbVar;
        this.b = vicVar;
    }

    public final efa a(efa efaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = hjb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (efaVar == null || (str = efaVar.b) == null) ? lowerCase : str;
        int i = efaVar != null ? efaVar.c + 1 : 0;
        this.a.getClass();
        return new efa(lowerCase, str2, i, oxb.a().b);
    }
}
