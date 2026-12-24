// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class od2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                yd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                yd2Var.gc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i1(obtain);
                photoViewer.A1.d(false);
                zo8 zo8Var = photoViewer.W8;
                if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
                    tp4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                jsc jscVar = yd2Var.gc;
                jscVar.n = new d65(this);
                jscVar.c(false);
                yd2Var.gc.b(!z);
                yd2Var.gc.d(true);
                yd2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                zo8 zo8Var = photoViewer.W8;
                if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
                    jsc jscVar2 = tp4Var.I;
                    jscVar2.c(false);
                    jscVar2.b(z2);
                    jscVar2.d(true);
                    es1 es1Var = tp4Var.q;
                    if (es1Var != null) {
                        es1Var.invalidate();
                    }
                    lp4 lp4Var = tp4Var.o;
                    if (lp4Var != null) {
                        lp4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                yd2Var.gc.e(Math.abs(j));
                if (z) {
                    yd2Var.T5.b0 = f;
                    yd2Var.l4();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.e(Math.abs(j));
                if (z) {
                    photoViewer.q3.h(false, f);
                    photoViewer.r3.invalidate();
                }
                zo8 zo8Var = photoViewer.W8;
                if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
                    tp4Var.I.e(0L);
                    if (z) {
                        tp4Var.L = f;
                        es1 es1Var = tp4Var.q;
                        if (es1Var != null) {
                            es1Var.invalidate();
                        }
                        lp4 lp4Var = tp4Var.o;
                        if (lp4Var != null) {
                            lp4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
