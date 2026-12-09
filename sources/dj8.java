// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dj8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public dj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        pa7 pa7Var = photoViewer.S4;
        if (pa7Var == null) {
            return;
        }
        hf4.H(pa7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
