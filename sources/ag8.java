// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg8 b;

    public /* synthetic */ ag8(cg8 cg8Var, byte b) {
        this.a = b;
        this.b = cg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cg8 cg8Var = this.b;
        switch (b) {
            case 0:
                af8 af8Var = cg8Var.a;
                RadialProgressView radialProgressView = af8Var.n;
                c8 c8Var = af8Var.r;
                radialProgressView.setVisibility(4);
                if (af8Var.J) {
                    af8Var.J = false;
                    af8Var.setPlaybackSpeed(af8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = af8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                cg8Var.a.h.setVisibility(4);
                break;
        }
    }
}
