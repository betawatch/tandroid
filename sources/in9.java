// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class in9 extends l45 {
    public View a;
    public final /* synthetic */ x66 b;

    public in9(x66 x66Var) {
        this.b = x66Var;
    }

    @Override // l45
    public final boolean a() {
        return ((pn9) this.b.b).a1 != null;
    }

    public final void b(View view, MotionEvent motionEvent) {
        pn9 pn9Var = (pn9) this.b.b;
        if (view != null) {
            if (pn9Var.X0 == null && pn9Var.Y0 == null) {
                return;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            pn9Var.s1(view, x, y, true);
            int i = pn9Var.Q1;
            if (pn9Var.T1 && i != -1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                dn9 dn9Var = pn9Var.X0;
                if (dn9Var != null) {
                    dn9Var.e(i, view);
                } else {
                    en9 en9Var = pn9Var.Y0;
                    if (en9Var != null) {
                        en9Var.d(x - view.getX(), y - view.getY(), i, view);
                    }
                }
            }
            hn9 hn9Var = new hn9(this, view, i, x, y);
            pn9Var.U1 = hn9Var;
            an.i3(hn9Var, ViewConfiguration.getPressedStateDuration());
            d25 d25Var = pn9Var.g1;
            if (d25Var != null) {
                an.r(d25Var);
                pn9Var.g1 = null;
                pn9Var.P1 = null;
                pn9Var.R1 = false;
                pn9Var.v1(view, motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        en9 en9Var;
        pn9 pn9Var = (pn9) this.b.b;
        View view = this.a;
        if (view == null || (en9Var = pn9Var.Y0) == null || !en9Var.u(view)) {
            return false;
        }
        pn9Var.Y0.q(this.a, motionEvent.getX(), motionEvent.getY());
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
        pn9 pn9Var = (pn9) this.b.b;
        View view = pn9Var.P1;
        if (view == null || (i = pn9Var.Q1) == -1) {
            return;
        }
        fn9 fn9Var = pn9Var.Z0;
        if (fn9Var != null) {
            if (fn9Var.e(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(2);
                return;
            }
            return;
        }
        gn9 gn9Var = pn9Var.a1;
        if (gn9Var == null || !gn9Var.d(motionEvent.getX() - pn9Var.P1.getX(), motionEvent.getY() - pn9Var.P1.getY(), i, view)) {
            return;
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused2) {
        }
        view.sendAccessibilityEvent(2);
        pn9Var.b1 = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        en9 en9Var;
        View view = this.a;
        if (view == null || (en9Var = ((pn9) this.b.b).Y0) == null || !en9Var.u(view)) {
            return false;
        }
        b(this.a, motionEvent);
        this.a = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        pn9 pn9Var = (pn9) this.b.b;
        View view = pn9Var.P1;
        if (view != null) {
            en9 en9Var = pn9Var.Y0;
            if (en9Var != null && en9Var.u(view)) {
                this.a = pn9Var.P1;
                return false;
            }
            b(pn9Var.P1, motionEvent);
        }
        return false;
    }
}
