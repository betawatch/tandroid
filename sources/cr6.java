// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
