// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class af5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;
    public final /* synthetic */ jg5 c;

    public /* synthetic */ af5(jg5 jg5Var, jh5 jh5Var, byte b) {
        this.a = b;
        this.c = jg5Var;
        this.b = jh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg5 jg5Var = this.c;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                if (jh5Var.getParent() != null) {
                    jg5Var.b.removeView(jh5Var);
                    break;
                }
                break;
            default:
                if (jh5Var.getParent() != null) {
                    jg5Var.b.removeView(jh5Var);
                    break;
                }
                break;
        }
    }
}
