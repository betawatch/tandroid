// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eha {
    public final mzb a;
    public final skc b;

    public eha(mzb mzbVar, skc skcVar) {
        mzbVar.getClass();
        skcVar.getClass();
        this.a = mzbVar;
        this.b = skcVar;
    }

    public final xga a(xga xgaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = dlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (xgaVar == null || (str = xgaVar.b) == null) ? lowerCase : str;
        int i = xgaVar != null ? xgaVar.c + 1 : 0;
        this.a.getClass();
        return new xga(lowerCase, str2, i, mzb.a().b);
    }
}
