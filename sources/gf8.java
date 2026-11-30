// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gf8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        zm4 zm4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var == null || (zm4Var = wh8Var.e) == null) {
            return;
        }
        zm4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        zm4 zm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var == null || (zm4Var = wh8Var.e) == null) {
            return;
        }
        qic qicVar = zm4Var.I;
        qicVar.c(false);
        qicVar.b(z2);
        qicVar.d(true);
        xm4 xm4Var = zm4Var.q;
        if (xm4Var != null) {
            xm4Var.invalidate();
        }
        rm4 rm4Var = zm4Var.o;
        if (rm4Var != null) {
            rm4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zm4 zm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var == null || (zm4Var = wh8Var.e) == null) {
            return;
        }
        zm4Var.I.e(0L);
        if (z) {
            zm4Var.L = f;
            xm4 xm4Var = zm4Var.q;
            if (xm4Var != null) {
                xm4Var.invalidate();
            }
            rm4 rm4Var = zm4Var.o;
            if (rm4Var != null) {
                rm4Var.invalidate();
            }
        }
    }
}
