// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hj8 implements wg8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ hj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        lhb lhbVar;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        npc npcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (npcVar == null || (lhbVar = npcVar.b) == null || lhbVar.f == null) ? false : true;
        if (z2 && npcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(ov7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(fi6.M0(z ? 2131743144 : 2131743145, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(f73.f).setDuration(150L).withEndAction(new ec8((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar == null) {
            return;
        }
        mpcVar.o0((long) (mpcVar.U() * photoViewer.D8));
        photoViewer.G2.f0();
        photoViewer.Z7.setProgress(photoViewer.D8);
        photoViewer.m();
        e38 e38Var = new e38(this, (byte) 28);
        photoViewer.I2 = e38Var;
        bm.g3(e38Var, 860L);
    }
}
