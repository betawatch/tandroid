// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i3b extends mlc {
    public boolean W;
    public final /* synthetic */ k4b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3b(k4b k4bVar, Activity activity) {
        super(activity, null);
        this.a0 = k4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            k4b k4bVar = this.a0;
            if (k4bVar.k0 != null) {
                View currentView = getCurrentView();
                kj1 kj1Var = k4bVar.k0;
                if (currentView == kj1Var) {
                    boolean H = kj1Var.H(motionEvent.getX() - k4bVar.k0.getX(), motionEvent.getY() - k4bVar.k0.getY());
                    kj1Var.Q0 = H;
                    if (H && kj1Var.a1.b.canScrollHorizontally(-1)) {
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

    @Override // mlc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && C(motionEvent);
    }

    @Override // mlc
    public final void v() {
        k4b k4bVar = this.a0;
        k4bVar.n0(k4bVar.i0.getCurrentPosition(), true);
        k4bVar.o0(false, 0.0f);
    }

    @Override // mlc
    public final void x(boolean z) {
        k4b k4bVar = this.a0;
        float positionAnimated = k4bVar.i0.getPositionAnimated();
        k4bVar.o0(!z, positionAnimated);
        if (z) {
            return;
        }
        k4bVar.n0(Math.round(positionAnimated), true);
    }
}
