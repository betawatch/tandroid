// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tc8 implements ha8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ tc8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        gab gabVar;
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o7 == null) {
            return;
        }
        cic cicVar = photoViewer.k7;
        boolean z = false;
        boolean z2 = (cicVar == null || (gabVar = cicVar.b) == null || gabVar.f == null) ? false : true;
        if (z2 && cicVar.d) {
            z = true;
        }
        photoViewer.p0.Q(ep7.J1, z2);
        photoViewer.p7.a(z, true);
        photoViewer.o7.setSubtext(sc6.M0(z ? 2131743233 : 2131743234, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(t43.f).setDuration(150L).withEndAction(new q58((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        bic bicVar = photoViewer.G2;
        if (bicVar == null) {
            return;
        }
        bicVar.o0((long) (bicVar.U() * photoViewer.B8));
        photoViewer.G2.f0();
        photoViewer.X7.setProgress(photoViewer.B8);
        photoViewer.m();
        h58 h58Var = new h58(this, (byte) 15);
        photoViewer.I2 = h58Var;
        gl.e3(h58Var, 860L);
    }
}
