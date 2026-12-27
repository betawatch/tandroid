// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sr8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        lu4 lu4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        hu8 hu8Var = photoViewer.Z8;
        if (hu8Var == null || (lu4Var = hu8Var.e) == null) {
            return;
        }
        lu4Var.J.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        lu4 lu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        hu8 hu8Var = photoViewer.Z8;
        if (hu8Var == null || (lu4Var = hu8Var.e) == null) {
            return;
        }
        jie jieVar = lu4Var.J;
        jieVar.c(false);
        jieVar.b(z2);
        jieVar.d(true);
        dd ddVar = lu4Var.r;
        if (ddVar != null) {
            ddVar.invalidate();
        }
        du4 du4Var = lu4Var.p;
        if (du4Var != null) {
            du4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        lu4 lu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        hu8 hu8Var = photoViewer.Z8;
        if (hu8Var == null || (lu4Var = hu8Var.e) == null) {
            return;
        }
        lu4Var.J.e(0L);
        if (z) {
            lu4Var.M = f;
            dd ddVar = lu4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            du4 du4Var = lu4Var.p;
            if (du4Var != null) {
                du4Var.invalidate();
            }
        }
    }
}
