// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
