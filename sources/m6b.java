// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                jk1 jk1Var = p7bVar.k0;
                if (currentView == jk1Var) {
                    boolean H = jk1Var.H(motionEvent.getX() - p7bVar.k0.getX(), motionEvent.getY() - p7bVar.k0.getY());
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
