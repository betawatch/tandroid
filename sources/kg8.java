// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
