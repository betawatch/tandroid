// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tab extends htc {
    public boolean W;
    public final /* synthetic */ vbb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tab(vbb vbbVar, Activity activity) {
        super(activity, null);
        this.a0 = vbbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            vbb vbbVar = this.a0;
            if (vbbVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = vbbVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - vbbVar.k0.getX(), motionEvent.getY() - vbbVar.k0.getY());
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

    @Override // htc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // htc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // htc
    public final void t() {
        vbb vbbVar = this.a0;
        vbbVar.q0(vbbVar.i0.getCurrentPosition(), true);
        vbbVar.r0(false, 0.0f);
    }

    @Override // htc
    public final void w(boolean z) {
        vbb vbbVar = this.a0;
        float positionAnimated = vbbVar.i0.getPositionAnimated();
        vbbVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        vbbVar.q0(Math.round(positionAnimated), true);
    }
}
