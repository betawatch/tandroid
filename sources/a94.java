// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a94 extends jlb {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ b94 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a94(b94 b94Var, Context context, int i, z6c z6cVar, int i2) {
        super(i, z6cVar, context);
        this.L3 = b94Var;
        this.K3 = i2;
    }

    @Override // jlb
    public final boolean K1() {
        return ml6.e(8200);
    }

    @Override // jlb
    public final void Q1(int i) {
        b74 b74Var;
        t74 t74Var;
        super.Q1(i);
        b94 b94Var = this.L3;
        n94 n94Var = b94Var.K;
        a94 a94Var = b94Var.r;
        boolean z = a94Var.getSelectedCategory() == null;
        int i2 = n94.W2;
        n94Var.L(z);
        byte b = this.K3;
        if (b == 1 && (t74Var = n94Var.M) != null) {
            t74Var.n(a94Var.getSelectedCategory() == null);
        } else if (b == 0 && (b74Var = n94Var.F0) != null) {
            b74Var.s0 = a94Var.getSelectedCategory() == null;
            b74Var.invalidate();
        }
        b94Var.g(false);
    }
}
