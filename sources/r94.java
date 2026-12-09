// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r94 extends bic {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r94(hf9 hf9Var, Context context, int i, int i2, boolean z, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, context, i, i2, z, zkcVar, iwbVar);
        this.Q = b;
    }

    @Override // bic, gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ig9Var);
        }
    }

    @Override // bic
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == nwb.i5) {
                    return -15921907;
                }
                return nwb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
