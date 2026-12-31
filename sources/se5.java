// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class se5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we5 b;

    public /* synthetic */ se5(we5 we5Var, byte b) {
        this.a = b;
        this.b = we5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        we5 we5Var = this.b;
        switch (b) {
            case 0:
                we5Var.b.setVisibility(8);
                we5Var.I = false;
                we5Var.J = 0.0f;
                break;
            default:
                we5Var.e.setVisibility(8);
                break;
        }
    }
}
