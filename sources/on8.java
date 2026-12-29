// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class on8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn8 b;

    public /* synthetic */ on8(qn8 qn8Var, byte b) {
        this.a = b;
        this.b = qn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qn8 qn8Var = this.b;
        switch (b) {
            case 0:
                pm8 pm8Var = qn8Var.a;
                RadialProgressView radialProgressView = pm8Var.n;
                a8 a8Var = pm8Var.r;
                radialProgressView.setVisibility(4);
                if (pm8Var.J) {
                    pm8Var.J = false;
                    pm8Var.setPlaybackSpeed(pm8Var.I);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = pm8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                qn8Var.a.h.setVisibility(4);
                break;
        }
    }
}
