// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rdd extends AnimatorListenerAdapter {
    public final /* synthetic */ y42 a;
    public final /* synthetic */ ded b;
    public final /* synthetic */ sdd c;

    public rdd(sdd sddVar, y42 y42Var, ded dedVar) {
        this.c = sddVar;
        this.a = y42Var;
        this.b = dedVar;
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
            cn.x1(this.b);
        }
    }
}
