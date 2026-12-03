// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dh9 extends eh9 {
    public final w79 f;
    public final xt8 h;

    public dh9(cr4 cr4Var, is5 is5Var, w4a w4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cr4Var, is5Var, w4aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((uh0) is5Var.get(0)).a);
        long j = w4aVar.e;
        w79 w79Var = j <= 0 ? null : new w79(w4aVar.d, j, null);
        this.f = w79Var;
        this.h = w79Var == null ? new xt8(new w79(0L, -1L, null), (byte) 17) : null;
    }

    @Override // eh9
    public final String a() {
        return null;
    }

    @Override // eh9
    public final i83 b() {
        return this.h;
    }

    @Override // eh9
    public final w79 c() {
        return this.f;
    }
}
