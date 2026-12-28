// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cmf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmf b;

    public /* synthetic */ cmf(gmf gmfVar, byte b) {
        this.a = b;
        this.b = gmfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gmf gmfVar = this.b;
        switch (b) {
            case 0:
                wh2 wh2Var = gmfVar.a;
                if (wh2Var.getParent() instanceof View) {
                    ((View) wh2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                gmfVar.v();
                break;
        }
    }
}
