// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class og8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public og8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        z77 z77Var = photoViewer.V4;
        if (z77Var == null) {
            return;
        }
        le4.I(z77Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
