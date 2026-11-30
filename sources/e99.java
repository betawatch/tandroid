// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e99 extends qv4 {
    public View a;
    public final /* synthetic */ hv5 b;

    public e99(hv5 hv5Var) {
        this.b = hv5Var;
    }

    @Override // qv4
    public final boolean a() {
        return ((l99) this.b.b).X0 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        l99 l99Var = (l99) this.b.b;
        if (view != null) {
            if (l99Var.U0 == null && l99Var.V0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            l99Var.n1(view, x, y, true);
            int i = l99Var.N1;
            if (l99Var.Q1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                z89 z89Var = l99Var.U0;
                if (z89Var != null) {
                    z89Var.e(i, view);
                } else {
                    a99 a99Var = l99Var.V0;
                    if (a99Var != null) {
                        a99Var.d(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            d99 d99Var = new d99(this, view, i, x, y);
            l99Var.R1 = d99Var;
            gl.e3(d99Var, ViewConfiguration.getPressedStateDuration());
            zt4 zt4Var = l99Var.d1;
            if (zt4Var != null) {
                gl.r(zt4Var);
                l99Var.d1 = null;
                l99Var.M1 = null;
                l99Var.O1 = false;
                l99Var.q1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        a99 a99Var;
        l99 l99Var = (l99) this.b.b;
        View view = this.a;
        if (view == null || (a99Var = l99Var.V0) == null || !a99Var.C(view)) {
            return false;
        }
        l99Var.V0.u(this.a, motionEvent.getX(), motionEvent.getY());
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
        l99 l99Var = (l99) this.b.b;
        View view = l99Var.M1;
        if (view == null || (i = l99Var.N1) == -1) {
            return;
        }
        b99 b99Var = l99Var.W0;
        if (b99Var != null) {
            if (b99Var.e(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        c99 c99Var = l99Var.X0;
        if (c99Var == null || !c99Var.d(motionEvent.getX() - l99Var.M1.getX(), motionEvent.getY() - l99Var.M1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        l99Var.Y0 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        a99 a99Var;
        View view = this.a;
        if (view == null || (a99Var = ((l99) this.b.b).V0) == null || !a99Var.C(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        l99 l99Var = (l99) this.b.b;
        View view = l99Var.M1;
        if (view != null) {
            a99 a99Var = l99Var.V0;
            if (a99Var != null && a99Var.C(view)) {
                this.a = l99Var.M1;
                return false;
            }
            b(l99Var.M1, motionEvent);
        }
        return false;
    }
}
