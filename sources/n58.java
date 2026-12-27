// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n58 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ o58 c;

    public n58(o58 o58Var) {
        this.c = o58Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        o58 o58Var = this.c;
        o58Var.removeCallbacks(this);
        if (o58Var.s0) {
            o58Var.s0 = false;
            o58Var.invalidate(0, o58Var.r0, o58Var.getRight(), o58Var.getBottom());
        }
        o58Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        o58 o58Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                o58Var.s0 = true;
                o58Var.invalidate(0, o58Var.r0, o58Var.getRight(), o58Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                o58Var.t0 = true;
                o58Var.invalidate(0, 0, o58Var.getRight(), o58Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!o58Var.s0) {
                    o58Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                o58Var.s0 = !o58Var.s0;
                o58Var.invalidate(0, o58Var.r0, o58Var.getRight(), o58Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!o58Var.t0) {
                    o58Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                o58Var.t0 = !o58Var.t0;
                o58Var.invalidate(0, 0, o58Var.getRight(), o58Var.q0);
            }
        }
    }
}
