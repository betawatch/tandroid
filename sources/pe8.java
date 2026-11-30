// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pe8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public pe8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        a77 a77Var = photoViewer.S4;
        if (a77Var == null) {
            return;
        }
        zc4.H(a77Var.K1).c0(photoViewer.S4.F0(), true, false);
    }
}
