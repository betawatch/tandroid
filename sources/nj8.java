// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nj8 implements ch8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ nj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        xhb xhbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        zpc zpcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (zpcVar == null || (xhbVar = zpcVar.b) == null || xhbVar.f == null) ? false : true;
        if (z2 && zpcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(uv7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(ki6.M0(z ? 2131743144 : 2131743145, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(f73.f).setDuration(150L).withEndAction(new kc8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null) {
            return;
        }
        xpcVar.o0((long) (xpcVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        j28 j28Var = new j28(this, (byte) 29);
        photoViewer.I2 = j28Var;
        bm.g3(j28Var, 860L);
    }
}
