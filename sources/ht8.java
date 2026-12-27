// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt8 b;

    public /* synthetic */ ht8(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
                hs8 hs8Var = jt8Var.a;
                RadialProgressView radialProgressView = hs8Var.n;
                c8 c8Var = hs8Var.r;
                radialProgressView.setVisibility(4);
                if (hs8Var.J) {
                    hs8Var.J = false;
                    hs8Var.setPlaybackSpeed(hs8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = hs8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                jt8Var.a.h.setVisibility(4);
                break;
        }
    }
}
