// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rab extends ftc {
    public boolean W;
    public final /* synthetic */ tbb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rab(tbb tbbVar, Activity activity) {
        super(activity, null);
        this.a0 = tbbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            tbb tbbVar = this.a0;
            if (tbbVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = tbbVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - tbbVar.k0.getX(), motionEvent.getY() - tbbVar.k0.getY());
                    vk1Var.Q0 = H;
                    if (H && vk1Var.a1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.W = z;
                    }
                }
            }
            z = false;
            this.W = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.W = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.W = false;
            }
            throw th;
        }
    }

    @Override // ftc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ftc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // ftc
    public final void t() {
        tbb tbbVar = this.a0;
        tbbVar.q0(tbbVar.i0.getCurrentPosition(), true);
        tbbVar.r0(false, 0.0f);
    }

    @Override // ftc
    public final void w(boolean z) {
        tbb tbbVar = this.a0;
        float positionAnimated = tbbVar.i0.getPositionAnimated();
        tbbVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        tbbVar.q0(Math.round(positionAnimated), true);
    }
}
