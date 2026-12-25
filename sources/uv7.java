// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uv7 extends d81 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ j11 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv7(j11 j11Var, Context context, z6c z6cVar, byte b) {
        super(z6cVar, context, true);
        this.p0 = b;
        this.q0 = j11Var;
    }

    @Override // d81
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        j11 j11Var = this.q0;
        switch (b) {
            case 0:
                wv7 wv7Var = (wv7) j11Var;
                z = wv7Var.h2 == 0.0f;
                wv7Var.h2 = f;
                if (z) {
                    wv7Var.i2 = new il2(wv7Var, (byte) 2);
                    wv7Var.V0(false);
                    break;
                }
                break;
            default:
                svc svcVar = (svc) j11Var;
                z = svcVar.m2 == 0.0f;
                svcVar.m2 = f;
                if (z) {
                    svcVar.n2 = new il2(svcVar, (byte) 4);
                    svcVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
