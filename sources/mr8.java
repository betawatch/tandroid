// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mr8 implements ap8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ mr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        jrb jrbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        tle tleVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (tleVar == null || (jrbVar = tleVar.b) == null || jrbVar.f == null) ? false : true;
        if (z2 && tleVar.d) {
            z = true;
        }
        photoViewer.s0.Q(e38.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(qo6.M0(z ? 2131743035 : 2131743036, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(d93.f).setDuration(150L).withEndAction(new vc8((byte) 2, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        rle rleVar = photoViewer.J2;
        if (rleVar == null) {
            return;
        }
        rleVar.o0((long) (rleVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.n();
        vp8 vp8Var = new vp8(this, (byte) 6);
        photoViewer.L2 = vp8Var;
        an.i3(vp8Var, 860L);
    }
}
