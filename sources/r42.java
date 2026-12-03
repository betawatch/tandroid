// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r42 extends v86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r42(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // v86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c52 c52Var = (c52) this.r.V;
        return cn9.f(56.0f, c52Var.K.getPaddingTop() - c52Var.d.T.c, k);
    }

    @Override // v86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
