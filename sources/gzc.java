// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gzc implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzc b;

    public /* synthetic */ gzc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                mzcVar.C = f;
                mzcVar.a.invalidate();
                break;
            case 1:
                mzcVar.c0 = f;
                li2 li2Var = mzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                mzcVar.a0 = f;
                li2 li2Var2 = mzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
