// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class le8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        jm4 jm4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        bh8 bh8Var = photoViewer.d9;
        if (bh8Var == null || (jm4Var = bh8Var.e) == null) {
            return;
        }
        jm4Var.J.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        jm4 jm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        bh8 bh8Var = photoViewer.d9;
        if (bh8Var == null || (jm4Var = bh8Var.e) == null) {
            return;
        }
        imf imfVar = jm4Var.J;
        imfVar.c(false);
        imfVar.b(z2);
        imfVar.d(true);
        bd bdVar = jm4Var.r;
        if (bdVar != null) {
            bdVar.invalidate();
        }
        bm4 bm4Var = jm4Var.p;
        if (bm4Var != null) {
            bm4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        jm4 jm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        bh8 bh8Var = photoViewer.d9;
        if (bh8Var == null || (jm4Var = bh8Var.e) == null) {
            return;
        }
        jm4Var.J.e(0L);
        if (z) {
            jm4Var.M = f;
            bd bdVar = jm4Var.r;
            if (bdVar != null) {
                bdVar.invalidate();
            }
            bm4 bm4Var = jm4Var.p;
            if (bm4Var != null) {
                bm4Var.invalidate();
            }
        }
    }
}
