// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class om7 extends a61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ lz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om7(lz0 lz0Var, Context context, rtb rtbVar, byte b) {
        super(rtbVar, context, true);
        this.m0 = b;
        this.n0 = lz0Var;
    }

    @Override // a61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        lz0 lz0Var = this.n0;
        switch (b) {
            case 0:
                qm7 qm7Var = (qm7) lz0Var;
                z = qm7Var.e2 == 0.0f;
                qm7Var.e2 = f;
                if (z) {
                    qm7Var.f2 = new ji2(qm7Var, (byte) 2);
                    qm7Var.U0(false);
                    break;
                }
                break;
            default:
                shc shcVar = (shc) lz0Var;
                z = shcVar.j2 == 0.0f;
                shcVar.j2 = f;
                if (z) {
                    shcVar.k2 = new ji2(shcVar, (byte) 4);
                    shcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
