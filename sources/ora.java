// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ora {
    public final eud a;
    public final kge b;

    public ora(eud eudVar, kge kgeVar) {
        eudVar.getClass();
        kgeVar.getClass();
        this.a = eudVar;
        this.b = kgeVar;
    }

    public final hra a(hra hraVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = gwb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (hraVar == null || (str = hraVar.b) == null) ? lowerCase : str;
        int i = hraVar != null ? hraVar.c + 1 : 0;
        this.a.getClass();
        return new hra(lowerCase, str2, i, eud.a().b);
    }
}
