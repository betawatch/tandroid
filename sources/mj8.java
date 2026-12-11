// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mj8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        ep4 ep4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var == null || (ep4Var = dm8Var.e) == null) {
            return;
        }
        ep4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        ep4 ep4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var == null || (ep4Var = dm8Var.e) == null) {
            return;
        }
        zmc zmcVar = ep4Var.I;
        zmcVar.c(false);
        zmcVar.b(z2);
        zmcVar.d(true);
        cp4 cp4Var = ep4Var.q;
        if (cp4Var != null) {
            cp4Var.invalidate();
        }
        wo4 wo4Var = ep4Var.o;
        if (wo4Var != null) {
            wo4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ep4 ep4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var == null || (ep4Var = dm8Var.e) == null) {
            return;
        }
        ep4Var.I.e(0L);
        if (z) {
            ep4Var.L = f;
            cp4 cp4Var = ep4Var.q;
            if (cp4Var != null) {
                cp4Var.invalidate();
            }
            wo4 wo4Var = ep4Var.o;
            if (wo4Var != null) {
                wo4Var.invalidate();
            }
        }
    }
}
