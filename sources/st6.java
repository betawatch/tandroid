// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class st6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public st6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        pa7 pa7Var = mediaController.v0;
        if (pa7Var == null) {
            return;
        }
        hf4.H(pa7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
