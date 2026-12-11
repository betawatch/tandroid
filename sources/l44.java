// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l44 extends abb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ m44 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l44(m44 m44Var, Context context, int i, ewb ewbVar, int i2) {
        super(i, ewbVar, context);
        this.J3 = m44Var;
        this.I3 = i2;
    }

    @Override // abb
    public final boolean I1() {
        return ae6.e(8200);
    }

    @Override // abb
    public final void O1(int i) {
        l24 l24Var;
        d34 d34Var;
        super.O1(i);
        m44 m44Var = this.J3;
        y44 y44Var = m44Var.H;
        l44 l44Var = m44Var.r;
        boolean z = l44Var.getSelectedCategory() == null;
        int i2 = y44.U2;
        y44Var.M(z);
        byte b = this.I3;
        if (b == 1 && (d34Var = y44Var.J) != null) {
            d34Var.n(l44Var.getSelectedCategory() == null);
        } else if (b == 0 && (l24Var = y44Var.C0) != null) {
            l24Var.p0 = l44Var.getSelectedCategory() == null;
            l24Var.invalidate();
        }
        m44Var.g(false);
    }
}
