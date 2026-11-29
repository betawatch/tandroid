// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rd8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public rd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        s67 s67Var = photoViewer.S4;
        if (s67Var == null) {
            return;
        }
        ad4.G(s67Var.K1).b0(photoViewer.S4.F0(), true, false);
    }
}
