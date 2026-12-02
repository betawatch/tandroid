// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pc2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        wn4 wn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                yc2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                yc2Var.bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                cj8 cj8Var = photoViewer.V8;
                if (cj8Var != null && (wn4Var = cj8Var.e) != null) {
                    wn4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        wn4 wn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                yjc yjcVar = yc2Var.bc;
                yjcVar.n = new sed(this);
                yjcVar.c(false);
                yc2Var.bc.b(!z);
                yc2Var.bc.d(true);
                yc2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                cj8 cj8Var = photoViewer.V8;
                if (cj8Var != null && (wn4Var = cj8Var.e) != null) {
                    yjc yjcVar2 = wn4Var.I;
                    yjcVar2.c(false);
                    yjcVar2.b(z2);
                    yjcVar2.d(true);
                    un4 un4Var = wn4Var.q;
                    if (un4Var != null) {
                        un4Var.invalidate();
                    }
                    nn4 nn4Var = wn4Var.o;
                    if (nn4Var != null) {
                        nn4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        wn4 wn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                yc2Var.bc.e(Math.abs(j));
                if (z) {
                    yc2Var.Q5.b0 = f;
                    yc2Var.W3();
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
                cj8 cj8Var = photoViewer.V8;
                if (cj8Var != null && (wn4Var = cj8Var.e) != null) {
                    wn4Var.I.e(0L);
                    if (z) {
                        wn4Var.L = f;
                        un4 un4Var = wn4Var.q;
                        if (un4Var != null) {
                            un4Var.invalidate();
                        }
                        nn4 nn4Var = wn4Var.o;
                        if (nn4Var != null) {
                            nn4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
