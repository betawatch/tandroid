// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kg8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public kg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        u87 u87Var = photoViewer.S4;
        if (u87Var == null) {
            return;
        }
        qe4.H(u87Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
