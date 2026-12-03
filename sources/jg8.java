// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jg8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public jg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        s87 s87Var = photoViewer.S4;
        if (s87Var == null) {
            return;
        }
        pe4.H(s87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
