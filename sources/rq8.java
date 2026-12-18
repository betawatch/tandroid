// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rq8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public rq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ug7 ug7Var = photoViewer.V4;
        if (ug7Var == null) {
            return;
        }
        kj4.H(ug7Var.K1).d0(photoViewer.V4.F0(), true, false);
    }
}
