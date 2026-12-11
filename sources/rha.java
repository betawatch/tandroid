// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rha {
    public final b0c a;
    public final dlc b;

    public rha(b0c b0cVar, dlc dlcVar) {
        b0cVar.getClass();
        dlcVar.getClass();
        this.a = b0cVar;
        this.b = dlcVar;
    }

    public final kha a(kha khaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = ulb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (khaVar == null || (str = khaVar.b) == null) ? lowerCase : str;
        int i = khaVar != null ? khaVar.c + 1 : 0;
        this.a.getClass();
        return new kha(lowerCase, str2, i, b0c.a().b);
    }
}
