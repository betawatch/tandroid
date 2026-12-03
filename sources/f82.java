// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f82 extends v86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // v86
    public final int k(int i, View view) {
        int i2;
        o82 o82Var = (o82) this.r.V;
        if (o82Var.h1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (o82Var.h1) {
            k += ol.M(160.0f);
        }
        if (!o82Var.h1) {
            k = cn9.f(7.0f, o82Var.d1 - o82Var.d.T.c, k);
        }
        if (o82Var.h1 && k == 0 && (i2 = o82Var.i1) >= 0) {
            o82Var.y0(i2);
            o82Var.i1 = -1;
        }
        o82Var.h1 = false;
        return k;
    }

    @Override // v86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
