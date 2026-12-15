// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ky7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ly7 c;

    public ky7(ly7 ly7Var) {
        this.c = ly7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ly7 ly7Var = this.c;
        ly7Var.removeCallbacks(this);
        if (ly7Var.p0) {
            ly7Var.p0 = false;
            ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
        }
        ly7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ly7 ly7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ly7Var.p0 = true;
                ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ly7Var.q0 = true;
                ly7Var.invalidate(0, 0, ly7Var.getRight(), ly7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ly7Var.p0) {
                    ly7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ly7Var.p0 = !ly7Var.p0;
                ly7Var.invalidate(0, ly7Var.o0, ly7Var.getRight(), ly7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ly7Var.q0) {
                    ly7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ly7Var.q0 = !ly7Var.q0;
                ly7Var.invalidate(0, 0, ly7Var.getRight(), ly7Var.n0);
            }
        }
    }
}
