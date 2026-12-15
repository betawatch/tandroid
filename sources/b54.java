// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b54 extends qcb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ c54 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b54(c54 c54Var, Context context, int i, yxb yxbVar, int i2) {
        super(i, yxbVar, context);
        this.J3 = c54Var;
        this.I3 = i2;
    }

    @Override // qcb
    public final boolean I1() {
        return ye6.e(8200);
    }

    @Override // qcb
    public final void O1(int i) {
        b34 b34Var;
        t34 t34Var;
        super.O1(i);
        c54 c54Var = this.J3;
        o54 o54Var = c54Var.H;
        b54 b54Var = c54Var.r;
        boolean z = b54Var.getSelectedCategory() == null;
        int i2 = o54.U2;
        o54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (t34Var = o54Var.J) != null) {
            t34Var.n(b54Var.getSelectedCategory() == null);
        } else if (b == 0 && (b34Var = o54Var.C0) != null) {
            b34Var.p0 = b54Var.getSelectedCategory() == null;
            b34Var.invalidate();
        }
        c54Var.g(false);
    }
}
