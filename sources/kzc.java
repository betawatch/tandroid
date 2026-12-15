// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kzc implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzc b;

    public /* synthetic */ kzc(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                qzcVar.C = f;
                qzcVar.a.invalidate();
                break;
            case 1:
                qzcVar.c0 = f;
                li2 li2Var = qzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                qzcVar.a0 = f;
                li2 li2Var2 = qzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
