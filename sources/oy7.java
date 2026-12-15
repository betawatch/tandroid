// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oy7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ py7 c;

    public oy7(py7 py7Var) {
        this.c = py7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        py7 py7Var = this.c;
        py7Var.removeCallbacks(this);
        if (py7Var.p0) {
            py7Var.p0 = false;
            py7Var.invalidate(0, py7Var.o0, py7Var.getRight(), py7Var.getBottom());
        }
        py7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        py7 py7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                py7Var.p0 = true;
                py7Var.invalidate(0, py7Var.o0, py7Var.getRight(), py7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                py7Var.q0 = true;
                py7Var.invalidate(0, 0, py7Var.getRight(), py7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!py7Var.p0) {
                    py7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                py7Var.p0 = !py7Var.p0;
                py7Var.invalidate(0, py7Var.o0, py7Var.getRight(), py7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!py7Var.q0) {
                    py7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                py7Var.q0 = !py7Var.q0;
                py7Var.invalidate(0, 0, py7Var.getRight(), py7Var.n0);
            }
        }
    }
}
