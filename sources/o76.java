// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o76 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;
    public final /* synthetic */ q76 c;

    public /* synthetic */ o76(q76 q76Var, p76 p76Var, byte b) {
        this.a = b;
        this.c = q76Var;
        this.b = p76Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q76 q76Var = this.c;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.f = null;
                q76Var.a();
                break;
            default:
                p76Var.f = null;
                q76Var.a();
                break;
        }
    }
}
