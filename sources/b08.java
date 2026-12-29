// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b08 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ c08 c;

    public b08(c08 c08Var) {
        this.c = c08Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        c08 c08Var = this.c;
        c08Var.removeCallbacks(this);
        if (c08Var.s0) {
            c08Var.s0 = false;
            c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
        }
        c08Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        c08 c08Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                c08Var.s0 = true;
                c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                c08Var.t0 = true;
                c08Var.invalidate(0, 0, c08Var.getRight(), c08Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!c08Var.s0) {
                    c08Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c08Var.s0 = !c08Var.s0;
                c08Var.invalidate(0, c08Var.r0, c08Var.getRight(), c08Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!c08Var.t0) {
                    c08Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                c08Var.t0 = !c08Var.t0;
                c08Var.invalidate(0, 0, c08Var.getRight(), c08Var.q0);
            }
        }
    }
}
