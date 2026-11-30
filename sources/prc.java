// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class prc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trc b;

    public /* synthetic */ prc(trc trcVar, byte b) {
        this.a = b;
        this.b = trcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        trc trcVar = this.b;
        switch (b) {
            case 0:
                fl1 fl1Var = trcVar.a;
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                trcVar.p();
                break;
        }
    }
}
