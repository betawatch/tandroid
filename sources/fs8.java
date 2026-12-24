// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fs8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public fs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        fi7 fi7Var = photoViewer.V4;
        if (fi7Var == null) {
            return;
        }
        ok4.I(fi7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
