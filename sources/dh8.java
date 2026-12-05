// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dh8 implements re8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ dh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        afb afbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        cnc cncVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (cncVar == null || (afbVar = cncVar.b) == null || afbVar.f == null) ? false : true;
        if (z2 && cncVar.d) {
            z = true;
        }
        photoViewer.p0.Q(rt7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(ag6.M0(z ? 2131743182 : 2131743183, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(j63.f).setDuration(150L).withEndAction(new z98((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return;
        }
        bncVar.o0((long) (bncVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.n();
        s58 s58Var = new s58(this, (byte) 23);
        photoViewer.I2 = s58Var;
        pl.f3(s58Var, 860L);
    }
}
