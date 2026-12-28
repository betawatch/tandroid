// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dj8 implements rg8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ dj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        zfb zfbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        ecf ecfVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (ecfVar == null || (zfbVar = ecfVar.b) == null || zfbVar.f == null) ? false : true;
        if (z2 && ecfVar.d) {
            z = true;
        }
        photoViewer.s0.Q(yv7.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(ki6.M0(z ? 2131743035 : 2131743036, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(h63.f).setDuration(150L).withEndAction(new dc8((Object) photoViewer, z2, (byte) 1));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        ccfVar.o0((long) (ccfVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.n();
        hh8 hh8Var = new hh8(this, (byte) 8);
        photoViewer.L2 = hh8Var;
        nm.i3(hh8Var, 860L);
    }
}
