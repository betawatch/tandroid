// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sk7 extends c61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ nz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk7(nz0 nz0Var, Context context, wqb wqbVar, byte b) {
        super(wqbVar, context, true);
        this.m0 = b;
        this.n0 = nz0Var;
    }

    @Override // c61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        nz0 nz0Var = this.n0;
        switch (b) {
            case 0:
                uk7 uk7Var = (uk7) nz0Var;
                z = uk7Var.i2 == 0.0f;
                uk7Var.i2 = f;
                if (z) {
                    uk7Var.j2 = new bi2(uk7Var, (byte) 2);
                    uk7Var.a1(false);
                    break;
                }
                break;
            default:
                uec uecVar = (uec) nz0Var;
                z = uecVar.n2 == 0.0f;
                uecVar.n2 = f;
                if (z) {
                    uecVar.o2 = new bi2(uecVar, (byte) 4);
                    uecVar.f1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
