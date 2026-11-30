// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fq6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public fq6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        a77 a77Var = mediaController.v0;
        if (a77Var == null) {
            return;
        }
        zc4.H(a77Var.K1).c0(mediaController.v0.F0(), true, false);
    }
}
