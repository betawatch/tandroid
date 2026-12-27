// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bs8 implements xp5 {
    public final /* synthetic */ PhotoViewer a;

    public bs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        qz5 qz5Var = photoViewer.l5;
        if (qz5Var != null) {
            qz5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
