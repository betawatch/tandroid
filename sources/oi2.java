// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oi2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public oi2(ni2 ni2Var) {
        this.d = ni2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        ni2 ni2Var = (ni2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (ni2Var.D1(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                ni2Var.P0();
                if (ni2Var.N2() && view != null) {
                    if (((x92) this.e) != null) {
                        g65.i();
                        return false;
                    }
                    this.a |= 2;
                    x92 x92Var = new x92(this, view, (byte) 19);
                    this.e = x92Var;
                    view.postDelayed(x92Var, ni2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    ni2Var.m(view, x, y);
                    this.a &= -5;
                } else {
                    ni2Var.b0(x, y);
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
            ni2Var.w(x, y);
            if ((this.a & 4) != 0) {
                ni2Var.u2(view, x, y);
                return true;
            }
            if (ni2Var.y0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        ni2 ni2Var = (ni2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            x92 x92Var = (x92) this.e;
            if (x92Var == null) {
                g65.i();
                return;
            } else {
                view.removeCallbacks(x92Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            ni2Var.B(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            ni2Var.m(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            ni2Var.a1();
            this.a &= -2;
        }
    }
}
