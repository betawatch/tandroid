// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ik8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        oq4 oq4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var == null || (oq4Var = xm8Var.e) == null) {
            return;
        }
        oq4Var.J.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        oq4 oq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var == null || (oq4Var = xm8Var.e) == null) {
            return;
        }
        jaf jafVar = oq4Var.J;
        jafVar.c(false);
        jafVar.b(z2);
        jafVar.d(true);
        zc zcVar = oq4Var.r;
        if (zcVar != null) {
            zcVar.invalidate();
        }
        gq4 gq4Var = oq4Var.p;
        if (gq4Var != null) {
            gq4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        oq4 oq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var == null || (oq4Var = xm8Var.e) == null) {
            return;
        }
        oq4Var.J.e(0L);
        if (z) {
            oq4Var.M = f;
            zc zcVar = oq4Var.r;
            if (zcVar != null) {
                zcVar.invalidate();
            }
            gq4 gq4Var = oq4Var.p;
            if (gq4Var != null) {
                gq4Var.invalidate();
            }
        }
    }
}
