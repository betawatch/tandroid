// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n44 extends ebb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ o44 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n44(o44 o44Var, Context context, int i, iwb iwbVar, int i2) {
        super(i, iwbVar, context);
        this.J3 = o44Var;
        this.I3 = i2;
    }

    @Override // ebb
    public final boolean I1() {
        return be6.e(8200);
    }

    @Override // ebb
    public final void O1(int i) {
        n24 n24Var;
        f34 f34Var;
        super.O1(i);
        o44 o44Var = this.J3;
        a54 a54Var = o44Var.H;
        n44 n44Var = o44Var.r;
        boolean z = n44Var.getSelectedCategory() == null;
        int i2 = a54.U2;
        a54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (f34Var = a54Var.J) != null) {
            f34Var.n(n44Var.getSelectedCategory() == null);
        } else if (b == 0 && (n24Var = a54Var.C0) != null) {
            n24Var.p0 = n44Var.getSelectedCategory() == null;
            n24Var.invalidate();
        }
        o44Var.g(false);
    }
}
