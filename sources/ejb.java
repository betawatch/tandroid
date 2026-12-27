// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ejb extends qne {
    public boolean c0;
    public final /* synthetic */ fkb d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejb(fkb fkbVar, Activity activity) {
        super(activity, null);
        this.d0 = fkbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            fkb fkbVar = this.d0;
            if (fkbVar.n0 != null) {
                View currentView = getCurrentView();
                im1 im1Var = fkbVar.n0;
                if (currentView == im1Var) {
                    boolean H = im1Var.H(motionEvent.getX() - fkbVar.n0.getX(), motionEvent.getY() - fkbVar.n0.getY());
                    im1Var.T0 = H;
                    if (H && im1Var.d1.b.canScrollHorizontally(-1)) {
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

    @Override // qne, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // qne, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // qne
    public final void t() {
        fkb fkbVar = this.d0;
        fkbVar.x0(fkbVar.l0.getCurrentPosition(), true);
        fkbVar.y0(false, 0.0f);
    }

    @Override // qne
    public final void v(boolean z) {
        fkb fkbVar = this.d0;
        float positionAnimated = fkbVar.l0.getPositionAnimated();
        fkbVar.y0(!z, positionAnimated);
        if (z) {
            return;
        }
        fkbVar.x0(Math.round(positionAnimated), true);
    }
}
