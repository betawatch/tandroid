// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ev7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ fv7 c;

    public ev7(fv7 fv7Var) {
        this.c = fv7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        fv7 fv7Var = this.c;
        fv7Var.removeCallbacks(this);
        if (fv7Var.p0) {
            fv7Var.p0 = false;
            fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
        }
        fv7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        fv7 fv7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                fv7Var.p0 = true;
                fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                fv7Var.q0 = true;
                fv7Var.invalidate(0, 0, fv7Var.getRight(), fv7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!fv7Var.p0) {
                    fv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                fv7Var.p0 = !fv7Var.p0;
                fv7Var.invalidate(0, fv7Var.o0, fv7Var.getRight(), fv7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!fv7Var.q0) {
                    fv7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                fv7Var.q0 = !fv7Var.q0;
                fv7Var.invalidate(0, 0, fv7Var.getRight(), fv7Var.n0);
            }
        }
    }
}
