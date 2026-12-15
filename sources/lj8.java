// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lj8 implements ah8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ lj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        vhb vhbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        xpc xpcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (xpcVar == null || (vhbVar = xpcVar.b) == null || vhbVar.f == null) ? false : true;
        if (z2 && xpcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(sv7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(ii6.M0(z ? 2131743144 : 2131743145, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(f73.f).setDuration(150L).withEndAction(new ic8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar == null) {
            return;
        }
        vpcVar.o0((long) (vpcVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        j38 j38Var = new j38(this, (byte) 28);
        photoViewer.I2 = j38Var;
        bm.g3(j38Var, 860L);
    }
}
