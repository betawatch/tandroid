// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hv6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public hv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        fc7 fc7Var = mediaController.v0;
        if (fc7Var == null) {
            return;
        }
        uf4.I(fc7Var.K1).e0(mediaController.v0.I0(), true, false);
    }
}
