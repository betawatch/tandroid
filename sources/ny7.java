// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ny7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ oy7 c;

    public ny7(oy7 oy7Var) {
        this.c = oy7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        oy7 oy7Var = this.c;
        oy7Var.removeCallbacks(this);
        if (oy7Var.p0) {
            oy7Var.p0 = false;
            oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
        }
        oy7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        oy7 oy7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                oy7Var.p0 = true;
                oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                oy7Var.q0 = true;
                oy7Var.invalidate(0, 0, oy7Var.getRight(), oy7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!oy7Var.p0) {
                    oy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                oy7Var.p0 = !oy7Var.p0;
                oy7Var.invalidate(0, oy7Var.o0, oy7Var.getRight(), oy7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!oy7Var.q0) {
                    oy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                oy7Var.q0 = !oy7Var.q0;
                oy7Var.invalidate(0, 0, oy7Var.getRight(), oy7Var.n0);
            }
        }
    }
}
