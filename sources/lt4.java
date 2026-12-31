// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt4 b;

    public /* synthetic */ lt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = mt4Var.Q;
                mt4Var.P = iArr;
                mt4Var.R = 0.0f;
                mt4Var.c(iArr, 0);
                if (mt4Var.isAttachedToWindow()) {
                    pm.i3(mt4Var.U, 2000L);
                    break;
                }
                break;
            default:
                mt4Var.c0 = 1.0f;
                mt4Var.invalidate();
                break;
        }
    }
}
