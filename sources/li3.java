// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
