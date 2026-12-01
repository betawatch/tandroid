// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public cr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        z77 z77Var = mediaController.v0;
        if (z77Var == null) {
            return;
        }
        ud4.H(z77Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
