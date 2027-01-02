// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kj7 extends e61 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ nz0 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj7(nz0 nz0Var, Context context, ave aveVar, byte b) {
        super(aveVar, context, true);
        this.p0 = b;
        this.q0 = nz0Var;
    }

    @Override // e61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        nz0 nz0Var = this.q0;
        switch (b) {
            case 0:
                mj7 mj7Var = (mj7) nz0Var;
                z = mj7Var.h2 == 0.0f;
                mj7Var.h2 = f;
                if (z) {
                    mj7Var.i2 = new hg2(mj7Var, (byte) 2);
                    mj7Var.V0(false);
                    break;
                }
                break;
            default:
                pif pifVar = (pif) nz0Var;
                z = pifVar.m2 == 0.0f;
                pifVar.m2 = f;
                if (z) {
                    pifVar.n2 = new hg2(pifVar, (byte) 4);
                    pifVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
