// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fr8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public fr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        qh7 qh7Var = photoViewer.V4;
        if (qh7Var == null) {
            return;
        }
        mk4.I(qh7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
