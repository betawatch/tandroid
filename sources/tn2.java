// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tn2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public tn2(sn2 sn2Var) {
        this.d = sn2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        sn2 sn2Var = (sn2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (sn2Var.e0(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                sn2Var.P();
                if (sn2Var.x0() && view != null) {
                    if (((ke2) this.e) != null) {
                        ff5.i();
                        return false;
                    }
                    this.a |= 2;
                    ke2 ke2Var = new ke2(this, view, (byte) 19);
                    this.e = ke2Var;
                    view.postDelayed(ke2Var, sn2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    sn2Var.h(view, x, y);
                    this.a &= -5;
                } else {
                    sn2Var.v(x, y);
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
            sn2Var.m(x, y);
            if ((this.a & 4) != 0) {
                sn2Var.r0(view, x, y);
                return true;
            }
            if (sn2Var.D() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        sn2 sn2Var = (sn2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            ke2 ke2Var = (ke2) this.e;
            if (ke2Var == null) {
                ff5.i();
                return;
            } else {
                view.removeCallbacks(ke2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            sn2Var.q(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            sn2Var.h(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            sn2Var.U();
            this.a &= -2;
        }
    }
}
