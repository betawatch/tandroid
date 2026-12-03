// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uf8 implements id8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ uf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        kdb kdbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        mlc mlcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (mlcVar == null || (kdbVar = mlcVar.b) == null || kdbVar.f == null) ? false : true;
        if (z2 && mlcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(ds7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(of6.M0(z ? 2131743227 : 2131743228, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(j63.f).setDuration(150L).withEndAction(new q88((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        llc llcVar = photoViewer.G2;
        if (llcVar == null) {
            return;
        }
        llcVar.o0((long) (llcVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        u58 u58Var = new u58(this, (byte) 19);
        photoViewer.I2 = u58Var;
        ol.e3(u58Var, 860L);
    }
}
