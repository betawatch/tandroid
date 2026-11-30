// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bs7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ cs7 c;

    public bs7(cs7 cs7Var) {
        this.c = cs7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        cs7 cs7Var = this.c;
        cs7Var.removeCallbacks(this);
        if (cs7Var.p0) {
            cs7Var.p0 = false;
            cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
        }
        cs7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        cs7 cs7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                cs7Var.p0 = true;
                cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                cs7Var.q0 = true;
                cs7Var.invalidate(0, 0, cs7Var.getRight(), cs7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!cs7Var.p0) {
                    cs7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                cs7Var.p0 = !cs7Var.p0;
                cs7Var.invalidate(0, cs7Var.o0, cs7Var.getRight(), cs7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!cs7Var.q0) {
                    cs7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                cs7Var.q0 = !cs7Var.q0;
                cs7Var.invalidate(0, 0, cs7Var.getRight(), cs7Var.n0);
            }
        }
    }
}
