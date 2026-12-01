// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ff8 implements sc8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ff8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        rcb rcbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        pkc pkcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (pkcVar == null || (rcbVar = pkcVar.b) == null || rcbVar.f == null) ? false : true;
        if (z2 && pkcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(nr7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(ve6.M0(z ? 2131743233 : 2131743234, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(q53.f).setDuration(150L).withEndAction(new a88((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return;
        }
        okcVar.o0((long) (okcVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        a78 a78Var = new a78(this, (byte) 17);
        photoViewer.I2 = a78Var;
        gl.e3(a78Var, 860L);
    }
}
