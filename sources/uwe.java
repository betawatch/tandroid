// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uwe extends AnimatorListenerAdapter {
    public final /* synthetic */ s42 a;
    public final /* synthetic */ gxe b;
    public final /* synthetic */ vwe c;

    public uwe(vwe vweVar, s42 s42Var, gxe gxeVar) {
        this.c = vweVar;
        this.a = s42Var;
        this.b = gxeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            an.x1(this.b);
        }
    }
}
