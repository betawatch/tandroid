// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class upf implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aqf b;

    public /* synthetic */ upf(aqf aqfVar, byte b) {
        this.a = b;
        this.b = aqfVar;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        aqf aqfVar = this.b;
        switch (b) {
            case 0:
                aqfVar.C = f;
                aqfVar.a.invalidate();
                break;
            case 1:
                aqfVar.c0 = f;
                xh2 xh2Var = aqfVar.a;
                xh2Var.invalidate();
                if (xh2Var.getParent() instanceof View) {
                    ((View) xh2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                aqfVar.a0 = f;
                xh2 xh2Var2 = aqfVar.a;
                xh2Var2.invalidate();
                if (xh2Var2.getParent() instanceof View) {
                    ((View) xh2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
