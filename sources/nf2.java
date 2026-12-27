// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nf2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                wf2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                wf2Var.nc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    mu4Var.J.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                yje yjeVar = wf2Var.nc;
                yjeVar.n = new xv6(this);
                yjeVar.c(false);
                wf2Var.nc.b(!z);
                wf2Var.nc.d(true);
                wf2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    yje yjeVar2 = mu4Var.J;
                    yjeVar2.c(false);
                    yjeVar2.b(z2);
                    yjeVar2.d(true);
                    dd ddVar = mu4Var.r;
                    if (ddVar != null) {
                        ddVar.invalidate();
                    }
                    eu4 eu4Var = mu4Var.p;
                    if (eu4Var != null) {
                        eu4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                wf2Var.nc.e(Math.abs(j));
                if (z) {
                    wf2Var.W5.b0 = f;
                    wf2Var.o4();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.e(Math.abs(j));
                if (z) {
                    photoViewer.t3.h(false, f);
                    photoViewer.u3.invalidate();
                }
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    mu4Var.J.e(0L);
                    if (z) {
                        mu4Var.M = f;
                        dd ddVar = mu4Var.r;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                        eu4 eu4Var = mu4Var.p;
                        if (eu4Var != null) {
                            eu4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
