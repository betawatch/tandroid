// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2d b;

    public /* synthetic */ t2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = x2dVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                x2dVar.v();
                break;
        }
    }
}
