// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nx7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ox7 c;

    public nx7(ox7 ox7Var) {
        this.c = ox7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ox7 ox7Var = this.c;
        ox7Var.removeCallbacks(this);
        if (ox7Var.p0) {
            ox7Var.p0 = false;
            ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
        }
        ox7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ox7 ox7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ox7Var.p0 = true;
                ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ox7Var.q0 = true;
                ox7Var.invalidate(0, 0, ox7Var.getRight(), ox7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ox7Var.p0) {
                    ox7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ox7Var.p0 = !ox7Var.p0;
                ox7Var.invalidate(0, ox7Var.o0, ox7Var.getRight(), ox7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ox7Var.q0) {
                    ox7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ox7Var.q0 = !ox7Var.q0;
                ox7Var.invalidate(0, 0, ox7Var.getRight(), ox7Var.n0);
            }
        }
    }
}
