// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f9b extends mrc {
    public boolean W;
    public final /* synthetic */ hab a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9b(hab habVar, Activity activity) {
        super(activity, null);
        this.a0 = habVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            hab habVar = this.a0;
            if (habVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = habVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - habVar.k0.getX(), motionEvent.getY() - habVar.k0.getY());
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

    @Override // mrc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mrc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // mrc
    public final void t() {
        hab habVar = this.a0;
        habVar.p0(habVar.i0.getCurrentPosition(), true);
        habVar.q0(false, 0.0f);
    }

    @Override // mrc
    public final void v(boolean z) {
        hab habVar = this.a0;
        float positionAnimated = habVar.i0.getPositionAnimated();
        habVar.q0(!z, positionAnimated);
        if (z) {
            return;
        }
        habVar.p0(Math.round(positionAnimated), true);
    }
}
