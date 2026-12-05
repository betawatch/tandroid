// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a8b extends mqc {
    public boolean W;
    public final /* synthetic */ c9b a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8b(c9b c9bVar, Activity activity) {
        super(activity, null);
        this.a0 = c9bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c9b c9bVar = this.a0;
            if (c9bVar.k0 != null) {
                View currentView = getCurrentView();
                jk1 jk1Var = c9bVar.k0;
                if (currentView == jk1Var) {
                    boolean H = jk1Var.H(motionEvent.getX() - c9bVar.k0.getX(), motionEvent.getY() - c9bVar.k0.getY());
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

    @Override // mqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && A(motionEvent);
    }

    @Override // mqc
    public final void t() {
        c9b c9bVar = this.a0;
        c9bVar.p0(c9bVar.i0.getCurrentPosition(), true);
        c9bVar.q0(false, 0.0f);
    }

    @Override // mqc
    public final void v(boolean z) {
        c9b c9bVar = this.a0;
        float positionAnimated = c9bVar.i0.getPositionAnimated();
        c9bVar.q0(!z, positionAnimated);
        if (z) {
            return;
        }
        c9bVar.p0(Math.round(positionAnimated), true);
    }
}
