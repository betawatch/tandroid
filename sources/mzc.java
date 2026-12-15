// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzc b;

    public /* synthetic */ mzc(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = qzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                qzcVar.v();
                break;
        }
    }
}
