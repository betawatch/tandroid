// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jl8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public jl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        dc7 dc7Var = photoViewer.V4;
        if (dc7Var == null) {
            return;
        }
        pg4.I(dc7Var.K1).e0(photoViewer.V4.I0(), true, false);
    }
}
