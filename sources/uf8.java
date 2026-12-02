// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
