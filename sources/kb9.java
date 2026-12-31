// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kb9 extends wx4 {
    public View a;
    public final /* synthetic */ xx5 b;

    public kb9(xx5 xx5Var) {
        this.b = xx5Var;
    }

    @Override // wx4
    public final boolean a() {
        return ((rb9) this.b.b).a1 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        rb9 rb9Var = (rb9) this.b.b;
        if (view != null) {
            if (rb9Var.X0 == null && rb9Var.Y0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            rb9Var.s1(view, x, y, true);
            int i = rb9Var.Q1;
            if (rb9Var.T1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                fb9 fb9Var = rb9Var.X0;
                if (fb9Var != null) {
                    fb9Var.f(i, view);
                } else {
                    gb9 gb9Var = rb9Var.Y0;
                    if (gb9Var != null) {
                        gb9Var.e(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            jb9 jb9Var = new jb9(this, view, i, x, y);
            rb9Var.U1 = jb9Var;
            pm.i3(jb9Var, ViewConfiguration.getPressedStateDuration());
            pv4 pv4Var = rb9Var.g1;
            if (pv4Var != null) {
                pm.r(pv4Var);
                rb9Var.g1 = null;
                rb9Var.P1 = null;
                rb9Var.R1 = false;
                rb9Var.v1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        gb9 gb9Var;
        rb9 rb9Var = (rb9) this.b.b;
        View view = this.a;
        if (view == null || (gb9Var = rb9Var.Y0) == null || !gb9Var.u(view)) {
            return false;
        }
        rb9Var.Y0.o(this.a, motionEvent.getX(), motionEvent.getY());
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
        rb9 rb9Var = (rb9) this.b.b;
        View view = rb9Var.P1;
        if (view == null || (i = rb9Var.Q1) == -1) {
            return;
        }
        hb9 hb9Var = rb9Var.Z0;
        if (hb9Var != null) {
            if (hb9Var.f(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        ib9 ib9Var = rb9Var.a1;
        if (ib9Var == null || !ib9Var.e(motionEvent.getX() - rb9Var.P1.getX(), motionEvent.getY() - rb9Var.P1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        rb9Var.b1 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gb9 gb9Var;
        View view = this.a;
        if (view == null || (gb9Var = ((rb9) this.b.b).Y0) == null || !gb9Var.u(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rb9 rb9Var = (rb9) this.b.b;
        View view = rb9Var.P1;
        if (view != null) {
            gb9 gb9Var = rb9Var.Y0;
            if (gb9Var != null && gb9Var.u(view)) {
                this.a = rb9Var.P1;
                return false;
            }
            b(rb9Var.P1, motionEvent);
        }
        return false;
    }
}
