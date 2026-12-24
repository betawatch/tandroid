// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r2d implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2d b;

    public /* synthetic */ r2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                x2dVar.C = f;
                x2dVar.a.invalidate();
                break;
            case 1:
                x2dVar.c0 = f;
                li2 li2Var = x2dVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                x2dVar.a0 = f;
                li2 li2Var2 = x2dVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
