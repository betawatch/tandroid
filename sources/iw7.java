// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iw7 extends f81 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ k11 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw7(k11 k11Var, Context context, h8c h8cVar, byte b) {
        super(h8cVar, context, true);
        this.p0 = b;
        this.q0 = k11Var;
    }

    @Override // f81
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        k11 k11Var = this.q0;
        switch (b) {
            case 0:
                kw7 kw7Var = (kw7) k11Var;
                z = kw7Var.h2 == 0.0f;
                kw7Var.h2 = f;
                if (z) {
                    kw7Var.i2 = new kl2(kw7Var, (byte) 2);
                    kw7Var.V0(false);
                    break;
                }
                break;
            default:
                bxc bxcVar = (bxc) k11Var;
                z = bxcVar.m2 == 0.0f;
                bxcVar.m2 = f;
                if (z) {
                    bxcVar.n2 = new kl2(bxcVar, (byte) 4);
                    bxcVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
