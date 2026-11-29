// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ms7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ns7 c;

    public ms7(ns7 ns7Var) {
        this.c = ns7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ns7 ns7Var = this.c;
        ns7Var.removeCallbacks(this);
        if (ns7Var.p0) {
            ns7Var.p0 = false;
            ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
        }
        ns7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ns7 ns7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ns7Var.p0 = true;
                ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ns7Var.q0 = true;
                ns7Var.invalidate(0, 0, ns7Var.getRight(), ns7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ns7Var.p0) {
                    ns7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ns7Var.p0 = !ns7Var.p0;
                ns7Var.invalidate(0, ns7Var.o0, ns7Var.getRight(), ns7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ns7Var.q0) {
                    ns7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ns7Var.q0 = !ns7Var.q0;
                ns7Var.invalidate(0, 0, ns7Var.getRight(), ns7Var.n0);
            }
        }
    }
}
