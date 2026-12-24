// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu8 b;

    public /* synthetic */ lu8(nu8 nu8Var, byte b) {
        this.a = b;
        this.b = nu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu8 nu8Var = this.b;
        switch (b) {
            case 0:
                lt8 lt8Var = nu8Var.a;
                RadialProgressView radialProgressView = lt8Var.n;
                c8 c8Var = lt8Var.r;
                radialProgressView.setVisibility(4);
                if (lt8Var.J) {
                    lt8Var.J = false;
                    lt8Var.setPlaybackSpeed(lt8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = lt8Var.b;
                if (photoViewer != null) {
                    photoViewer.u();
                    break;
                }
                break;
            default:
                nu8Var.a.h.setVisibility(4);
                break;
        }
    }
}
