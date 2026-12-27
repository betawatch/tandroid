// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r07 implements Runnable {
    public final /* synthetic */ MediaController a;

    public r07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        hh7 hh7Var = mediaController.y0;
        if (hh7Var == null) {
            return;
        }
        gk4.I(hh7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
