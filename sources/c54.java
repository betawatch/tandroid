// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c54 extends tcb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ d54 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c54(d54 d54Var, Context context, int i, cyb cybVar, int i2) {
        super(i, cybVar, context);
        this.J3 = d54Var;
        this.I3 = i2;
    }

    @Override // tcb
    public final boolean I1() {
        return bf6.e(8200);
    }

    @Override // tcb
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
