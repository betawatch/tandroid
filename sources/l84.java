// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l84 extends ncc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l84(u99 u99Var, Context context, int i, int i2, boolean z, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, context, i, i2, z, kfcVar, wqbVar);
        this.Q = b;
    }

    @Override // ncc, t99
    public final boolean D(xa9 xa9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(xa9Var);
        }
    }

    @Override // ncc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == brb.i5) {
                    return -15921907;
                }
                return brb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
