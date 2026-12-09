// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e46 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o46 b;

    public /* synthetic */ e46(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                o46Var.J1.setTranslationY(0.0f);
                break;
            default:
                o46Var.M1 = false;
                o46Var.J1.setTranslationY(0.0f);
                o46Var.d0();
                break;
        }
    }
}
