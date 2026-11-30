// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jt7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ kt7 c;

    public jt7(kt7 kt7Var) {
        this.c = kt7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        kt7 kt7Var = this.c;
        kt7Var.removeCallbacks(this);
        if (kt7Var.p0) {
            kt7Var.p0 = false;
            kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
        }
        kt7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        kt7 kt7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                kt7Var.p0 = true;
                kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                kt7Var.q0 = true;
                kt7Var.invalidate(0, 0, kt7Var.getRight(), kt7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!kt7Var.p0) {
                    kt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                kt7Var.p0 = !kt7Var.p0;
                kt7Var.invalidate(0, kt7Var.o0, kt7Var.getRight(), kt7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!kt7Var.q0) {
                    kt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                kt7Var.q0 = !kt7Var.q0;
                kt7Var.invalidate(0, 0, kt7Var.getRight(), kt7Var.n0);
            }
        }
    }
}
