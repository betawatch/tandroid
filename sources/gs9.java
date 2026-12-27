// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gs9 extends hs9 {
    public final dj9 f;
    public final d79 h;

    public gs9(bx4 bx4Var, r06 r06Var, pga pgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(bx4Var, r06Var, pgaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((pj0) r06Var.get(0)).a);
        long j = pgaVar.e;
        dj9 dj9Var = j <= 0 ? null : new dj9(pgaVar.d, j, null);
        this.f = dj9Var;
        this.h = dj9Var == null ? new d79(new dj9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // hs9
    public final String a() {
        return null;
    }

    @Override // hs9
    public final fb3 b() {
        return this.h;
    }

    @Override // hs9
    public final dj9 c() {
        return this.f;
    }
}
