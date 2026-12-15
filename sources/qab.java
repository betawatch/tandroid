// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qab extends dtc {
    public boolean W;
    public final /* synthetic */ sbb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qab(sbb sbbVar, Activity activity) {
        super(activity, null);
        this.a0 = sbbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sbb sbbVar = this.a0;
            if (sbbVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = sbbVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - sbbVar.k0.getX(), motionEvent.getY() - sbbVar.k0.getY());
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

    @Override // dtc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // dtc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // dtc
    public final void t() {
        sbb sbbVar = this.a0;
        sbbVar.q0(sbbVar.i0.getCurrentPosition(), true);
        sbbVar.r0(false, 0.0f);
    }

    @Override // dtc
    public final void w(boolean z) {
        sbb sbbVar = this.a0;
        float positionAnimated = sbbVar.i0.getPositionAnimated();
        sbbVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        sbbVar.q0(Math.round(positionAnimated), true);
    }
}
