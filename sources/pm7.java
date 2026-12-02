// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pm7 extends a61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ lz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm7(lz0 lz0Var, Context context, stb stbVar, byte b) {
        super(stbVar, context, true);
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
                rm7 rm7Var = (rm7) lz0Var;
                z = rm7Var.e2 == 0.0f;
                rm7Var.e2 = f;
                if (z) {
                    rm7Var.f2 = new ji2(rm7Var, (byte) 2);
                    rm7Var.U0(false);
                    break;
                }
                break;
            default:
                thc thcVar = (thc) lz0Var;
                z = thcVar.j2 == 0.0f;
                thcVar.j2 = f;
                if (z) {
                    thcVar.k2 = new ji2(thcVar, (byte) 4);
                    thcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
