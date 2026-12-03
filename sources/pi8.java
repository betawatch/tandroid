// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri8 b;

    public /* synthetic */ pi8(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ri8 ri8Var = this.b;
        switch (b) {
            case 0:
                ph8 ph8Var = ri8Var.a;
                RadialProgressView radialProgressView = ph8Var.n;
                a8 a8Var = ph8Var.r;
                radialProgressView.setVisibility(4);
                if (ph8Var.G) {
                    ph8Var.G = false;
                    ph8Var.setPlaybackSpeed(ph8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ph8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                ri8Var.a.h.setVisibility(4);
                break;
        }
    }
}
