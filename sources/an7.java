// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class an7 extends b61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ mz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ an7(mz0 mz0Var, Context context, hvb hvbVar, byte b) {
        super(hvbVar, context, true);
        this.m0 = b;
        this.n0 = mz0Var;
    }

    @Override // b61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        mz0 mz0Var = this.n0;
        switch (b) {
            case 0:
                cn7 cn7Var = (cn7) mz0Var;
                z = cn7Var.e2 == 0.0f;
                cn7Var.e2 = f;
                if (z) {
                    cn7Var.f2 = new ji2(cn7Var, (byte) 2);
                    cn7Var.U0(false);
                    break;
                }
                break;
            default:
                ijc ijcVar = (ijc) mz0Var;
                z = ijcVar.j2 == 0.0f;
                ijcVar.j2 = f;
                if (z) {
                    ijcVar.k2 = new ji2(ijcVar, (byte) 4);
                    ijcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
