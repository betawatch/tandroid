// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pe4 extends jtc {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe4(un9 un9Var, Context context, int i, int i2, boolean z, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, context, i, i2, z, vwcVar, z6cVar);
        this.T = b;
    }

    @Override // jtc, tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(vo9Var);
        }
    }

    @Override // jtc
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == d7c.c5) {
                    return -15921907;
                }
                return d7c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
