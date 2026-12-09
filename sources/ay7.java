// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ay7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ by7 c;

    public ay7(by7 by7Var) {
        this.c = by7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        by7 by7Var = this.c;
        by7Var.removeCallbacks(this);
        if (by7Var.p0) {
            by7Var.p0 = false;
            by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
        }
        by7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        by7 by7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                by7Var.p0 = true;
                by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                by7Var.q0 = true;
                by7Var.invalidate(0, 0, by7Var.getRight(), by7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!by7Var.p0) {
                    by7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                by7Var.p0 = !by7Var.p0;
                by7Var.invalidate(0, by7Var.o0, by7Var.getRight(), by7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!by7Var.q0) {
                    by7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                by7Var.q0 = !by7Var.q0;
                by7Var.invalidate(0, 0, by7Var.getRight(), by7Var.n0);
            }
        }
    }
}
