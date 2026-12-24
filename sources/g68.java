// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g68 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ h68 c;

    public g68(h68 h68Var) {
        this.c = h68Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        h68 h68Var = this.c;
        h68Var.removeCallbacks(this);
        if (h68Var.s0) {
            h68Var.s0 = false;
            h68Var.invalidate(0, h68Var.r0, h68Var.getRight(), h68Var.getBottom());
        }
        h68Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        h68 h68Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                h68Var.s0 = true;
                h68Var.invalidate(0, h68Var.r0, h68Var.getRight(), h68Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                h68Var.t0 = true;
                h68Var.invalidate(0, 0, h68Var.getRight(), h68Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!h68Var.s0) {
                    h68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                h68Var.s0 = !h68Var.s0;
                h68Var.invalidate(0, h68Var.r0, h68Var.getRight(), h68Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!h68Var.t0) {
                    h68Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                h68Var.t0 = !h68Var.t0;
                h68Var.invalidate(0, 0, h68Var.getRight(), h68Var.q0);
            }
        }
    }
}
