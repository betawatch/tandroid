// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class izc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzc b;

    public /* synthetic */ izc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = mzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                mzcVar.v();
                break;
        }
    }
}
