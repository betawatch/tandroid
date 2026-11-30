// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lj2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public lj2(kj2 kj2Var) {
        this.d = kj2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        kj2 kj2Var = (kj2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (kj2Var.T0(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                kj2Var.p0();
                if (kj2Var.Y1() && view != null) {
                    if (((la2) this.e) != null) {
                        kr5.f();
                        return false;
                    }
                    this.a |= 2;
                    la2 la2Var = new la2(this, view, (byte) 19);
                    this.e = la2Var;
                    view.postDelayed(la2Var, kj2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    kj2Var.j(view, x, y);
                    this.a &= -5;
                } else {
                    kj2Var.I(x, y);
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
            kj2Var.n(x, y);
            if ((this.a & 4) != 0) {
                kj2Var.D1(view, x, y);
                return true;
            }
            if (kj2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        kj2 kj2Var = (kj2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            la2 la2Var = (la2) this.e;
            if (la2Var == null) {
                kr5.f();
                return;
            } else {
                view.removeCallbacks(la2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            kj2Var.s(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            kj2Var.j(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            kj2Var.x0();
            this.a &= -2;
        }
    }
}
