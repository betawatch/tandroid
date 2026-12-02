// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
