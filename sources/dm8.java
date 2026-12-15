// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ dm8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                cl8 cl8Var = fm8Var.a;
                RadialProgressView radialProgressView = cl8Var.n;
                c8 c8Var = cl8Var.r;
                radialProgressView.setVisibility(4);
                if (cl8Var.G) {
                    cl8Var.G = false;
                    cl8Var.setPlaybackSpeed(cl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = cl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                fm8Var.a.h.setVisibility(4);
                break;
        }
    }
}
