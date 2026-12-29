// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fq7 extends w61 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ d01 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fq7(d01 d01Var, Context context, ule uleVar, byte b) {
        super(uleVar, context, true);
        this.p0 = b;
        this.q0 = d01Var;
    }

    @Override // w61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        d01 d01Var = this.q0;
        switch (b) {
            case 0:
                hq7 hq7Var = (hq7) d01Var;
                z = hq7Var.h2 == 0.0f;
                hq7Var.h2 = f;
                if (z) {
                    hq7Var.i2 = new pi2(hq7Var, (byte) 2);
                    hq7Var.V0(false);
                    break;
                }
                break;
            default:
                naf nafVar = (naf) d01Var;
                z = nafVar.m2 == 0.0f;
                nafVar.m2 = f;
                if (z) {
                    nafVar.n2 = new pi2(nafVar, (byte) 4);
                    nafVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
