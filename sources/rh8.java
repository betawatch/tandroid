// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rh8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public rh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        e97 e97Var = photoViewer.S4;
        if (e97Var == null) {
            return;
        }
        ze4.H(e97Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
