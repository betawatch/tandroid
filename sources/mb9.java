// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mb9 extends ix4 {
    public View a;
    public final /* synthetic */ jx5 b;

    public mb9(jx5 jx5Var) {
        this.b = jx5Var;
    }

    @Override // ix4
    public final boolean a() {
        return ((tb9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        tb9 tb9Var = (tb9) this.b.b;
        if (view != null) {
            if (tb9Var.U0 == null && tb9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            tb9Var.q1(view, x, y, true);
            int i = tb9Var.N1;
            if (tb9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                hb9 hb9Var = tb9Var.U0;
                if (hb9Var != null) {
                    hb9Var.c(i, view);
                } else {
                    ib9 ib9Var = tb9Var.V0;
                    if (ib9Var != null) {
                        ib9Var.h(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            lb9 lb9Var = new lb9(this, view, i, x, y);
            tb9Var.R1 = lb9Var;
            gl.e3(lb9Var, ViewConfiguration.getPressedStateDuration());
            bv4 bv4Var = tb9Var.d1;
            if (bv4Var != null) {
                gl.r(bv4Var);
                tb9Var.d1 = null;
                tb9Var.M1 = null;
                tb9Var.O1 = false;
                tb9Var.t1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ib9 ib9Var;
        tb9 tb9Var = (tb9) this.b.b;
        View view = this.a;
        if (view == null || (ib9Var = tb9Var.V0) == null || !ib9Var.f0(view)) {
            return false;
        }
        tb9Var.V0.H(this.a, motionEvent.getX(), motionEvent.getY());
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
        tb9 tb9Var = (tb9) this.b.b;
        View view = tb9Var.M1;
        if (view == null || (i = tb9Var.N1) == -1) {
            return;
        }
        jb9 jb9Var = tb9Var.W0;
        if (jb9Var != null) {
            if (jb9Var.c(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        kb9 kb9Var = tb9Var.X0;
        if (kb9Var == null || !kb9Var.h(motionEvent.getX() - tb9Var.M1.getX(), motionEvent.getY() - tb9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        tb9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ib9 ib9Var;
        View view = this.a;
        if (view == null || (ib9Var = ((tb9) this.b.b).V0) == null || !ib9Var.f0(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        tb9 tb9Var = (tb9) this.b.b;
        View view = tb9Var.M1;
        if (view != null) {
            ib9 ib9Var = tb9Var.V0;
            if (ib9Var != null && ib9Var.f0(view)) {
                this.a = tb9Var.M1;
                return false;
            }
            b(tb9Var.M1, motionEvent);
        }
        return false;
    }
}
