// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dla {
    public final q4c a;
    public final iqc b;

    public dla(q4c q4cVar, iqc iqcVar) {
        q4cVar.getClass();
        iqcVar.getClass();
        this.a = q4cVar;
        this.b = iqcVar;
    }

    public final wka a(wka wkaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = rpb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (wkaVar == null || (str = wkaVar.b) == null) ? lowerCase : str;
        int i = wkaVar != null ? wkaVar.c + 1 : 0;
        this.a.getClass();
        return new wka(lowerCase, str2, i, q4c.a().b);
    }
}
