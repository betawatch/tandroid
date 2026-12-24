// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rl8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public rl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        fc7 fc7Var = photoViewer.S4;
        if (fc7Var == null) {
            return;
        }
        uf4.I(fc7Var.K1).e0(photoViewer.S4.I0(), true, false);
    }
}
