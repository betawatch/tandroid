// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nsa {
    public final rvd a;
    public final whe b;

    public nsa(rvd rvdVar, whe wheVar) {
        rvdVar.getClass();
        wheVar.getClass();
        this.a = rvdVar;
        this.b = wheVar;
    }

    public final gsa a(gsa gsaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = exb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (gsaVar == null || (str = gsaVar.b) == null) ? lowerCase : str;
        int i = gsaVar != null ? gsaVar.c + 1 : 0;
        this.a.getClass();
        return new gsa(lowerCase, str2, i, rvd.a().b);
    }
}
