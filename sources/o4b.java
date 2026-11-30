// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o4b extends umc {
    public boolean W;
    public final /* synthetic */ q5b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4b(q5b q5bVar, Activity activity) {
        super(activity, null);
        this.a0 = q5bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q5b q5bVar = this.a0;
            if (q5bVar.k0 != null) {
                View currentView = getCurrentView();
                kj1 kj1Var = q5bVar.k0;
                if (currentView == kj1Var) {
                    boolean H = kj1Var.H(motionEvent.getX() - q5bVar.k0.getX(), motionEvent.getY() - q5bVar.k0.getY());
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

    @Override // umc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // umc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && C(motionEvent);
    }

    @Override // umc
    public final void v() {
        q5b q5bVar = this.a0;
        q5bVar.o0(q5bVar.i0.getCurrentPosition(), true);
        q5bVar.p0(false, 0.0f);
    }

    @Override // umc
    public final void x(boolean z) {
        q5b q5bVar = this.a0;
        float positionAnimated = q5bVar.i0.getPositionAnimated();
        q5bVar.p0(!z, positionAnimated);
        if (z) {
            return;
        }
        q5bVar.o0(Math.round(positionAnimated), true);
    }
}
