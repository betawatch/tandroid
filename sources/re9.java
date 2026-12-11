// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class re9 extends ty4 {
    public View a;
    public final /* synthetic */ vz5 b;

    public re9(vz5 vz5Var) {
        this.b = vz5Var;
    }

    @Override // ty4
    public final boolean a() {
        return ((ye9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ye9 ye9Var = (ye9) this.b.b;
        if (view != null) {
            if (ye9Var.U0 == null && ye9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            ye9Var.r1(view, x, y, true);
            int i = ye9Var.N1;
            if (ye9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                me9 me9Var = ye9Var.U0;
                if (me9Var != null) {
                    me9Var.d(i, view);
                } else {
                    ne9 ne9Var = ye9Var.V0;
                    if (ne9Var != null) {
                        ne9Var.c(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            qe9 qe9Var = new qe9(this, view, i, x, y);
            ye9Var.R1 = qe9Var;
            am.g3(qe9Var, ViewConfiguration.getPressedStateDuration());
            lw4 lw4Var = ye9Var.d1;
            if (lw4Var != null) {
                am.r(lw4Var);
                ye9Var.d1 = null;
                ye9Var.M1 = null;
                ye9Var.O1 = false;
                ye9Var.u1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ne9 ne9Var;
        ye9 ye9Var = (ye9) this.b.b;
        View view = this.a;
        if (view == null || (ne9Var = ye9Var.V0) == null || !ne9Var.o0(view)) {
            return false;
        }
        ye9Var.V0.O(this.a, motionEvent.getX(), motionEvent.getY());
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
        ye9 ye9Var = (ye9) this.b.b;
        View view = ye9Var.M1;
        if (view == null || (i = ye9Var.N1) == -1) {
            return;
        }
        oe9 oe9Var = ye9Var.W0;
        if (oe9Var != null) {
            if (oe9Var.d(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        pe9 pe9Var = ye9Var.X0;
        if (pe9Var == null || !pe9Var.c(motionEvent.getX() - ye9Var.M1.getX(), motionEvent.getY() - ye9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        ye9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ne9 ne9Var;
        View view = this.a;
        if (view == null || (ne9Var = ((ye9) this.b.b).V0) == null || !ne9Var.o0(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ye9 ye9Var = (ye9) this.b.b;
        View view = ye9Var.M1;
        if (view != null) {
            ne9 ne9Var = ye9Var.V0;
            if (ne9Var != null && ne9Var.o0(view)) {
                this.a = ye9Var.M1;
                return false;
            }
            b(ye9Var.M1, motionEvent);
        }
        return false;
    }
}
