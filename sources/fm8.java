// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm8 b;

    public /* synthetic */ fm8(mm8 mm8Var, byte b) {
        this.a = b;
        this.b = mm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mm8 mm8Var = this.b;
        switch (b) {
            case 0:
                mm8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                mm8Var.S.setTranslationY(0.0f);
                break;
            default:
                mm8Var.S.setTranslationY(0.0f);
                mm8Var.n0();
                break;
        }
    }
}
