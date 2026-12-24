// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uh9 extends qz4 {
    public View a;
    public final /* synthetic */ h16 b;

    public uh9(h16 h16Var) {
        this.b = h16Var;
    }

    @Override // qz4
    public final boolean a() {
        return ((bi9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        bi9 bi9Var = (bi9) this.b.b;
        if (view != null) {
            if (bi9Var.U0 == null && bi9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            bi9Var.s1(view, x, y, true);
            int i = bi9Var.N1;
            if (bi9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                ph9 ph9Var = bi9Var.U0;
                if (ph9Var != null) {
                    ph9Var.e(i, view);
                } else {
                    qh9 qh9Var = bi9Var.V0;
                    if (qh9Var != null) {
                        qh9Var.f(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            th9 th9Var = new th9(this, view, i, x, y);
            bi9Var.R1 = th9Var;
            bm.h3(th9Var, ViewConfiguration.getPressedStateDuration());
            ix4 ix4Var = bi9Var.d1;
            if (ix4Var != null) {
                bm.r(ix4Var);
                bi9Var.d1 = null;
                bi9Var.M1 = null;
                bi9Var.O1 = false;
                bi9Var.v1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qh9 qh9Var;
        bi9 bi9Var = (bi9) this.b.b;
        View view = this.a;
        if (view == null || (qh9Var = bi9Var.V0) == null || !qh9Var.v(view)) {
            return false;
        }
        bi9Var.V0.s(this.a, motionEvent.getX(), motionEvent.getY());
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
        bi9 bi9Var = (bi9) this.b.b;
        View view = bi9Var.M1;
        if (view == null || (i = bi9Var.N1) == -1) {
            return;
        }
        rh9 rh9Var = bi9Var.W0;
        if (rh9Var != null) {
            if (rh9Var.e(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        sh9 sh9Var = bi9Var.X0;
        if (sh9Var == null || !sh9Var.f(motionEvent.getX() - bi9Var.M1.getX(), motionEvent.getY() - bi9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        bi9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        qh9 qh9Var;
        View view = this.a;
        if (view == null || (qh9Var = ((bi9) this.b.b).V0) == null || !qh9Var.v(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bi9 bi9Var = (bi9) this.b.b;
        View view = bi9Var.M1;
        if (view != null) {
            qh9 qh9Var = bi9Var.V0;
            if (qh9Var != null && qh9Var.v(view)) {
                this.a = bi9Var.M1;
                return false;
            }
            b(bi9Var.M1, motionEvent);
        }
        return false;
    }
}
