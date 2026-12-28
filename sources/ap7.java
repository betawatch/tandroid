// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ap7 extends v61 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ d01 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap7(d01 d01Var, Context context, wie wieVar, byte b) {
        super(wieVar, context, true);
        this.p0 = b;
        this.q0 = d01Var;
    }

    @Override // v61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        d01 d01Var = this.q0;
        switch (b) {
            case 0:
                cp7 cp7Var = (cp7) d01Var;
                z = cp7Var.h2 == 0.0f;
                cp7Var.h2 = f;
                if (z) {
                    cp7Var.i2 = new oi2(cp7Var, (byte) 2);
                    cp7Var.V0(false);
                    break;
                }
                break;
            default:
                u6f u6fVar = (u6f) d01Var;
                z = u6fVar.m2 == 0.0f;
                u6fVar.m2 = f;
                if (z) {
                    u6fVar.n2 = new oi2(u6fVar, (byte) 4);
                    u6fVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
