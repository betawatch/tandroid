// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gu6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public gu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        db7 db7Var = mediaController.v0;
        if (db7Var == null) {
            return;
        }
        xf4.H(db7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
