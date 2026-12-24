// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dq7 extends l61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ sz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dq7(sz0 sz0Var, Context context, k0c k0cVar, byte b) {
        super(k0cVar, context, true);
        this.m0 = b;
        this.n0 = sz0Var;
    }

    @Override // l61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        sz0 sz0Var = this.n0;
        switch (b) {
            case 0:
                gq7 gq7Var = (gq7) sz0Var;
                z = gq7Var.e2 == 0.0f;
                gq7Var.e2 = f;
                if (z) {
                    gq7Var.f2 = new ej2(gq7Var, (byte) 2);
                    gq7Var.V0(false);
                    break;
                }
                break;
            default:
                toc tocVar = (toc) sz0Var;
                z = tocVar.j2 == 0.0f;
                tocVar.j2 = f;
                if (z) {
                    tocVar.k2 = new ej2(tocVar, (byte) 4);
                    tocVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
