// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cp6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public cp6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        y57 y57Var = mediaController.v0;
        if (y57Var == null) {
            return;
        }
        tc4.H(y57Var.K1).c0(mediaController.v0.F0(), true, false);
    }
}
