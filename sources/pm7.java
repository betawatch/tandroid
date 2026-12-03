// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pm7 extends b61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ mz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm7(mz0 mz0Var, Context context, stb stbVar, byte b) {
        super(stbVar, context, true);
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
                rm7 rm7Var = (rm7) mz0Var;
                z = rm7Var.e2 == 0.0f;
                rm7Var.e2 = f;
                if (z) {
                    rm7Var.f2 = new ki2(rm7Var, (byte) 2);
                    rm7Var.U0(false);
                    break;
                }
                break;
            default:
                thc thcVar = (thc) mz0Var;
                z = thcVar.j2 == 0.0f;
                thcVar.j2 = f;
                if (z) {
                    thcVar.k2 = new ki2(thcVar, (byte) 4);
                    thcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
