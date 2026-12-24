// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a54 extends neb {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ b54 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a54(b54 b54Var, Context context, int i, k0c k0cVar, int i2) {
        super(i, k0cVar, context);
        this.I3 = b54Var;
        this.H3 = i2;
    }

    @Override // neb
    public final boolean J1() {
        return nf6.e(8200);
    }

    @Override // neb
    public final void P1(int i) {
        b34 b34Var;
        t34 t34Var;
        super.P1(i);
        b54 b54Var = this.I3;
        n54 n54Var = b54Var.H;
        a54 a54Var = b54Var.r;
        boolean z = a54Var.getSelectedCategory() == null;
        int i2 = n54.T2;
        n54Var.L(z);
        byte b = this.H3;
        if (b == 1 && (t34Var = n54Var.J) != null) {
            t34Var.n(a54Var.getSelectedCategory() == null);
        } else if (b == 0 && (b34Var = n54Var.C0) != null) {
            b34Var.p0 = a54Var.getSelectedCategory() == null;
            b34Var.invalidate();
        }
        b54Var.g(false);
    }
}
