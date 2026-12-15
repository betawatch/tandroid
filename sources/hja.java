// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hja {
    public final d2c a;
    public final inc b;

    public hja(d2c d2cVar, inc incVar) {
        d2cVar.getClass();
        incVar.getClass();
        this.a = d2cVar;
        this.b = incVar;
    }

    public final aja a(aja ajaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = snb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (ajaVar == null || (str = ajaVar.b) == null) ? lowerCase : str;
        int i = ajaVar != null ? ajaVar.c + 1 : 0;
        this.a.getClass();
        return new aja(lowerCase, str2, i, d2c.a().b);
    }
}
