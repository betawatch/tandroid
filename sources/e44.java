// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e44 extends m8b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ f44 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e44(f44 f44Var, Context context, int i, rtb rtbVar, int i2) {
        super(i, rtbVar, context);
        this.I3 = f44Var;
        this.H3 = i2;
    }

    @Override // m8b
    public final boolean I1() {
        return fc6.e(8200);
    }

    @Override // m8b
    public final void O1(int i) {
        e24 e24Var;
        w24 w24Var;
        super.O1(i);
        f44 f44Var = this.I3;
        r44 r44Var = f44Var.H;
        e44 e44Var = f44Var.r;
        boolean z = e44Var.getSelectedCategory() == null;
        int i2 = r44.U2;
        r44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (w24Var = r44Var.J) != null) {
            w24Var.n(e44Var.getSelectedCategory() == null);
        } else if (b == 0 && (e24Var = r44Var.C0) != null) {
            e24Var.p0 = e44Var.getSelectedCategory() == null;
            e24Var.invalidate();
        }
        f44Var.g(false);
    }
}
