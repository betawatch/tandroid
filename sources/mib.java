// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mib extends p3d {
    public boolean c0;
    public final /* synthetic */ njb d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mib(njb njbVar, Activity activity) {
        super(activity, null);
        this.d0 = njbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            njb njbVar = this.d0;
            if (njbVar.n0 != null) {
                View currentView = getCurrentView();
                rl1 rl1Var = njbVar.n0;
                if (currentView == rl1Var) {
                    boolean H = rl1Var.H(motionEvent.getX() - njbVar.n0.getX(), motionEvent.getY() - njbVar.n0.getY());
                    rl1Var.T0 = H;
                    if (H && rl1Var.d1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.c0 = z;
                    }
                }
            }
            z = false;
            this.c0 = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.c0 = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.c0 = false;
            }
            throw th;
        }
    }

    @Override // p3d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // p3d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // p3d
    public final void u() {
        njb njbVar = this.d0;
        njbVar.w0(njbVar.l0.getCurrentPosition(), true);
        njbVar.x0(false, 0.0f);
    }

    @Override // p3d
    public final void w(boolean z) {
        njb njbVar = this.d0;
        float positionAnimated = njbVar.l0.getPositionAnimated();
        njbVar.x0(!z, positionAnimated);
        if (z) {
            return;
        }
        njbVar.w0(Math.round(positionAnimated), true);
    }
}
