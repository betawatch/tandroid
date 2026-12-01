// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public dr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        a87 a87Var = mediaController.v0;
        if (a87Var == null) {
            return;
        }
        vd4.H(a87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
