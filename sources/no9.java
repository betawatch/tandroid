// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class no9 extends r45 {
    public View a;
    public final /* synthetic */ h76 b;

    public no9(h76 h76Var) {
        this.b = h76Var;
    }

    @Override // r45
    public final boolean a() {
        return ((uo9) this.b.b).a1 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        uo9 uo9Var = (uo9) this.b.b;
        if (view != null) {
            if (uo9Var.X0 == null && uo9Var.Y0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            uo9Var.s1(view, x, y, true);
            int i = uo9Var.Q1;
            if (uo9Var.T1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                io9 io9Var = uo9Var.X0;
                if (io9Var != null) {
                    io9Var.d(i, view);
                } else {
                    jo9 jo9Var = uo9Var.Y0;
                    if (jo9Var != null) {
                        jo9Var.f(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            mo9 mo9Var = new mo9(this, view, i, x, y);
            uo9Var.U1 = mo9Var;
            cn.h3(mo9Var, ViewConfiguration.getPressedStateDuration());
            k25 k25Var = uo9Var.g1;
            if (k25Var != null) {
                cn.r(k25Var);
                uo9Var.g1 = null;
                uo9Var.P1 = null;
                uo9Var.R1 = false;
                uo9Var.v1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jo9 jo9Var;
        uo9 uo9Var = (uo9) this.b.b;
        View view = this.a;
        if (view == null || (jo9Var = uo9Var.Y0) == null || !jo9Var.G(view)) {
            return false;
        }
        uo9Var.Y0.x(this.a, motionEvent.getX(), motionEvent.getY());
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
        uo9 uo9Var = (uo9) this.b.b;
        View view = uo9Var.P1;
        if (view == null || (i = uo9Var.Q1) == -1) {
            return;
        }
        ko9 ko9Var = uo9Var.Z0;
        if (ko9Var != null) {
            if (ko9Var.d(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        lo9 lo9Var = uo9Var.a1;
        if (lo9Var == null || !lo9Var.f(motionEvent.getX() - uo9Var.P1.getX(), motionEvent.getY() - uo9Var.P1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        uo9Var.b1 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        jo9 jo9Var;
        View view = this.a;
        if (view == null || (jo9Var = ((uo9) this.b.b).Y0) == null || !jo9Var.G(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        uo9 uo9Var = (uo9) this.b.b;
        View view = uo9Var.P1;
        if (view != null) {
            jo9 jo9Var = uo9Var.Y0;
            if (jo9Var != null && jo9Var.G(view)) {
                this.a = uo9Var.P1;
                return false;
            }
            b(uo9Var.P1, motionEvent);
        }
        return false;
    }
}
