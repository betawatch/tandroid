// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o3b extends xlc {
    public boolean W;
    public final /* synthetic */ q4b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3b(q4b q4bVar, Activity activity) {
        super(activity, null);
        this.a0 = q4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q4b q4bVar = this.a0;
            if (q4bVar.k0 != null) {
                View currentView = getCurrentView();
                jk1 jk1Var = q4bVar.k0;
                if (currentView == jk1Var) {
                    boolean H = jk1Var.H(motionEvent.getX() - q4bVar.k0.getX(), motionEvent.getY() - q4bVar.k0.getY());
                    jk1Var.Q0 = H;
                    if (H && jk1Var.a1.b.canScrollHorizontally(-1)) {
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

    @Override // xlc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // xlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && C(motionEvent);
    }

    @Override // xlc
    public final void v() {
        q4b q4bVar = this.a0;
        q4bVar.p0(q4bVar.i0.getCurrentPosition(), true);
        q4bVar.q0(false, 0.0f);
    }

    @Override // xlc
    public final void x(boolean z) {
        q4b q4bVar = this.a0;
        float positionAnimated = q4bVar.i0.getPositionAnimated();
        q4bVar.q0(!z, positionAnimated);
        if (z) {
            return;
        }
        q4bVar.p0(Math.round(positionAnimated), true);
    }
}
