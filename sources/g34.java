// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g34 extends p5b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ h34 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g34(h34 h34Var, Context context, int i, wqb wqbVar, int i2) {
        super(i, wqbVar, context);
        this.I3 = h34Var;
        this.H3 = i2;
    }

    @Override // p5b
    public final boolean D1() {
        return ga6.e(8200);
    }

    @Override // p5b
    public final void J1(int i) {
        g14 g14Var;
        y14 y14Var;
        super.J1(i);
        h34 h34Var = this.I3;
        t34 t34Var = h34Var.H;
        g34 g34Var = h34Var.r;
        boolean z = g34Var.getSelectedCategory() == null;
        int i2 = t34.U2;
        t34Var.L(z);
        byte b = this.H3;
        if (b == 1 && (y14Var = t34Var.J) != null) {
            y14Var.n(g34Var.getSelectedCategory() == null);
        } else if (b == 0 && (g14Var = t34Var.C0) != null) {
            g14Var.p0 = g34Var.getSelectedCategory() == null;
            g14Var.invalidate();
        }
        h34Var.g(false);
    }
}
