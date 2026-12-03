// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fc9 extends dy4 {
    public View a;
    public final /* synthetic */ ey5 b;

    public fc9(ey5 ey5Var) {
        this.b = ey5Var;
    }

    @Override // dy4
    public final boolean a() {
        return ((mc9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        mc9 mc9Var = (mc9) this.b.b;
        if (view != null) {
            if (mc9Var.U0 == null && mc9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            mc9Var.r1(view, x, y, true);
            int i = mc9Var.N1;
            if (mc9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                ac9 ac9Var = mc9Var.U0;
                if (ac9Var != null) {
                    ac9Var.c(i, view);
                } else {
                    bc9 bc9Var = mc9Var.V0;
                    if (bc9Var != null) {
                        bc9Var.h(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            ec9 ec9Var = new ec9(this, view, i, x, y);
            mc9Var.R1 = ec9Var;
            pl.f3(ec9Var, ViewConfiguration.getPressedStateDuration());
            vv4 vv4Var = mc9Var.d1;
            if (vv4Var != null) {
                pl.r(vv4Var);
                mc9Var.d1 = null;
                mc9Var.M1 = null;
                mc9Var.O1 = false;
                mc9Var.u1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bc9 bc9Var;
        mc9 mc9Var = (mc9) this.b.b;
        View view = this.a;
        if (view == null || (bc9Var = mc9Var.V0) == null || !bc9Var.f0(view)) {
            return false;
        }
        mc9Var.V0.J(this.a, motionEvent.getX(), motionEvent.getY());
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        int i;
        mc9 mc9Var = (mc9) this.b.b;
        View view = mc9Var.M1;
        if (view == null || (i = mc9Var.N1) == -1) {
            return;
        }
        cc9 cc9Var = mc9Var.W0;
        if (cc9Var != null) {
            if (cc9Var.c(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        dc9 dc9Var = mc9Var.X0;
        if (dc9Var == null || !dc9Var.h(motionEvent.getX() - mc9Var.M1.getX(), motionEvent.getY() - mc9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        mc9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        bc9 bc9Var;
        View view = this.a;
        if (view == null || (bc9Var = ((mc9) this.b.b).V0) == null || !bc9Var.f0(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        mc9 mc9Var = (mc9) this.b.b;
        View view = mc9Var.M1;
        if (view != null) {
            bc9 bc9Var = mc9Var.V0;
            if (bc9Var != null && bc9Var.f0(view)) {
                this.a = mc9Var.M1;
                return false;
            }
            b(mc9Var.M1, motionEvent);
        }
        return false;
    }
}
