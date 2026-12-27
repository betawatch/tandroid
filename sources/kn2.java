// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kn2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public kn2(jn2 jn2Var) {
        this.d = jn2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        jn2 jn2Var = (jn2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (jn2Var.G(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                jn2Var.u();
                if (jn2Var.Q() && view != null) {
                    if (((be2) this.e) != null) {
                        we5.i();
                        return false;
                    }
                    this.a |= 2;
                    be2 be2Var = new be2(this, view, (byte) 19);
                    this.e = be2Var;
                    view.postDelayed(be2Var, jn2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    jn2Var.c(view, x, y);
                    this.a &= -5;
                } else {
                    jn2Var.p(x, y);
                    if ((this.a & 256) == 0 && view != null) {
                        view.playSoundEffect(0);
                    }
                }
                b(view, x, y);
                return true;
            }
        } else if (action != 2) {
            if (action == 3 && (this.a & 1) != 0) {
                b(view, x, y);
                return true;
            }
        } else if ((this.a & 1) != 0) {
            jn2Var.g(x, y);
            if ((this.a & 4) != 0) {
                jn2Var.K(view, x, y);
                return true;
            }
            if (jn2Var.q() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        jn2 jn2Var = (jn2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            be2 be2Var = (be2) this.e;
            if (be2Var == null) {
                we5.i();
                return;
            } else {
                view.removeCallbacks(be2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            jn2Var.h(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            jn2Var.c(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            jn2Var.w();
            this.a &= -2;
        }
    }
}
