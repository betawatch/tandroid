// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ha4 extends vjc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha4(gg9 gg9Var, Context context, int i, int i2, boolean z, vmc vmcVar, cyb cybVar, byte b) {
        super(gg9Var, context, i, i2, z, vmcVar, cybVar);
        this.Q = b;
    }

    @Override // vjc, fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(hh9Var);
        }
    }

    @Override // vjc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == gyb.c5) {
                    return -15921907;
                }
                return gyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
