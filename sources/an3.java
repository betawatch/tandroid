// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn3 b;

    public /* synthetic */ an3(bn3 bn3Var, byte b) {
        this.a = b;
        this.b = bn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn3 bn3Var = this.b;
        switch (b) {
            case 0:
                to3 to3Var = bn3Var.f0;
                ValueAnimator valueAnimator = to3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                to3Var.o0 = null;
                break;
            default:
                bn3Var.x = false;
                bn3Var.invalidate();
                break;
        }
    }
}
