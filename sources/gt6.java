// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gt6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public gt6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        ca7 ca7Var = mediaController.v0;
        if (ca7Var == null) {
            return;
        }
        gf4.H(ca7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
