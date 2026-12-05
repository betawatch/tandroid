// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hs6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public hs6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        e97 e97Var = mediaController.v0;
        if (e97Var == null) {
            return;
        }
        ze4.H(e97Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
