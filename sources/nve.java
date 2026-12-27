// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nve implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tve b;

    public /* synthetic */ nve(tve tveVar, byte b) {
        this.a = b;
        this.b = tveVar;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        tve tveVar = this.b;
        switch (b) {
            case 0:
                tveVar.C = f;
                tveVar.a.invalidate();
                break;
            case 1:
                tveVar.c0 = f;
                jk2 jk2Var = tveVar.a;
                jk2Var.invalidate();
                if (jk2Var.getParent() instanceof View) {
                    ((View) jk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                tveVar.a0 = f;
                jk2 jk2Var2 = tveVar.a;
                jk2Var2.invalidate();
                if (jk2Var2.getParent() instanceof View) {
                    ((View) jk2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
