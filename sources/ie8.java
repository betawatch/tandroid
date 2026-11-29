// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ie8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        an4 an4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var == null || (an4Var = xg8Var.e) == null) {
            return;
        }
        an4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        an4 an4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var == null || (an4Var = xg8Var.e) == null) {
            return;
        }
        thc thcVar = an4Var.I;
        thcVar.c(false);
        thcVar.b(z2);
        thcVar.d(true);
        zc zcVar = an4Var.q;
        if (zcVar != null) {
            zcVar.invalidate();
        }
        tm4 tm4Var = an4Var.o;
        if (tm4Var != null) {
            tm4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        an4 an4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var == null || (an4Var = xg8Var.e) == null) {
            return;
        }
        an4Var.I.e(0L);
        if (z) {
            an4Var.L = f;
            zc zcVar = an4Var.q;
            if (zcVar != null) {
                zcVar.invalidate();
            }
            tm4 tm4Var = an4Var.o;
            if (tm4Var != null) {
                tm4Var.invalidate();
            }
        }
    }
}
