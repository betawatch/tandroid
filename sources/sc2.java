// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sc2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        an4 an4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bd2 bd2Var = (bd2) obj;
                bd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bd2Var.bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                xg8 xg8Var = photoViewer.V8;
                if (xg8Var != null && (an4Var = xg8Var.e) != null) {
                    an4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        an4 an4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bd2 bd2Var = (bd2) obj;
                thc thcVar = bd2Var.bc;
                thcVar.n = new p15(this);
                thcVar.c(false);
                bd2Var.bc.b(!z);
                bd2Var.bc.d(true);
                bd2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                xg8 xg8Var = photoViewer.V8;
                if (xg8Var != null && (an4Var = xg8Var.e) != null) {
                    thc thcVar2 = an4Var.I;
                    thcVar2.c(false);
                    thcVar2.b(z2);
                    thcVar2.d(true);
                    zc zcVar = an4Var.q;
                    if (zcVar != null) {
                        zcVar.invalidate();
                    }
                    tm4 tm4Var = an4Var.o;
                    if (tm4Var != null) {
                        tm4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        an4 an4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bd2 bd2Var = (bd2) obj;
                bd2Var.bc.e(Math.abs(j));
                if (z) {
                    bd2Var.Q5.b0 = f;
                    bd2Var.W3();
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
                xg8 xg8Var = photoViewer.V8;
                if (xg8Var != null && (an4Var = xg8Var.e) != null) {
                    an4Var.I.e(0L);
                    if (z) {
                        an4Var.L = f;
                        zc zcVar = an4Var.q;
                        if (zcVar != null) {
                            zcVar.invalidate();
                        }
                        tm4 tm4Var = an4Var.o;
                        if (tm4Var != null) {
                            tm4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
