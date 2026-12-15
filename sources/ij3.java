// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ij3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj3 b;

    public /* synthetic */ ij3(jj3 jj3Var, byte b) {
        this.a = b;
        this.b = jj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj3 jj3Var = this.b;
        switch (b) {
            case 0:
                cl3 cl3Var = jj3Var.c0;
                ValueAnimator valueAnimator = cl3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                cl3Var.l0 = null;
                break;
            default:
                jj3Var.x = false;
                jj3Var.invalidate();
                break;
        }
    }
}
