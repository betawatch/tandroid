// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ou7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ pu7 c;

    public ou7(pu7 pu7Var) {
        this.c = pu7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        pu7 pu7Var = this.c;
        pu7Var.removeCallbacks(this);
        if (pu7Var.p0) {
            pu7Var.p0 = false;
            pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
        }
        pu7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        pu7 pu7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                pu7Var.p0 = true;
                pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                pu7Var.q0 = true;
                pu7Var.invalidate(0, 0, pu7Var.getRight(), pu7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!pu7Var.p0) {
                    pu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                pu7Var.p0 = !pu7Var.p0;
                pu7Var.invalidate(0, pu7Var.o0, pu7Var.getRight(), pu7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!pu7Var.q0) {
                    pu7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                pu7Var.q0 = !pu7Var.q0;
                pu7Var.invalidate(0, 0, pu7Var.getRight(), pu7Var.n0);
            }
        }
    }
}
