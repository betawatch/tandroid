// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class k52 extends b86 {
    public final /* synthetic */ l32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k52(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override // b86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        p52 p52Var = (p52) this.r.V;
        return k - (p52Var.g0.getPaddingTop() - (p52Var.I0 - p52Var.H0));
    }

    @Override // b86
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
