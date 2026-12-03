// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dv7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ev7 c;

    public dv7(ev7 ev7Var) {
        this.c = ev7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ev7 ev7Var = this.c;
        ev7Var.removeCallbacks(this);
        if (ev7Var.p0) {
            ev7Var.p0 = false;
            ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
        }
        ev7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ev7 ev7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ev7Var.p0 = true;
                ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ev7Var.q0 = true;
                ev7Var.invalidate(0, 0, ev7Var.getRight(), ev7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ev7Var.p0) {
                    ev7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ev7Var.p0 = !ev7Var.p0;
                ev7Var.invalidate(0, ev7Var.o0, ev7Var.getRight(), ev7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ev7Var.q0) {
                    ev7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ev7Var.q0 = !ev7Var.q0;
                ev7Var.invalidate(0, 0, ev7Var.getRight(), ev7Var.n0);
            }
        }
    }
}
