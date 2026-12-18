// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b07 implements Runnable {
    public final /* synthetic */ MediaController a;

    public b07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        ug7 ug7Var = mediaController.y0;
        if (ug7Var == null) {
            return;
        }
        kj4.H(ug7Var.K1).d0(mediaController.y0.F0(), true, false);
    }
}
