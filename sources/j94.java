// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j94 extends ahc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j94(td9 td9Var, Context context, int i, int i2, boolean z, yjc yjcVar, hvb hvbVar, byte b) {
        super(td9Var, context, i, i2, z, yjcVar, hvbVar);
        this.Q = b;
    }

    @Override // ahc, sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ue9Var);
        }
    }

    @Override // ahc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == lvb.i5) {
                    return -15921907;
                }
                return lvb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
