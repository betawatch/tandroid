// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ hm8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                gl8 gl8Var = jm8Var.a;
                RadialProgressView radialProgressView = gl8Var.n;
                c8 c8Var = gl8Var.r;
                radialProgressView.setVisibility(4);
                if (gl8Var.G) {
                    gl8Var.G = false;
                    gl8Var.setPlaybackSpeed(gl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = gl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                jm8Var.a.h.setVisibility(4);
                break;
        }
    }
}
