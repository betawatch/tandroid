// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nu7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ou7 c;

    public nu7(ou7 ou7Var) {
        this.c = ou7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ou7 ou7Var = this.c;
        ou7Var.removeCallbacks(this);
        if (ou7Var.p0) {
            ou7Var.p0 = false;
            ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
        }
        ou7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ou7 ou7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ou7Var.p0 = true;
                ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ou7Var.q0 = true;
                ou7Var.invalidate(0, 0, ou7Var.getRight(), ou7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ou7Var.p0) {
                    ou7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ou7Var.p0 = !ou7Var.p0;
                ou7Var.invalidate(0, ou7Var.o0, ou7Var.getRight(), ou7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ou7Var.q0) {
                    ou7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ou7Var.q0 = !ou7Var.q0;
                ou7Var.invalidate(0, 0, ou7Var.getRight(), ou7Var.n0);
            }
        }
    }
}
