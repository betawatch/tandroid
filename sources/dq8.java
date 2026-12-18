// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dq8 implements sn8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ dq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        ppb ppbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        d0d d0dVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (d0dVar == null || (ppbVar = d0dVar.b) == null || ppbVar.f == null) ? false : true;
        if (z2 && d0dVar.d) {
            z = true;
        }
        photoViewer.s0.Q(v18.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(on6.M0(z ? 2131743108 : 2131743109, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(i83.f).setDuration(150L).withEndAction(new lb8((byte) 2, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return;
        }
        b0dVar.o0((long) (b0dVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.m();
        pr8 pr8Var = new pr8(this, (byte) 0);
        photoViewer.L2 = pr8Var;
        cm.g3(pr8Var, 860L);
    }
}
