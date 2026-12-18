// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qm2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public qm2(pm2 pm2Var) {
        this.d = pm2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        pm2 pm2Var = (pm2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (pm2Var.b0(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                pm2Var.N();
                if (pm2Var.r0() && view != null) {
                    if (((nd2) this.e) != null) {
                        wd5.i();
                        return false;
                    }
                    this.a |= 2;
                    nd2 nd2Var = new nd2(this, view, (byte) 18);
                    this.e = nd2Var;
                    view.postDelayed(nd2Var, pm2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    pm2Var.h(view, x, y);
                    this.a &= -5;
                } else {
                    pm2Var.v(x, y);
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
            pm2Var.m(x, y);
            if ((this.a & 4) != 0) {
                pm2Var.j0(view, x, y);
                return true;
            }
            if (pm2Var.D() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        pm2 pm2Var = (pm2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            nd2 nd2Var = (nd2) this.e;
            if (nd2Var == null) {
                wd5.i();
                return;
            } else {
                view.removeCallbacks(nd2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            pm2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            pm2Var.h(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            pm2Var.R();
            this.a &= -2;
        }
    }
}
