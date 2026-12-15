// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c54 extends rcb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ d54 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c54(d54 d54Var, Context context, int i, ayb aybVar, int i2) {
        super(i, aybVar, context);
        this.J3 = d54Var;
        this.I3 = i2;
    }

    @Override // rcb
    public final boolean I1() {
        return ze6.e(8200);
    }

    @Override // rcb
    public final void O1(int i) {
        c34 c34Var;
        u34 u34Var;
        super.O1(i);
        d54 d54Var = this.J3;
        p54 p54Var = d54Var.H;
        c54 c54Var = d54Var.r;
        boolean z = c54Var.getSelectedCategory() == null;
        int i2 = p54.U2;
        p54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (u34Var = p54Var.J) != null) {
            u34Var.n(c54Var.getSelectedCategory() == null);
        } else if (b == 0 && (c34Var = p54Var.C0) != null) {
            c34Var.p0 = c54Var.getSelectedCategory() == null;
            c34Var.invalidate();
        }
        d54Var.g(false);
    }
}
