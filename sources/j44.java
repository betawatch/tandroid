// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j44 extends jab {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ k44 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j44(k44 k44Var, Context context, int i, nvb nvbVar, int i2) {
        super(i, nvbVar, context);
        this.J3 = k44Var;
        this.I3 = i2;
    }

    @Override // jab
    public final boolean I1() {
        return wc6.e(8200);
    }

    @Override // jab
    public final void O1(int i) {
        j24 j24Var;
        b34 b34Var;
        super.O1(i);
        k44 k44Var = this.J3;
        w44 w44Var = k44Var.H;
        j44 j44Var = k44Var.r;
        boolean z = j44Var.getSelectedCategory() == null;
        int i2 = w44.U2;
        w44Var.M(z);
        byte b = this.I3;
        if (b == 1 && (b34Var = w44Var.J) != null) {
            b34Var.n(j44Var.getSelectedCategory() == null);
        } else if (b == 0 && (j24Var = w44Var.C0) != null) {
            j24Var.p0 = j44Var.getSelectedCategory() == null;
            j24Var.invalidate();
        }
        k44Var.g(false);
    }
}
