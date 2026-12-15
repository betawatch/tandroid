// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ga4 extends rjc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ga4(dg9 dg9Var, Context context, int i, int i2, boolean z, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, context, i, i2, z, qmcVar, yxbVar);
        this.Q = b;
    }

    @Override // rjc, cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(eh9Var);
        }
    }

    @Override // rjc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == cyb.c5) {
                    return -15921907;
                }
                return cyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
