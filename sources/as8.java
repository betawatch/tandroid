// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class as8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public as8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        vh7 vh7Var = photoViewer.V4;
        if (vh7Var == null) {
            return;
        }
        hk4.I(vh7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
