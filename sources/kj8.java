// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kj8 implements zg8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ kj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        shb shbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        vpc vpcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (vpcVar == null || (shbVar = vpcVar.b) == null || shbVar.f == null) ? false : true;
        if (z2 && vpcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(rv7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(hi6.M0(z ? 2131743144 : 2131743145, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(f73.f).setDuration(150L).withEndAction(new hc8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null) {
            return;
        }
        tpcVar.o0((long) (tpcVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        i38 i38Var = new i38(this, (byte) 28);
        photoViewer.I2 = i38Var;
        bm.g3(i38Var, 860L);
    }
}
