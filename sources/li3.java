// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class li3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi3 b;

    public /* synthetic */ li3(mi3 mi3Var, byte b) {
        this.a = b;
        this.b = mi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi3 mi3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = mi3Var.c0;
                ValueAnimator valueAnimator = gk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                gk3Var.l0 = null;
                break;
            default:
                mi3Var.x = false;
                mi3Var.invalidate();
                break;
        }
    }
}
