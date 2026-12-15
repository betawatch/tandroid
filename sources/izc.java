// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class izc implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    public /* synthetic */ izc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                ozcVar.C = f;
                ozcVar.a.invalidate();
                break;
            case 1:
                ozcVar.c0 = f;
                li2 li2Var = ozcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                ozcVar.a0 = f;
                li2 li2Var2 = ozcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
