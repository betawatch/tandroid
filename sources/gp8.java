// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gp8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np8 b;

    public /* synthetic */ gp8(np8 np8Var, byte b) {
        this.a = b;
        this.b = np8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        np8 np8Var = this.b;
        switch (b) {
            case 0:
                np8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                np8Var.S.setTranslationY(0.0f);
                break;
            default:
                np8Var.S.setTranslationY(0.0f);
                np8Var.o0();
                break;
        }
    }
}
