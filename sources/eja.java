// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eja {
    public final z1c a;
    public final dnc b;

    public eja(z1c z1cVar, dnc dncVar) {
        z1cVar.getClass();
        dncVar.getClass();
        this.a = z1cVar;
        this.b = dncVar;
    }

    public final xia a(xia xiaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = nnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (xiaVar == null || (str = xiaVar.b) == null) ? lowerCase : str;
        int i = xiaVar != null ? xiaVar.c + 1 : 0;
        this.a.getClass();
        return new xia(lowerCase, str2, i, z1c.a().b);
    }
}
