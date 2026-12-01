// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci8 b;

    public /* synthetic */ ai8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ah8 ah8Var = ci8Var.a;
                RadialProgressView radialProgressView = ah8Var.n;
                a8 a8Var = ah8Var.r;
                radialProgressView.setVisibility(4);
                if (ah8Var.G) {
                    ah8Var.G = false;
                    ah8Var.setPlaybackSpeed(ah8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ah8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                ci8Var.a.h.setVisibility(4);
                break;
        }
    }
}
