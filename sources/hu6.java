// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hu6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public hu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        xa7 xa7Var = mediaController.y0;
        if (xa7Var == null) {
            return;
        }
        og4.I(xa7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
