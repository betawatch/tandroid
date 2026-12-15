// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eu6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public eu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        bb7 bb7Var = mediaController.v0;
        if (bb7Var == null) {
            return;
        }
        xf4.H(bb7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
