// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kj2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public kj2(jj2 jj2Var) {
        this.d = jj2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        jj2 jj2Var = (jj2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (jj2Var.F0(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                jj2Var.c0();
                if (jj2Var.d1() && view != null) {
                    if (((sa2) this.e) != null) {
                        c85.i();
                        return false;
                    }
                    this.a |= 2;
                    sa2 sa2Var = new sa2(this, view, (byte) 19);
                    this.e = sa2Var;
                    view.postDelayed(sa2Var, jj2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    jj2Var.m(view, x, y);
                    this.a &= -5;
                } else {
                    jj2Var.J(x, y);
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
            jj2Var.p(x, y);
            if ((this.a & 4) != 0) {
                jj2Var.S0(view, x, y);
                return true;
            }
            if (jj2Var.U() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        jj2 jj2Var = (jj2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            sa2 sa2Var = (sa2) this.e;
            if (sa2Var == null) {
                c85.i();
                return;
            } else {
                view.removeCallbacks(sa2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            jj2Var.q(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            jj2Var.m(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            jj2Var.i0();
            this.a &= -2;
        }
    }
}
