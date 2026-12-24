// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rr8 implements ep8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ rr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        qrb qrbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        o2d o2dVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (o2dVar == null || (qrbVar = o2dVar.b) == null || qrbVar.f == null) ? false : true;
        if (z2 && o2dVar.d) {
            z = true;
        }
        photoViewer.s0.Q(j38.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(xo6.M0(z ? 2131743032 : 2131743033, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(m93.f).setDuration(150L).withEndAction(new ad8((byte) 2, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar == null) {
            return;
        }
        m2dVar.o0((long) (m2dVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.o();
        aq8 aq8Var = new aq8(this, (byte) 6);
        photoViewer.L2 = aq8Var;
        cn.h3(aq8Var, 860L);
    }
}
