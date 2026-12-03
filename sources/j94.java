// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j94 extends kfc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j94(lc9 lc9Var, Context context, int i, int i2, boolean z, iic iicVar, rtb rtbVar, byte b) {
        super(lc9Var, context, i, i2, z, iicVar, rtbVar);
        this.Q = b;
    }

    @Override // kfc, kc9
    public final boolean D(od9 od9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(od9Var);
        }
    }

    @Override // kfc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == wtb.i5) {
                    return -15921907;
                }
                return wtb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
