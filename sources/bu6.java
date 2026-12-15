// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bu6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public bu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        xa7 xa7Var = mediaController.v0;
        if (xa7Var == null) {
            return;
        }
        uf4.H(xa7Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
