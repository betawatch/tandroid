// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nab extends vsc {
    public boolean W;
    public final /* synthetic */ pbb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nab(pbb pbbVar, Activity activity) {
        super(activity, null);
        this.a0 = pbbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            pbb pbbVar = this.a0;
            if (pbbVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = pbbVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - pbbVar.k0.getX(), motionEvent.getY() - pbbVar.k0.getY());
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

    @Override // vsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // vsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // vsc
    public final void t() {
        pbb pbbVar = this.a0;
        pbbVar.q0(pbbVar.i0.getCurrentPosition(), true);
        pbbVar.r0(false, 0.0f);
    }

    @Override // vsc
    public final void w(boolean z) {
        pbb pbbVar = this.a0;
        float positionAnimated = pbbVar.i0.getPositionAnimated();
        pbbVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        pbbVar.q0(Math.round(positionAnimated), true);
    }
}
