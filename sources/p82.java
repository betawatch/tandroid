// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p82 extends ub6 {
    public final /* synthetic */ x32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override // ub6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        t82 t82Var = (t82) this.r.V;
        return g59.f(8.0f, t82Var.O.getPaddingTop() - t82Var.d.W.c, k);
    }

    @Override // ub6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
