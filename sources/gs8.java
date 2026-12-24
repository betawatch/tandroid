// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gs8 implements gq5 {
    public final /* synthetic */ PhotoViewer a;

    public gs8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        zz5 zz5Var = photoViewer.l5;
        if (zz5Var != null) {
            zz5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }
}
