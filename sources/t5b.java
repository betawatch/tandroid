// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class t5b extends boc {
    public boolean W;
    public final /* synthetic */ w6b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5b(w6b w6bVar, Activity activity) {
        super(activity, null);
        this.a0 = w6bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            w6b w6bVar = this.a0;
            if (w6bVar.k0 != null) {
                View currentView = getCurrentView();
                wj1 wj1Var = w6bVar.k0;
                if (currentView == wj1Var) {
                    boolean H = wj1Var.H(motionEvent.getX() - w6bVar.k0.getX(), motionEvent.getY() - w6bVar.k0.getY());
                    wj1Var.Q0 = H;
                    if (H && wj1Var.a1.b.canScrollHorizontally(-1)) {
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

    @Override // boc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // boc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && B(motionEvent);
    }

    @Override // boc
    public final void t() {
        w6b w6bVar = this.a0;
        w6bVar.p0(w6bVar.i0.getCurrentPosition(), true);
        w6bVar.q0(false, 0.0f);
    }

    @Override // boc
    public final void v(boolean z) {
        w6b w6bVar = this.a0;
        float positionAnimated = w6bVar.i0.getPositionAnimated();
        w6bVar.q0(!z, positionAnimated);
        if (z) {
            return;
        }
        w6bVar.p0(Math.round(positionAnimated), true);
    }
}
