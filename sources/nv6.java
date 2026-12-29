// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nv6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public nv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        dc7 dc7Var = mediaController.y0;
        if (dc7Var == null) {
            return;
        }
        pg4.I(dc7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
