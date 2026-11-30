// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf8 b;

    public /* synthetic */ nf8(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pf8 pf8Var = this.b;
        switch (b) {
            case 0:
                ne8 ne8Var = pf8Var.a;
                RadialProgressView radialProgressView = ne8Var.n;
                a8 a8Var = ne8Var.r;
                radialProgressView.setVisibility(4);
                if (ne8Var.G) {
                    ne8Var.G = false;
                    ne8Var.setPlaybackSpeed(ne8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ne8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                pf8Var.a.h.setVisibility(4);
                break;
        }
    }
}
