// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s14 extends l0b {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ yz3 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s14(yz3 yz3Var, Context context, int i, ave aveVar, int i2) {
        super(i, aveVar, context);
        this.L3 = yz3Var;
        this.K3 = i2;
    }

    @Override // l0b
    public final boolean K1() {
        return a3i.e(8200);
    }

    @Override // l0b
    public final void Q1(int i) {
        f04 f04Var;
        ex3 ex3Var;
        super.Q1(i);
        yz3 yz3Var = this.L3;
        d24 d24Var = yz3Var.K;
        s14 s14Var = yz3Var.r;
        boolean z = s14Var.getSelectedCategory() == null;
        int i2 = d24.W2;
        d24Var.L(z);
        byte b = this.K3;
        if (b == 1 && (ex3Var = d24Var.M) != null) {
            ex3Var.n(s14Var.getSelectedCategory() == null);
        } else if (b == 0 && (f04Var = d24Var.F0) != null) {
            f04Var.s0 = s14Var.getSelectedCategory() == null;
            f04Var.invalidate();
        }
        yz3Var.g(false);
    }
}
