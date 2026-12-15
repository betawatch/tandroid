// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fja {
    public final b2c a;
    public final fnc b;

    public fja(b2c b2cVar, fnc fncVar) {
        b2cVar.getClass();
        fncVar.getClass();
        this.a = b2cVar;
        this.b = fncVar;
    }

    public final yia a(yia yiaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (yiaVar == null || (str = yiaVar.b) == null) ? lowerCase : str;
        int i = yiaVar != null ? yiaVar.c + 1 : 0;
        this.a.getClass();
        return new yia(lowerCase, str2, i, b2c.a().b);
    }
}
