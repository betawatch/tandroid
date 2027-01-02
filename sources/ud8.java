// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ud8 implements q7, wa8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ud8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(q33.f).setDuration(150L).withEndAction(new hu7((Object) photoViewer, z2, (byte) 3));
        }
    }

    public final void b() {
        PhotoViewer photoViewer = this.a;
        aof aofVar = photoViewer.J2;
        if (aofVar == null) {
            return;
        }
        aofVar.o0((long) (aofVar.U() * photoViewer.K8));
        photoViewer.J2.f0();
        photoViewer.g8.setProgress(photoViewer.K8);
        photoViewer.n();
        rb8 rb8Var = new rb8(this, (byte) 6);
        photoViewer.L2 = rb8Var;
        pm.i3(rb8Var, 860L);
    }

    @Override // q7
    public final void m() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override // q7
    public final void n() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            pm.r(photoViewer.B2);
        }
    }
}
