// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i54 extends mcb {
    public final /* synthetic */ byte K3;
    public final /* synthetic */ i34 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i54(i34 i34Var, Context context, int i, ule uleVar, int i2) {
        super(i, uleVar, context);
        this.L3 = i34Var;
        this.K3 = i2;
    }

    @Override // mcb
    public final boolean K1() {
        return tuh.e(8200);
    }

    @Override // mcb
    public final void Q1(int i) {
        p34 p34Var;
        b44 b44Var;
        super.Q1(i);
        i34 i34Var = this.L3;
        u54 u54Var = i34Var.K;
        i54 i54Var = i34Var.r;
        boolean z = i54Var.getSelectedCategory() == null;
        int i2 = u54.W2;
        u54Var.L(z);
        byte b = this.K3;
        if (b == 1 && (b44Var = u54Var.M) != null) {
            b44Var.n(i54Var.getSelectedCategory() == null);
        } else if (b == 0 && (p34Var = u54Var.F0) != null) {
            p34Var.s0 = i54Var.getSelectedCategory() == null;
            p34Var.invalidate();
        }
        i34Var.g(false);
    }
}
