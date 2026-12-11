// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ui8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public ui8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ca7 ca7Var = photoViewer.S4;
        if (ca7Var == null) {
            return;
        }
        gf4.H(ca7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
