// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dd8 implements sa8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ dd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        oab oabVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        nic nicVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (nicVar == null || (oabVar = nicVar.b) == null || oabVar.f == null) ? false : true;
        if (z2 && nicVar.d) {
            z = true;
        }
        photoViewer.p0.Q(op7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(nd6.M0(z ? 2131743209 : 2131743210, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(r53.f).setDuration(150L).withEndAction(new z58((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return;
        }
        micVar.o0((long) (micVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        z48 z48Var = new z48(this, (byte) 17);
        photoViewer.I2 = z48Var;
        hm.d3(z48Var, 860L);
    }
}
