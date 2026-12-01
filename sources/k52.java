// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k52 extends c86 {
    public final /* synthetic */ l32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k52(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override // c86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        p52 p52Var = (p52) this.r.V;
        return k - (p52Var.g0.getPaddingTop() - (p52Var.I0 - p52Var.H0));
    }

    @Override // c86
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
