// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class it8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt8 b;

    public /* synthetic */ it8(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
                jt8Var.a.n.setVisibility(8);
                break;
            default:
                jt8Var.a.h.setVisibility(8);
                break;
        }
    }
}
