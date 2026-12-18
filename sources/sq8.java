// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sq8 implements zo5 {
    public final /* synthetic */ PhotoViewer a;

    public sq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        sy5 sy5Var = photoViewer.l5;
        if (sy5Var != null) {
            sy5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.K1(i);
        photoViewer.n5 = false;
    }
}
