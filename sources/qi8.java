// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qi8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        ap4 ap4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        gl8 gl8Var = photoViewer.V8;
        if (gl8Var == null || (ap4Var = gl8Var.e) == null) {
            return;
        }
        ap4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        ap4 ap4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        gl8 gl8Var = photoViewer.V8;
        if (gl8Var == null || (ap4Var = gl8Var.e) == null) {
            return;
        }
        omc omcVar = ap4Var.I;
        omcVar.c(false);
        omcVar.b(z2);
        omcVar.d(true);
        yo4 yo4Var = ap4Var.q;
        if (yo4Var != null) {
            yo4Var.invalidate();
        }
        so4 so4Var = ap4Var.o;
        if (so4Var != null) {
            so4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ap4 ap4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        gl8 gl8Var = photoViewer.V8;
        if (gl8Var == null || (ap4Var = gl8Var.e) == null) {
            return;
        }
        ap4Var.I.e(0L);
        if (z) {
            ap4Var.L = f;
            yo4 yo4Var = ap4Var.q;
            if (yo4Var != null) {
                yo4Var.invalidate();
            }
            so4 so4Var = ap4Var.o;
            if (so4Var != null) {
                so4Var.invalidate();
            }
        }
    }
}
