// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rj8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public rj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        xa7 xa7Var = photoViewer.V4;
        if (xa7Var == null) {
            return;
        }
        og4.I(xa7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
