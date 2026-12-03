// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mfa {
    public final pxb a;
    public final wic b;

    public mfa(pxb pxbVar, wic wicVar) {
        pxbVar.getClass();
        wicVar.getClass();
        this.a = pxbVar;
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
        return new ffa(lowerCase, str2, i, pxb.a().b);
    }
}
