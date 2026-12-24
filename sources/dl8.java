// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dl8 implements ri8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ dl8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        wjb wjbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        ftc ftcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (ftcVar == null || (wjbVar = ftcVar.b) == null || wjbVar.f == null) ? false : true;
        if (z2 && ftcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(xw7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(wi6.M0(z ? 2131743063 : 2131743064, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(a73.f).setDuration(150L).withEndAction(new n68((byte) 2, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return;
        }
        ctcVar.o0((long) (ctcVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.n();
        a58 a58Var = new a58(this, (byte) 28);
        photoViewer.I2 = a58Var;
        bm.h3(a58Var, 860L);
    }
}
