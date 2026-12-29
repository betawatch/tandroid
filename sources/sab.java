// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sab extends qjf {
    public boolean c0;
    public final /* synthetic */ sbb d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sab(sbb sbbVar, Activity activity) {
        super(activity, null);
        this.d0 = sbbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sbb sbbVar = this.d0;
            if (sbbVar.n0 != null) {
                View currentView = getCurrentView();
                zk1 zk1Var = sbbVar.n0;
                if (currentView == zk1Var) {
                    boolean H = zk1Var.H(motionEvent.getX() - sbbVar.n0.getX(), motionEvent.getY() - sbbVar.n0.getY());
                    zk1Var.T0 = H;
                    if (H && zk1Var.d1.b.canScrollHorizontally(-1)) {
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

    @Override // qjf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // qjf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // qjf
    public final void u() {
        sbb sbbVar = this.d0;
        sbbVar.x0(sbbVar.l0.getCurrentPosition(), true);
        sbbVar.y0(false, 0.0f);
    }

    @Override // qjf
    public final void w(boolean z) {
        sbb sbbVar = this.d0;
        float positionAnimated = sbbVar.l0.getPositionAnimated();
        sbbVar.y0(!z, positionAnimated);
        if (z) {
            return;
        }
        sbbVar.x0(Math.round(positionAnimated), true);
    }
}
