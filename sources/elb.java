// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class elb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ flb b;

    public /* synthetic */ elb(flb flbVar, byte b) {
        this.a = b;
        this.b = flbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        flb flbVar = this.b;
        switch (b) {
            case 0:
                flbVar.H = 1.0f;
                flbVar.invalidate();
                flbVar.K = null;
                break;
            case 1:
                flbVar.m(((Float) flbVar.w.getAnimatedValue()).floatValue());
                flbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                flbVar.J = null;
                break;
        }
    }
}
