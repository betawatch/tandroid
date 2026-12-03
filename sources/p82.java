// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p82 extends v86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p82(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // v86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        t82 t82Var = (t82) this.r.V;
        return cn9.f(8.0f, t82Var.L.getPaddingTop() - t82Var.d.T.c, k);
    }

    @Override // v86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
