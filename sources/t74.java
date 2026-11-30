// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t74 extends jdc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t74(ra9 ra9Var, Context context, int i, int i2, boolean z, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, context, i, i2, z, ggcVar, trbVar);
        this.Q = b;
    }

    @Override // jdc, qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ub9Var);
        }
    }

    @Override // jdc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == xrb.i5) {
                    return -15921907;
                }
                return xrb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
