// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b68 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ c68 c;

    public b68(c68 c68Var) {
        this.c = c68Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        c68 c68Var = this.c;
        c68Var.removeCallbacks(this);
        if (c68Var.s0) {
            c68Var.s0 = false;
            c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
        }
        c68Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        c68 c68Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                c68Var.s0 = true;
                c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                c68Var.t0 = true;
                c68Var.invalidate(0, 0, c68Var.getRight(), c68Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!c68Var.s0) {
                    c68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c68Var.s0 = !c68Var.s0;
                c68Var.invalidate(0, c68Var.r0, c68Var.getRight(), c68Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!c68Var.t0) {
                    c68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c68Var.t0 = !c68Var.t0;
                c68Var.invalidate(0, 0, c68Var.getRight(), c68Var.q0);
            }
        }
    }
}
