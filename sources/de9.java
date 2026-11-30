// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class de9 extends ee9 {
    public final v49 f;
    public final gh9 h;

    public de9(ip4 ip4Var, op5 op5Var, x1a x1aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ip4Var, op5Var, x1aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((xg0) op5Var.get(0)).a);
        long j = x1aVar.e;
        v49 v49Var = j <= 0 ? null : new v49(x1aVar.d, j, null);
        this.f = v49Var;
        this.h = v49Var == null ? new gh9(new v49(0L, -1L, null), (byte) 10) : null;
    }

    @Override // ee9
    public final String a() {
        return null;
    }

    @Override // ee9
    public final s63 b() {
        return this.h;
    }

    @Override // ee9
    public final v49 c() {
        return this.f;
    }
}
