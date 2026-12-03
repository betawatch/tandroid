// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si8 b;

    public /* synthetic */ qi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                qh8 qh8Var = si8Var.a;
                RadialProgressView radialProgressView = qh8Var.n;
                a8 a8Var = qh8Var.r;
                radialProgressView.setVisibility(4);
                if (qh8Var.G) {
                    qh8Var.G = false;
                    qh8Var.setPlaybackSpeed(qh8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = qh8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                si8Var.a.h.setVisibility(4);
                break;
        }
    }
}
