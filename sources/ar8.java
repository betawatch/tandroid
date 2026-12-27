// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ar8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public ar8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        hh7 hh7Var = photoViewer.V4;
        if (hh7Var == null) {
            return;
        }
        gk4.I(hh7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
