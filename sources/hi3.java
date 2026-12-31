// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii3 b;

    public /* synthetic */ hi3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                bk3 bk3Var = ii3Var.f0;
                ValueAnimator valueAnimator = bk3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                bk3Var.o0 = null;
                break;
            default:
                ii3Var.x = false;
                ii3Var.invalidate();
                break;
        }
    }
}
