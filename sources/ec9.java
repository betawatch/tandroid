// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ec9 extends by4 {
    public View a;
    public final /* synthetic */ cy5 b;

    public ec9(cy5 cy5Var) {
        this.b = cy5Var;
    }

    @Override // by4
    public final boolean a() {
        return ((lc9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        lc9 lc9Var = (lc9) this.b.b;
        if (view != null) {
            if (lc9Var.U0 == null && lc9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            lc9Var.r1(view, x, y, true);
            int i = lc9Var.N1;
            if (lc9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                zb9 zb9Var = lc9Var.U0;
                if (zb9Var != null) {
                    zb9Var.c(i, view);
                } else {
                    ac9 ac9Var = lc9Var.V0;
                    if (ac9Var != null) {
                        ac9Var.h(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            dc9 dc9Var = new dc9(this, view, i, x, y);
            lc9Var.R1 = dc9Var;
            ol.e3(dc9Var, ViewConfiguration.getPressedStateDuration());
            tv4 tv4Var = lc9Var.d1;
            if (tv4Var != null) {
                ol.r(tv4Var);
                lc9Var.d1 = null;
                lc9Var.M1 = null;
                lc9Var.O1 = false;
                lc9Var.u1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ac9 ac9Var;
        lc9 lc9Var = (lc9) this.b.b;
        View view = this.a;
        if (view == null || (ac9Var = lc9Var.V0) == null || !ac9Var.f0(view)) {
            return false;
        }
        lc9Var.V0.J(this.a, motionEvent.getX(), motionEvent.getY());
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
        lc9 lc9Var = (lc9) this.b.b;
        View view = lc9Var.M1;
        if (view == null || (i = lc9Var.N1) == -1) {
            return;
        }
        bc9 bc9Var = lc9Var.W0;
        if (bc9Var != null) {
            if (bc9Var.c(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        cc9 cc9Var = lc9Var.X0;
        if (cc9Var == null || !cc9Var.h(motionEvent.getX() - lc9Var.M1.getX(), motionEvent.getY() - lc9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        lc9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ac9 ac9Var;
        View view = this.a;
        if (view == null || (ac9Var = ((lc9) this.b.b).V0) == null || !ac9Var.f0(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        lc9 lc9Var = (lc9) this.b.b;
        View view = lc9Var.M1;
        if (view != null) {
            ac9 ac9Var = lc9Var.V0;
            if (ac9Var != null && ac9Var.f0(view)) {
                this.a = lc9Var.M1;
                return false;
            }
            b(lc9Var.M1, motionEvent);
        }
        return false;
    }
}
