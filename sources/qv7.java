// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qv7 extends y71 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ e11 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv7(e11 e11Var, Context context, bqd bqdVar, byte b) {
        super(bqdVar, context, true);
        this.p0 = b;
        this.q0 = e11Var;
    }

    @Override // y71
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        e11 e11Var = this.q0;
        switch (b) {
            case 0:
                sv7 sv7Var = (sv7) e11Var;
                z = sv7Var.h2 == 0.0f;
                sv7Var.h2 = f;
                if (z) {
                    sv7Var.i2 = new al2(sv7Var, (byte) 2);
                    sv7Var.V0(false);
                    break;
                }
                break;
            default:
                uee ueeVar = (uee) e11Var;
                z = ueeVar.m2 == 0.0f;
                ueeVar.m2 = f;
                if (z) {
                    ueeVar.n2 = new al2(ueeVar, (byte) 4);
                    ueeVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
