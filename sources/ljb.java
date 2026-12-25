// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ljb extends o4d {
    public boolean c0;
    public final /* synthetic */ mkb d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljb(mkb mkbVar, Activity activity) {
        super(activity, null);
        this.d0 = mkbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            mkb mkbVar = this.d0;
            if (mkbVar.n0 != null) {
                View currentView = getCurrentView();
                nm1 nm1Var = mkbVar.n0;
                if (currentView == nm1Var) {
                    boolean H = nm1Var.H(motionEvent.getX() - mkbVar.n0.getX(), motionEvent.getY() - mkbVar.n0.getY());
                    nm1Var.T0 = H;
                    if (H && nm1Var.d1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.c0 = z;
                    }
                }
            }
            z = false;
            this.c0 = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.c0 = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.c0 = false;
            }
            throw th;
        }
    }

    @Override // o4d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // o4d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // o4d
    public final void u() {
        mkb mkbVar = this.d0;
        mkbVar.x0(mkbVar.l0.getCurrentPosition(), true);
        mkbVar.y0(false, 0.0f);
    }

    @Override // o4d
    public final void w(boolean z) {
        mkb mkbVar = this.d0;
        float positionAnimated = mkbVar.l0.getPositionAnimated();
        mkbVar.y0(!z, positionAnimated);
        if (z) {
            return;
        }
        mkbVar.x0(Math.round(positionAnimated), true);
    }
}
