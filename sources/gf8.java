// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gf8 implements tc8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ gf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        scb scbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        skc skcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (skcVar == null || (scbVar = skcVar.b) == null || scbVar.f == null) ? false : true;
        if (z2 && skcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(or7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(ue6.M0(z ? 2131743228 : 2131743229, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(q53.f).setDuration(150L).withEndAction(new b88((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null) {
            return;
        }
        rkcVar.o0((long) (rkcVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        f58 f58Var = new f58(this, (byte) 20);
        photoViewer.I2 = f58Var;
        gl.e3(f58Var, 860L);
    }
}
