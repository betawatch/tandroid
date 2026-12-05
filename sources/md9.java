// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class md9 extends ly4 {
    public View a;
    public final /* synthetic */ oy5 b;

    public md9(oy5 oy5Var) {
        this.b = oy5Var;
    }

    @Override // ly4
    public final boolean a() {
        return ((td9) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        td9 td9Var = (td9) this.b.b;
        if (view != null) {
            if (td9Var.U0 == null && td9Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            td9Var.q1(view, x, y, true);
            int i = td9Var.N1;
            if (td9Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                hd9 hd9Var = td9Var.U0;
                if (hd9Var != null) {
                    hd9Var.c(i, view);
                } else {
                    id9 id9Var = td9Var.V0;
                    if (id9Var != null) {
                        id9Var.f(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            ld9 ld9Var = new ld9(this, view, i, x, y);
            td9Var.R1 = ld9Var;
            pl.f3(ld9Var, ViewConfiguration.getPressedStateDuration());
            dw4 dw4Var = td9Var.d1;
            if (dw4Var != null) {
                pl.r(dw4Var);
                td9Var.d1 = null;
                td9Var.M1 = null;
                td9Var.O1 = false;
                td9Var.t1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        id9 id9Var;
        td9 td9Var = (td9) this.b.b;
        View view = this.a;
        if (view == null || (id9Var = td9Var.V0) == null || !id9Var.e0(view)) {
            return false;
        }
        td9Var.V0.H(this.a, motionEvent.getX(), motionEvent.getY());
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
        td9 td9Var = (td9) this.b.b;
        View view = td9Var.M1;
        if (view == null || (i = td9Var.N1) == -1) {
            return;
        }
        jd9 jd9Var = td9Var.W0;
        if (jd9Var != null) {
            if (jd9Var.c(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        kd9 kd9Var = td9Var.X0;
        if (kd9Var == null || !kd9Var.f(motionEvent.getX() - td9Var.M1.getX(), motionEvent.getY() - td9Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        td9Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        id9 id9Var;
        View view = this.a;
        if (view == null || (id9Var = ((td9) this.b.b).V0) == null || !id9Var.e0(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        td9 td9Var = (td9) this.b.b;
        View view = td9Var.M1;
        if (view != null) {
            id9 id9Var = td9Var.V0;
            if (id9Var != null && id9Var.e0(view)) {
                this.a = td9Var.M1;
                return false;
            }
            b(td9Var.M1, motionEvent);
        }
        return false;
    }
}
