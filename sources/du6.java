// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class du6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public du6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        ab7 ab7Var = mediaController.v0;
        if (ab7Var == null) {
            return;
        }
        wf4.H(ab7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
