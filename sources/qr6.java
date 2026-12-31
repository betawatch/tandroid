// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public qr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        z77 z77Var = mediaController.y0;
        if (z77Var == null) {
            return;
        }
        le4.I(z77Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
