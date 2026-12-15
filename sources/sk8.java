// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sk8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        up4 up4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var == null || (up4Var = jn8Var.e) == null) {
            return;
        }
        up4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        up4 up4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var == null || (up4Var = jn8Var.e) == null) {
            return;
        }
        epc epcVar = up4Var.I;
        epcVar.c(false);
        epcVar.b(z2);
        epcVar.d(true);
        ls1 ls1Var = up4Var.q;
        if (ls1Var != null) {
            ls1Var.invalidate();
        }
        np4 np4Var = up4Var.o;
        if (np4Var != null) {
            np4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        up4 up4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var == null || (up4Var = jn8Var.e) == null) {
            return;
        }
        up4Var.I.e(0L);
        if (z) {
            up4Var.L = f;
            ls1 ls1Var = up4Var.q;
            if (ls1Var != null) {
                ls1Var.invalidate();
            }
            np4 np4Var = up4Var.o;
            if (np4Var != null) {
                np4Var.invalidate();
            }
        }
    }
}
