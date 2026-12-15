// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bk8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public bk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        db7 db7Var = photoViewer.S4;
        if (db7Var == null) {
            return;
        }
        xf4.H(db7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
