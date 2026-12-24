// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m17 implements Runnable {
    public final /* synthetic */ MediaController a;

    public m17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        fi7 fi7Var = mediaController.y0;
        if (fi7Var == null) {
            return;
        }
        ok4.I(fi7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
