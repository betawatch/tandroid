// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mo7 extends l61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo7(wz0 wz0Var, Context context, iwb iwbVar, byte b) {
        super(iwbVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override // l61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                po7 po7Var = (po7) wz0Var;
                z = po7Var.e2 == 0.0f;
                po7Var.e2 = f;
                if (z) {
                    po7Var.f2 = new si2(po7Var, (byte) 2);
                    po7Var.U0(false);
                    break;
                }
                break;
            default:
                ikc ikcVar = (ikc) wz0Var;
                z = ikcVar.j2 == 0.0f;
                ikcVar.j2 = f;
                if (z) {
                    ikcVar.k2 = new si2(ikcVar, (byte) 4);
                    ikcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
