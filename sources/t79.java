// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t79 extends cw4 {
    public View a;
    public final /* synthetic */ vv5 b;

    public t79(vv5 vv5Var) {
        this.b = vv5Var;
    }

    @Override // cw4
    public final boolean a() {
        return ((a89) this.b.b).a1 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        a89 a89Var = (a89) this.b.b;
        if (view != null) {
            if (a89Var.X0 == null && a89Var.Y0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            a89Var.s1(view, x, y, true);
            int i = a89Var.Q1;
            if (a89Var.T1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                o79 o79Var = a89Var.X0;
                if (o79Var != null) {
                    o79Var.f(i, view);
                } else {
                    p79 p79Var = a89Var.Y0;
                    if (p79Var != null) {
                        p79Var.g(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            s79 s79Var = new s79(this, view, i, x, y);
            a89Var.U1 = s79Var;
            pm.i3(s79Var, ViewConfiguration.getPressedStateDuration());
            vt4 vt4Var = a89Var.g1;
            if (vt4Var != null) {
                pm.r(vt4Var);
                a89Var.g1 = null;
                a89Var.P1 = null;
                a89Var.R1 = false;
                a89Var.v1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        p79 p79Var;
        a89 a89Var = (a89) this.b.b;
        View view = this.a;
        if (view == null || (p79Var = a89Var.Y0) == null || !p79Var.H(view)) {
            return false;
        }
        a89Var.Y0.q(this.a, motionEvent.getX(), motionEvent.getY());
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
        a89 a89Var = (a89) this.b.b;
        View view = a89Var.P1;
        if (view == null || (i = a89Var.Q1) == -1) {
            return;
        }
        q79 q79Var = a89Var.Z0;
        if (q79Var != null) {
            if (q79Var.f(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        r79 r79Var = a89Var.a1;
        if (r79Var == null || !r79Var.g(motionEvent.getX() - a89Var.P1.getX(), motionEvent.getY() - a89Var.P1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        a89Var.b1 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        p79 p79Var;
        View view = this.a;
        if (view == null || (p79Var = ((a89) this.b.b).Y0) == null || !p79Var.H(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        a89 a89Var = (a89) this.b.b;
        View view = a89Var.P1;
        if (view != null) {
            p79 p79Var = a89Var.Y0;
            if (p79Var != null && p79Var.H(view)) {
                this.a = a89Var.P1;
                return false;
            }
            b(a89Var.P1, motionEvent);
        }
        return false;
    }
}
