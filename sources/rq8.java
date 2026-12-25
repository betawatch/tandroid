// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rq8 implements eo8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ rq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        rqb rqbVar;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        c1d c1dVar = photoViewer.o7;
        boolean z = false;
        boolean z2 = (c1dVar == null || (rqbVar = c1dVar.b) == null || rqbVar.f == null) ? false : true;
        if (z2 && c1dVar.d) {
            z = true;
        }
        photoViewer.s0.Q(v28.J1, z2);
        photoViewer.t7.a(z, true);
        photoViewer.s7.setSubtext(uo6.M0(z ? 2131743035 : 2131743036, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(k93.f).setDuration(150L).withEndAction(new mj8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return;
        }
        a1dVar.o0((long) (a1dVar.U() * photoViewer.G8));
        photoViewer.J2.f0();
        photoViewer.c8.setProgress(photoViewer.G8);
        photoViewer.o();
        uo8 uo8Var = new uo8(this, (byte) 8);
        photoViewer.L2 = uo8Var;
        cn.h3(uo8Var, 860L);
    }
}
