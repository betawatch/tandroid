// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pk8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        tp4 tp4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        gn8 gn8Var = photoViewer.W8;
        if (gn8Var == null || (tp4Var = gn8Var.e) == null) {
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
        gn8 gn8Var = photoViewer.W8;
        if (gn8Var == null || (tp4Var = gn8Var.e) == null) {
            return;
        }
        apc apcVar = tp4Var.I;
        apcVar.c(false);
        apcVar.b(z2);
        apcVar.d(true);
        ls1 ls1Var = tp4Var.q;
        if (ls1Var != null) {
            ls1Var.invalidate();
        }
        mp4 mp4Var = tp4Var.o;
        if (mp4Var != null) {
            mp4Var.invalidate();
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
        gn8 gn8Var = photoViewer.W8;
        if (gn8Var == null || (tp4Var = gn8Var.e) == null) {
            return;
        }
        tp4Var.I.e(0L);
        if (z) {
            tp4Var.L = f;
            ls1 ls1Var = tp4Var.q;
            if (ls1Var != null) {
                ls1Var.invalidate();
            }
            mp4 mp4Var = tp4Var.o;
            if (mp4Var != null) {
                mp4Var.invalidate();
            }
        }
    }
}
