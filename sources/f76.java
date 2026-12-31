// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f76 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;
    public final /* synthetic */ h76 c;

    public /* synthetic */ f76(h76 h76Var, g76 g76Var, byte b) {
        this.a = b;
        this.c = h76Var;
        this.b = g76Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h76 h76Var = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.f = null;
                h76Var.a();
                break;
            default:
                g76Var.f = null;
                h76Var.a();
                break;
        }
    }
}
