// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hd8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public hd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        y57 y57Var = photoViewer.S4;
        if (y57Var == null) {
            return;
        }
        tc4.H(y57Var.K1).c0(photoViewer.S4.F0(), true, false);
    }
}
