// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
