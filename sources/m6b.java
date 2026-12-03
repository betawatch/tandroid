// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m6b extends woc {
    public boolean W;
    public final /* synthetic */ p7b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6b(p7b p7bVar, Activity activity) {
        super(activity, null);
        this.a0 = p7bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            p7b p7bVar = this.a0;
            if (p7bVar.k0 != null) {
                View currentView = getCurrentView();
                kk1 kk1Var = p7bVar.k0;
                if (currentView == kk1Var) {
                    boolean H = kk1Var.H(motionEvent.getX() - p7bVar.k0.getX(), motionEvent.getY() - p7bVar.k0.getY());
                    kk1Var.Q0 = H;
                    if (H && kk1Var.a1.b.canScrollHorizontally(-1)) {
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

    @Override // woc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // woc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && A(motionEvent);
    }

    @Override // woc
    public final void t() {
        p7b p7bVar = this.a0;
        p7bVar.p0(p7bVar.i0.getCurrentPosition(), true);
        p7bVar.q0(false, 0.0f);
    }

    @Override // woc
    public final void v(boolean z) {
        p7b p7bVar = this.a0;
        float positionAnimated = p7bVar.i0.getPositionAnimated();
        p7bVar.q0(!z, positionAnimated);
        if (z) {
            return;
        }
        p7bVar.p0(Math.round(positionAnimated), true);
    }
}
