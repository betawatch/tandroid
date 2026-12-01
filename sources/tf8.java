// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tf8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public tf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        a87 a87Var = photoViewer.S4;
        if (a87Var == null) {
            return;
        }
        vd4.H(a87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
