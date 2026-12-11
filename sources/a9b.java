// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a9b extends crc {
    public boolean W;
    public final /* synthetic */ cab a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9b(cab cabVar, Activity activity) {
        super(activity, null);
        this.a0 = cabVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            cab cabVar = this.a0;
            if (cabVar.k0 != null) {
                View currentView = getCurrentView();
                sk1 sk1Var = cabVar.k0;
                if (currentView == sk1Var) {
                    boolean H = sk1Var.H(motionEvent.getX() - cabVar.k0.getX(), motionEvent.getY() - cabVar.k0.getY());
                    sk1Var.Q0 = H;
                    if (H && sk1Var.a1.b.canScrollHorizontally(-1)) {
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

    @Override // crc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.W && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // crc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.W && z(motionEvent);
    }

    @Override // crc
    public final void s() {
        cab cabVar = this.a0;
        cabVar.q0(cabVar.i0.getCurrentPosition(), true);
        cabVar.r0(false, 0.0f);
    }

    @Override // crc
    public final void u(boolean z) {
        cab cabVar = this.a0;
        float positionAnimated = cabVar.i0.getPositionAnimated();
        cabVar.r0(!z, positionAnimated);
        if (z) {
            return;
        }
        cabVar.q0(Math.round(positionAnimated), true);
    }
}
