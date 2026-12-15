// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bp7 extends o61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bp7(wz0 wz0Var, Context context, cyb cybVar, byte b) {
        super(cybVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override // o61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) wz0Var;
                z = ep7Var.e2 == 0.0f;
                ep7Var.e2 = f;
                if (z) {
                    ep7Var.f2 = new ej2(ep7Var, (byte) 2);
                    ep7Var.U0(false);
                    break;
                }
                break;
            default:
                dmc dmcVar = (dmc) wz0Var;
                z = dmcVar.j2 == 0.0f;
                dmcVar.j2 = f;
                if (z) {
                    dmcVar.k2 = new ej2(dmcVar, (byte) 4);
                    dmcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
