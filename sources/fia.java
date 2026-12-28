// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fia {
    public final tme a;
    public final j8f b;

    public fia(tme tmeVar, j8f j8fVar) {
        tmeVar.getClass();
        j8fVar.getClass();
        this.a = tmeVar;
        this.b = j8fVar;
    }

    public final yha a(yha yhaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (yhaVar == null || (str = yhaVar.b) == null) ? lowerCase : str;
        int i = yhaVar != null ? yhaVar.c + 1 : 0;
        this.a.getClass();
        return new yha(lowerCase, str2, i, tme.a().b);
    }
}
