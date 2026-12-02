// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
