// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tz7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ uz7 c;

    public tz7(uz7 uz7Var) {
        this.c = uz7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        uz7 uz7Var = this.c;
        uz7Var.removeCallbacks(this);
        if (uz7Var.p0) {
            uz7Var.p0 = false;
            uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
        }
        uz7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        uz7 uz7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                uz7Var.p0 = true;
                uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                uz7Var.q0 = true;
                uz7Var.invalidate(0, 0, uz7Var.getRight(), uz7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!uz7Var.p0) {
                    uz7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                uz7Var.p0 = !uz7Var.p0;
                uz7Var.invalidate(0, uz7Var.o0, uz7Var.getRight(), uz7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!uz7Var.q0) {
                    uz7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                uz7Var.q0 = !uz7Var.q0;
                uz7Var.invalidate(0, 0, uz7Var.getRight(), uz7Var.n0);
            }
        }
    }
}
