// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f17 implements Runnable {
    public final /* synthetic */ MediaController a;

    public f17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        vh7 vh7Var = mediaController.y0;
        if (vh7Var == null) {
            return;
        }
        hk4.I(vh7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
