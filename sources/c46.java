// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c46 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l46 b;

    public /* synthetic */ c46(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                l46Var.J1.setTranslationY(0.0f);
                break;
            default:
                l46Var.M1 = false;
                l46Var.J1.setTranslationY(0.0f);
                l46Var.d0();
                break;
        }
    }
}
