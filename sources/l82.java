// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l82 extends ob6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // ob6
    public final int k(int i, View view) {
        int i2;
        v82 v82Var = (v82) this.r.V;
        if (v82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (v82Var.h1) {
            k += bm.M(160.0f);
        }
        if (!v82Var.h1) {
            k = ps9.f(7.0f, v82Var.d1 - v82Var.d.T.c, k);
        }
        if (v82Var.h1 && k == 0 && (i2 = v82Var.i1) >= 0) {
            v82Var.z0(i2);
            v82Var.i1 = -1;
        }
        v82Var.h1 = false;
        return k;
    }

    @Override // ob6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
