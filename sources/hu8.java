// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju8 b;

    public /* synthetic */ hu8(ju8 ju8Var, byte b) {
        this.a = b;
        this.b = ju8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju8 ju8Var = this.b;
        switch (b) {
            case 0:
                ht8 ht8Var = ju8Var.a;
                RadialProgressView radialProgressView = ht8Var.n;
                c8 c8Var = ht8Var.r;
                radialProgressView.setVisibility(4);
                if (ht8Var.J) {
                    ht8Var.J = false;
                    ht8Var.setPlaybackSpeed(ht8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ht8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                ju8Var.a.h.setVisibility(4);
                break;
        }
    }
}
