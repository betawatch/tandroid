// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mfa {
    public final oxb a;
    public final wic b;

    public mfa(oxb oxbVar, wic wicVar) {
        oxbVar.getClass();
        wicVar.getClass();
        this.a = oxbVar;
        this.b = wicVar;
    }

    public final ffa a(ffa ffaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = ijb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (ffaVar == null || (str = ffaVar.b) == null) ? lowerCase : str;
        int i = ffaVar != null ? ffaVar.c + 1 : 0;
        this.a.getClass();
        return new ffa(lowerCase, str2, i, oxb.a().b);
    }
}
