// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik8 b;

    public /* synthetic */ gk8(ik8 ik8Var, byte b) {
        this.a = b;
        this.b = ik8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik8 ik8Var = this.b;
        switch (b) {
            case 0:
                fj8 fj8Var = ik8Var.a;
                RadialProgressView radialProgressView = fj8Var.n;
                c8 c8Var = fj8Var.r;
                radialProgressView.setVisibility(4);
                if (fj8Var.G) {
                    fj8Var.G = false;
                    fj8Var.setPlaybackSpeed(fj8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = fj8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                ik8Var.a.h.setVisibility(4);
                break;
        }
    }
}
