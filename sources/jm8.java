// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jm8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        tp4 tp4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.A1.d(false);
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var == null || (tp4Var = zo8Var.e) == null) {
            return;
        }
        tp4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        tp4 tp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var == null || (tp4Var = zo8Var.e) == null) {
            return;
        }
        jsc jscVar = tp4Var.I;
        jscVar.c(false);
        jscVar.b(z2);
        jscVar.d(true);
        es1 es1Var = tp4Var.q;
        if (es1Var != null) {
            es1Var.invalidate();
        }
        lp4 lp4Var = tp4Var.o;
        if (lp4Var != null) {
            lp4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        tp4 tp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var == null || (tp4Var = zo8Var.e) == null) {
            return;
        }
        tp4Var.I.e(0L);
        if (z) {
            tp4Var.L = f;
            es1 es1Var = tp4Var.q;
            if (es1Var != null) {
                es1Var.invalidate();
            }
            lp4 lp4Var = tp4Var.o;
            if (lp4Var != null) {
                lp4Var.invalidate();
            }
        }
    }
}
