// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uf8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public uf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        z77 z77Var = photoViewer.S4;
        if (z77Var == null) {
            return;
        }
        ud4.H(z77Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
