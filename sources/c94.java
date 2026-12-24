// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c94 extends imb {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ d94 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c94(d94 d94Var, Context context, int i, h8c h8cVar, int i2) {
        super(i, h8cVar, context);
        this.L3 = d94Var;
        this.K3 = i2;
    }

    @Override // imb
    public final boolean J1() {
        return ol6.e(8200);
    }

    @Override // imb
    public final void P1(int i) {
        d74 d74Var;
        v74 v74Var;
        super.P1(i);
        d94 d94Var = this.L3;
        p94 p94Var = d94Var.K;
        c94 c94Var = d94Var.r;
        boolean z = c94Var.getSelectedCategory() == null;
        int i2 = p94.W2;
        p94Var.L(z);
        byte b = this.K3;
        if (b == 1 && (v74Var = p94Var.M) != null) {
            v74Var.n(c94Var.getSelectedCategory() == null);
        } else if (b == 0 && (d74Var = p94Var.F0) != null) {
            d74Var.s0 = c94Var.getSelectedCategory() == null;
            d74Var.invalidate();
        }
        d94Var.g(false);
    }
}
