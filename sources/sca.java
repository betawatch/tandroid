// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sca {
    public final uub a;
    public final xfc b;

    public sca(uub uubVar, xfc xfcVar) {
        uubVar.getClass();
        xfcVar.getClass();
        this.a = uubVar;
        this.b = xfcVar;
    }

    public final lca a(lca lcaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = mgb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (lcaVar == null || (str = lcaVar.b) == null) ? lowerCase : str;
        int i = lcaVar != null ? lcaVar.c + 1 : 0;
        this.a.getClass();
        return new lca(uub.a().b, lowerCase, str2, i);
    }
}
