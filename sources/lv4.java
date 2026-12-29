// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv4 b;

    public /* synthetic */ lv4(mv4 mv4Var, byte b) {
        this.a = b;
        this.b = mv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mv4 mv4Var = this.b;
        switch (b) {
            case 0:
                ex7.f(mv4Var.r.a).j(mv4Var.f);
                mv4Var.requestLayout();
                break;
            default:
                mv4Var.d = null;
                mv4Var.a = null;
                mv4Var.b = false;
                break;
        }
    }
}
