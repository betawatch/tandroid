// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o84 extends qec {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o84(ub9 ub9Var, Context context, int i, int i2, boolean z, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, context, i, i2, z, ohcVar, atbVar);
        this.Q = b;
    }

    @Override // qec, tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(zc9Var);
        }
    }

    @Override // qec
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == etb.i5) {
                    return -15921907;
                }
                return etb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
