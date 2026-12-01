// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p84 extends oec {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p84(tb9 tb9Var, Context context, int i, int i2, boolean z, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, context, i, i2, z, lhcVar, ysbVar);
        this.Q = b;
    }

    @Override // oec, sb9
    public final boolean D(yc9 yc9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(yc9Var);
        }
    }

    @Override // oec
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == ctb.i5) {
                    return -15921907;
                }
                return ctb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
