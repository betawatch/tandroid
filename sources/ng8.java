// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ng8 implements q7, od8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ng8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // q7
    public final void V() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            pm.r(photoViewer.B2);
        }
    }

    public final void a(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(t43.f).setDuration(150L).withEndAction(new xw7((Object) photoViewer, z2, (byte) 3));
        }
    }

    public final void b() {
        PhotoViewer photoViewer = this.a;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        bofVar.o0((long) (bofVar.U() * photoViewer.K8));
        photoViewer.J2.f0();
        photoViewer.g8.setProgress(photoViewer.K8);
        photoViewer.n();
        ke8 ke8Var = new ke8(this, (byte) 7);
        photoViewer.L2 = ke8Var;
        pm.i3(ke8Var, 860L);
    }

    @Override // q7
    public final void x() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }
}
