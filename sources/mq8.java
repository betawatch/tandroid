// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mq8 implements ao8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ mq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        kqb kqbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        eke ekeVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (ekeVar == null || (kqbVar = ekeVar.b) == null || kqbVar.f == null) ? false : true;
        if (z2 && ekeVar.d) {
            z = true;
        }
        photoViewer.s0.Q(q28.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(oo6.M0(z ? 2131743035 : 2131743036, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(c93.f).setDuration(150L).withEndAction(new hj8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        cke ckeVar = photoViewer.J2;
        if (ckeVar == null) {
            return;
        }
        ckeVar.o0((long) (ckeVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.n();
        vo8 vo8Var = new vo8(this, (byte) 6);
        photoViewer.L2 = vo8Var;
        an.i3(vo8Var, 860L);
    }
}
