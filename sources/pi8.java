// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pi8 implements dg8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ pi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        egb egbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        eoc eocVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (eocVar == null || (egbVar = eocVar.b) == null || egbVar.f == null) ? false : true;
        if (z2 && eocVar.d) {
            z = true;
        }
        photoViewer.p0.Q(dv7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(kh6.M0(z ? 2131743174 : 2131743175, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(t63.f).setDuration(150L).withEndAction(new lb8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        doc docVar = photoViewer.G2;
        if (docVar == null) {
            return;
        }
        docVar.o0((long) (docVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.n();
        o28 o28Var = new o28(this, (byte) 28);
        photoViewer.I2 = o28Var;
        bm.g3(o28Var, 860L);
    }
}
