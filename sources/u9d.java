// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u9d implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aad b;

    public /* synthetic */ u9d(aad aadVar, byte b) {
        this.a = b;
        this.b = aadVar;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        aad aadVar = this.b;
        switch (b) {
            case 0:
                aadVar.C = f;
                aadVar.a.invalidate();
                break;
            case 1:
                aadVar.c0 = f;
                oj2 oj2Var = aadVar.a;
                oj2Var.invalidate();
                if (oj2Var.getParent() instanceof View) {
                    ((View) oj2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                aadVar.a0 = f;
                oj2 oj2Var2 = aadVar.a;
                oj2Var2.invalidate();
                if (oj2Var2.getParent() instanceof View) {
                    ((View) oj2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
