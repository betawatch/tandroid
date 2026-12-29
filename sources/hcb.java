// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;

    public /* synthetic */ hcb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.H = 1.0f;
                icbVar.invalidate();
                icbVar.K = null;
                break;
            case 1:
                icbVar.m(((Float) icbVar.w.getAnimatedValue()).floatValue());
                icbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                icbVar.J = null;
                break;
        }
    }
}
