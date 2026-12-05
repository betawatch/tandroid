// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ii8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        zo4 zo4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var == null || (zo4Var = zk8Var.e) == null) {
            return;
        }
        zo4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        zo4 zo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var == null || (zo4Var = zk8Var.e) == null) {
            return;
        }
        hmc hmcVar = zo4Var.I;
        hmcVar.c(false);
        hmcVar.b(z2);
        hmcVar.d(true);
        xo4 xo4Var = zo4Var.q;
        if (xo4Var != null) {
            xo4Var.invalidate();
        }
        ro4 ro4Var = zo4Var.o;
        if (ro4Var != null) {
            ro4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zo4 zo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var == null || (zo4Var = zk8Var.e) == null) {
            return;
        }
        zo4Var.I.e(0L);
        if (z) {
            zo4Var.L = f;
            xo4 xo4Var = zo4Var.q;
            if (xo4Var != null) {
                xo4Var.invalidate();
            }
            ro4 ro4Var = zo4Var.o;
            if (ro4Var != null) {
                ro4Var.invalidate();
            }
        }
    }
}
