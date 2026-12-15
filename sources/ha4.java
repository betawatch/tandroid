// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ha4 extends tjc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha4(eg9 eg9Var, Context context, int i, int i2, boolean z, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, context, i, i2, z, smcVar, aybVar);
        this.Q = b;
    }

    @Override // tjc, dg9
    public final boolean D(fh9 fh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(fh9Var);
        }
    }

    @Override // tjc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == eyb.c5) {
                    return -15921907;
                }
                return eyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
