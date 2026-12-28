// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h54 extends tab {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ h34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h54(h34 h34Var, Context context, int i, wie wieVar, int i2) {
        super(i, wieVar, context);
        this.L3 = h34Var;
        this.K3 = i2;
    }

    @Override // tab
    public final boolean K1() {
        return crh.e(8200);
    }

    @Override // tab
    public final void Q1(int i) {
        o34 o34Var;
        a44 a44Var;
        super.Q1(i);
        h34 h34Var = this.L3;
        t54 t54Var = h34Var.K;
        h54 h54Var = h34Var.r;
        boolean z = h54Var.getSelectedCategory() == null;
        int i2 = t54.W2;
        t54Var.L(z);
        byte b = this.K3;
        if (b == 1 && (a44Var = t54Var.M) != null) {
            a44Var.n(h54Var.getSelectedCategory() == null);
        } else if (b == 0 && (o34Var = t54Var.F0) != null) {
            o34Var.s0 = h54Var.getSelectedCategory() == null;
            o34Var.invalidate();
        }
        h34Var.g(false);
    }
}
