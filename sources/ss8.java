// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ss8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        mu4 mu4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var == null || (mu4Var = hv8Var.e) == null) {
            return;
        }
        mu4Var.J.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        mu4 mu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var == null || (mu4Var = hv8Var.e) == null) {
            return;
        }
        yje yjeVar = mu4Var.J;
        yjeVar.c(false);
        yjeVar.b(z2);
        yjeVar.d(true);
        dd ddVar = mu4Var.r;
        if (ddVar != null) {
            ddVar.invalidate();
        }
        eu4 eu4Var = mu4Var.p;
        if (eu4Var != null) {
            eu4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        mu4 mu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var == null || (mu4Var = hv8Var.e) == null) {
            return;
        }
        mu4Var.J.e(0L);
        if (z) {
            mu4Var.M = f;
            dd ddVar = mu4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            eu4 eu4Var = mu4Var.p;
            if (eu4Var != null) {
                eu4Var.invalidate();
            }
        }
    }
}
