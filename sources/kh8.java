// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kh8 implements ye8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ kh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        jfb jfbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        jnc jncVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (jncVar == null || (jfbVar = jncVar.b) == null || jfbVar.f == null) ? false : true;
        if (z2 && jncVar.d) {
            z = true;
        }
        photoViewer.p0.Q(yt7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(fg6.M0(z ? 2131743183 : 2131743184, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(n63.f).setDuration(150L).withEndAction(new ga8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        inc incVar = photoViewer.G2;
        if (incVar == null) {
            return;
        }
        incVar.o0((long) (incVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        k58 k58Var = new k58(this, (byte) 24);
        photoViewer.I2 = k58Var;
        ul.f3(k58Var, 860L);
    }
}
