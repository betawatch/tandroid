// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qk8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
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
        hn8 hn8Var = photoViewer.W8;
        if (hn8Var == null || (up4Var = hn8Var.e) == null) {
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
        hn8 hn8Var = photoViewer.W8;
        if (hn8Var == null || (up4Var = hn8Var.e) == null) {
            return;
        }
        cpc cpcVar = up4Var.I;
        cpcVar.c(false);
        cpcVar.b(z2);
        cpcVar.d(true);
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
        hn8 hn8Var = photoViewer.W8;
        if (hn8Var == null || (up4Var = hn8Var.e) == null) {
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
