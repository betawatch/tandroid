// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k34 extends t7b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ l34 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k34(l34 l34Var, Context context, int i, ysb ysbVar, int i2) {
        super(i, ysbVar, context);
        this.I3 = l34Var;
        this.H3 = i2;
    }

    @Override // t7b
    public final boolean H1() {
        return mb6.e(8200);
    }

    @Override // t7b
    public final void N1(int i) {
        k14 k14Var;
        c24 c24Var;
        super.N1(i);
        l34 l34Var = this.I3;
        x34 x34Var = l34Var.H;
        k34 k34Var = l34Var.r;
        boolean z = k34Var.getSelectedCategory() == null;
        int i2 = x34.U2;
        x34Var.M(z);
        byte b = this.H3;
        if (b == 1 && (c24Var = x34Var.J) != null) {
            c24Var.n(k34Var.getSelectedCategory() == null);
        } else if (b == 0 && (k14Var = x34Var.C0) != null) {
            k14Var.p0 = k34Var.getSelectedCategory() == null;
            k14Var.invalidate();
        }
        l34Var.g(false);
    }
}
