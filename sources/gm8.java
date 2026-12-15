// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im8 b;

    public /* synthetic */ gm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                fl8 fl8Var = im8Var.a;
                RadialProgressView radialProgressView = fl8Var.n;
                c8 c8Var = fl8Var.r;
                radialProgressView.setVisibility(4);
                if (fl8Var.G) {
                    fl8Var.G = false;
                    fl8Var.setPlaybackSpeed(fl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = fl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                im8Var.a.h.setVisibility(4);
                break;
        }
    }
}
