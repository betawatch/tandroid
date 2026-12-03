// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kg8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public kg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        t87 t87Var = photoViewer.S4;
        if (t87Var == null) {
            return;
        }
        qe4.H(t87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
