// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ea4 extends kjc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea4(ag9 ag9Var, Context context, int i, int i2, boolean z, jmc jmcVar, rxb rxbVar, byte b) {
        super(ag9Var, context, i, i2, z, jmcVar, rxbVar);
        this.Q = b;
    }

    @Override // kjc, zf9
    public final boolean D(bh9 bh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(bh9Var);
        }
    }

    @Override // kjc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == vxb.c5) {
                    return -15921907;
                }
                return vxb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
