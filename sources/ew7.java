// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ew7 extends z71 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ e11 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ew7(e11 e11Var, Context context, krd krdVar, byte b) {
        super(krdVar, context, true);
        this.p0 = b;
        this.q0 = e11Var;
    }

    @Override // z71
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        e11 e11Var = this.q0;
        switch (b) {
            case 0:
                gw7 gw7Var = (gw7) e11Var;
                z = gw7Var.h2 == 0.0f;
                gw7Var.h2 = f;
                if (z) {
                    gw7Var.i2 = new bl2(gw7Var, (byte) 2);
                    gw7Var.V0(false);
                    break;
                }
                break;
            default:
                gge ggeVar = (gge) e11Var;
                z = ggeVar.m2 == 0.0f;
                ggeVar.m2 = f;
                if (z) {
                    ggeVar.n2 = new bl2(ggeVar, (byte) 4);
                    ggeVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
