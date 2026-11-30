// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class be8 implements ob8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ be8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        nbb nbbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        kjc kjcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (kjcVar == null || (nbbVar = kjcVar.b) == null || nbbVar.f == null) ? false : true;
        if (z2 && kjcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(lq7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(xd6.M0(z ? 2131743233 : 2131743234, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(v43.f).setDuration(150L).withEndAction(new x68((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar == null) {
            return;
        }
        jjcVar.o0((long) (jjcVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        a68 a68Var = new a68(this, (byte) 16);
        photoViewer.I2 = a68Var;
        hl.e3(a68Var, 860L);
    }
}
