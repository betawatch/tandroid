// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n24 extends o6b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ o24 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n24(o24 o24Var, Context context, int i, trb trbVar, int i2) {
        super(i, trbVar, context);
        this.I3 = o24Var;
        this.H3 = i2;
    }

    @Override // o6b
    public final boolean E1() {
        return oa6.e(8200);
    }

    @Override // o6b
    public final void K1(int i) {
        n04 n04Var;
        f14 f14Var;
        super.K1(i);
        o24 o24Var = this.I3;
        a34 a34Var = o24Var.H;
        n24 n24Var = o24Var.r;
        boolean z = n24Var.getSelectedCategory() == null;
        int i2 = a34.U2;
        a34Var.L(z);
        byte b = this.H3;
        if (b == 1 && (f14Var = a34Var.J) != null) {
            f14Var.n(n24Var.getSelectedCategory() == null);
        } else if (b == 0 && (n04Var = a34Var.C0) != null) {
            n04Var.p0 = n24Var.getSelectedCategory() == null;
            n04Var.invalidate();
        }
        o24Var.g(false);
    }
}
