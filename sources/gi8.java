// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gi8 implements vf8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ gi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        zfb zfbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        unc uncVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (uncVar == null || (zfbVar = uncVar.b) == null || zfbVar.f == null) ? false : true;
        if (z2 && uncVar.d) {
            z = true;
        }
        photoViewer.p0.Q(ru7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(jh6.M0(z ? 2131743160 : 2131743161, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(r63.f).setDuration(150L).withEndAction(new cb8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return;
        }
        tncVar.o0((long) (tncVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        w48 w48Var = new w48(this, (byte) 26);
        photoViewer.I2 = w48Var;
        am.g3(w48Var, 860L);
    }
}
