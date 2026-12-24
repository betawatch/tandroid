// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hv6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public hv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        fc7 fc7Var = mediaController.v0;
        if (fc7Var == null) {
            return;
        }
        uf4.I(fc7Var.K1).e0(mediaController.v0.I0(), true, false);
    }
}
