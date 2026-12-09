// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol8 b;

    public /* synthetic */ ml8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                lk8 lk8Var = ol8Var.a;
                RadialProgressView radialProgressView = lk8Var.n;
                c8 c8Var = lk8Var.r;
                radialProgressView.setVisibility(4);
                if (lk8Var.G) {
                    lk8Var.G = false;
                    lk8Var.setPlaybackSpeed(lk8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = lk8Var.b;
                if (photoViewer != null) {
                    photoViewer.u();
                    break;
                }
                break;
            default:
                ol8Var.a.h.setVisibility(4);
                break;
        }
    }
}
