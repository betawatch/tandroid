// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class um9 extends n35 {
    public View a;
    public final /* synthetic */ z56 b;

    public um9(z56 z56Var) {
        this.b = z56Var;
    }

    @Override // n35
    public final boolean a() {
        return ((bn9) this.b.b).a1 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        bn9 bn9Var = (bn9) this.b.b;
        if (view != null) {
            if (bn9Var.X0 == null && bn9Var.Y0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            bn9Var.r1(view, x, y, true);
            int i = bn9Var.Q1;
            if (bn9Var.T1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                pm9 pm9Var = bn9Var.X0;
                if (pm9Var != null) {
                    pm9Var.d(i, view);
                } else {
                    qm9 qm9Var = bn9Var.Y0;
                    if (qm9Var != null) {
                        qm9Var.f(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            tm9 tm9Var = new tm9(this, view, i, x, y);
            bn9Var.U1 = tm9Var;
            cm.g3(tm9Var, ViewConfiguration.getPressedStateDuration());
            f15 f15Var = bn9Var.g1;
            if (f15Var != null) {
                cm.r(f15Var);
                bn9Var.g1 = null;
                bn9Var.P1 = null;
                bn9Var.R1 = false;
                bn9Var.u1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qm9 qm9Var;
        bn9 bn9Var = (bn9) this.b.b;
        View view = this.a;
        if (view == null || (qm9Var = bn9Var.Y0) == null || !qm9Var.J(view)) {
            return false;
        }
        bn9Var.Y0.y(this.a, motionEvent.getX(), motionEvent.getY());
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
        bn9 bn9Var = (bn9) this.b.b;
        View view = bn9Var.P1;
        if (view == null || (i = bn9Var.Q1) == -1) {
            return;
        }
        rm9 rm9Var = bn9Var.Z0;
        if (rm9Var != null) {
            if (rm9Var.d(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        sm9 sm9Var = bn9Var.a1;
        if (sm9Var == null || !sm9Var.f(motionEvent.getX() - bn9Var.P1.getX(), motionEvent.getY() - bn9Var.P1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        bn9Var.b1 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        qm9 qm9Var;
        View view = this.a;
        if (view == null || (qm9Var = ((bn9) this.b.b).Y0) == null || !qm9Var.J(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bn9 bn9Var = (bn9) this.b.b;
        View view = bn9Var.P1;
        if (view != null) {
            qm9 qm9Var = bn9Var.Y0;
            if (qm9Var != null && qm9Var.J(view)) {
                this.a = bn9Var.P1;
                return false;
            }
            b(bn9Var.P1, motionEvent);
        }
        return false;
    }
}
