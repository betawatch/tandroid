// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qy7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ry7 c;

    public qy7(ry7 ry7Var) {
        this.c = ry7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ry7 ry7Var = this.c;
        ry7Var.removeCallbacks(this);
        if (ry7Var.p0) {
            ry7Var.p0 = false;
            ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
        }
        ry7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ry7 ry7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ry7Var.p0 = true;
                ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ry7Var.q0 = true;
                ry7Var.invalidate(0, 0, ry7Var.getRight(), ry7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ry7Var.p0) {
                    ry7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ry7Var.p0 = !ry7Var.p0;
                ry7Var.invalidate(0, ry7Var.o0, ry7Var.getRight(), ry7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ry7Var.q0) {
                    ry7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ry7Var.q0 = !ry7Var.q0;
                ry7Var.invalidate(0, 0, ry7Var.getRight(), ry7Var.n0);
            }
        }
    }
}
