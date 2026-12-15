// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pd2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        up4 up4Var;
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
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                jn8 jn8Var = photoViewer.W8;
                if (jn8Var != null && (up4Var = jn8Var.e) != null) {
                    up4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        up4 up4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                epc epcVar = yd2Var.gc;
                epcVar.n = new bw9(this, (byte) 23);
                epcVar.c(false);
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
                jn8 jn8Var = photoViewer.W8;
                if (jn8Var != null && (up4Var = jn8Var.e) != null) {
                    epc epcVar2 = up4Var.I;
                    epcVar2.c(false);
                    epcVar2.b(z2);
                    epcVar2.d(true);
                    ls1 ls1Var = up4Var.q;
                    if (ls1Var != null) {
                        ls1Var.invalidate();
                    }
                    np4 np4Var = up4Var.o;
                    if (np4Var != null) {
                        np4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        up4 up4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                yd2Var.gc.e(Math.abs(j));
                if (z) {
                    yd2Var.T5.b0 = f;
                    yd2Var.b4();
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
                jn8 jn8Var = photoViewer.W8;
                if (jn8Var != null && (up4Var = jn8Var.e) != null) {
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
                            break;
                        }
                    }
                }
                break;
        }
    }
}
