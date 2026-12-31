// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc2 b;

    public /* synthetic */ tb2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                hc2Var.W5.O0 = true;
                hc2Var.invalidate();
                break;
            default:
                hc2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
