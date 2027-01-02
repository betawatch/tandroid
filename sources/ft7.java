// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ft7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ gt7 c;

    public ft7(gt7 gt7Var) {
        this.c = gt7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        gt7 gt7Var = this.c;
        gt7Var.removeCallbacks(this);
        if (gt7Var.s0) {
            gt7Var.s0 = false;
            gt7Var.invalidate(0, gt7Var.r0, gt7Var.getRight(), gt7Var.getBottom());
        }
        gt7Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        gt7 gt7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                gt7Var.s0 = true;
                gt7Var.invalidate(0, gt7Var.r0, gt7Var.getRight(), gt7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                gt7Var.t0 = true;
                gt7Var.invalidate(0, 0, gt7Var.getRight(), gt7Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!gt7Var.s0) {
                    gt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                gt7Var.s0 = !gt7Var.s0;
                gt7Var.invalidate(0, gt7Var.r0, gt7Var.getRight(), gt7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!gt7Var.t0) {
                    gt7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                gt7Var.t0 = !gt7Var.t0;
                gt7Var.invalidate(0, 0, gt7Var.getRight(), gt7Var.q0);
            }
        }
    }
}
