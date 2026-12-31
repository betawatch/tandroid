// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi8 b;

    public /* synthetic */ ui8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                uh8 uh8Var = wi8Var.a;
                RadialProgressView radialProgressView = uh8Var.n;
                c8 c8Var = uh8Var.r;
                radialProgressView.setVisibility(4);
                if (uh8Var.J) {
                    uh8Var.J = false;
                    uh8Var.setPlaybackSpeed(uh8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = uh8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                wi8Var.a.h.setVisibility(4);
                break;
        }
    }
}
