// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sl8 implements sk5 {
    public final /* synthetic */ PhotoViewer a;

    public sl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.O4 = -1;
        iu5 iu5Var = photoViewer.i5;
        if (iu5Var != null) {
            iu5Var.a();
            photoViewer.i5 = null;
        }
        photoViewer.k5 = true;
        photoViewer.L1(i);
        photoViewer.k5 = false;
    }
}
