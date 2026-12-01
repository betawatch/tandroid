// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public fk2(ek2 ek2Var) {
        this.d = ek2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        ek2 ek2Var = (ek2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (ek2Var.a1(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                ek2Var.q0();
                if (ek2Var.b2() && view != null) {
                    if (((kb2) this.e) != null) {
                        b95.g();
                        return false;
                    }
                    this.a |= 2;
                    kb2 kb2Var = new kb2(this, view, (byte) 18);
                    this.e = kb2Var;
                    view.postDelayed(kb2Var, ek2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    ek2Var.i(view, x, y);
                    this.a &= -5;
                } else {
                    ek2Var.I(x, y);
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
            ek2Var.j(x, y);
            if ((this.a & 4) != 0) {
                ek2Var.G1(view, x, y);
                return true;
            }
            if (ek2Var.f0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        ek2 ek2Var = (ek2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            kb2 kb2Var = (kb2) this.e;
            if (kb2Var == null) {
                b95.g();
                return;
            } else {
                view.removeCallbacks(kb2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            ek2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            ek2Var.i(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            ek2Var.y0();
            this.a &= -2;
        }
    }
}
