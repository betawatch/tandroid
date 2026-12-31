// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l34 extends l5b {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ o14 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l34(o14 o14Var, Context context, int i, wue wueVar, int i2) {
        super(i, wueVar, context);
        this.L3 = o14Var;
        this.K3 = i2;
    }

    @Override // l5b
    public final boolean K1() {
        return a3i.e(8200);
    }

    @Override // l5b
    public final void Q1(int i) {
        v14 v14Var;
        ry3 ry3Var;
        super.Q1(i);
        o14 o14Var = this.L3;
        w34 w34Var = o14Var.K;
        l34 l34Var = o14Var.r;
        boolean z = l34Var.getSelectedCategory() == null;
        int i2 = w34.W2;
        w34Var.K(z);
        byte b = this.K3;
        if (b == 1 && (ry3Var = w34Var.M) != null) {
            ry3Var.n(l34Var.getSelectedCategory() == null);
        } else if (b == 0 && (v14Var = w34Var.F0) != null) {
            v14Var.s0 = l34Var.getSelectedCategory() == null;
            v14Var.invalidate();
        }
        o14Var.g(false);
    }
}
