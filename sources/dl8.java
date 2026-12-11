// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl8 b;

    public /* synthetic */ dl8(fl8 fl8Var, byte b) {
        this.a = b;
        this.b = fl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fl8 fl8Var = this.b;
        switch (b) {
            case 0:
                ck8 ck8Var = fl8Var.a;
                RadialProgressView radialProgressView = ck8Var.n;
                c8 c8Var = ck8Var.r;
                radialProgressView.setVisibility(4);
                if (ck8Var.G) {
                    ck8Var.G = false;
                    ck8Var.setPlaybackSpeed(ck8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ck8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                fl8Var.a.h.setVisibility(4);
                break;
        }
    }
}
