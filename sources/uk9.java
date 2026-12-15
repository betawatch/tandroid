// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uk9 extends vk9 {
    public final pb9 f;
    public final iv8 h;

    public uk9(hs4 hs4Var, yu5 yu5Var, k8a k8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(hs4Var, yu5Var, k8aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) yu5Var.get(0)).a);
        long j = k8aVar.e;
        pb9 pb9Var = j <= 0 ? null : new pb9(k8aVar.d, j, null);
        this.f = pb9Var;
        this.h = pb9Var == null ? new iv8(new pb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // vk9
    public final String a() {
        return null;
    }

    @Override // vk9
    public final e93 b() {
        return this.h;
    }

    @Override // vk9
    public final pb9 d() {
        return this.f;
    }
}
