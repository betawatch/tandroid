// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e9a {
    public final uye a;
    public final dkf b;

    public e9a(uye uyeVar, dkf dkfVar) {
        uyeVar.getClass();
        dkfVar.getClass();
        this.a = uyeVar;
        this.b = dkfVar;
    }

    public final x8a a(x8a x8aVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = yab.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (x8aVar == null || (str = x8aVar.b) == null) ? lowerCase : str;
        int i = x8aVar != null ? x8aVar.c + 1 : 0;
        this.a.getClass();
        return new x8a(lowerCase, str2, i, uye.a().b);
    }
}
