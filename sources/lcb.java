// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcb b;

    public /* synthetic */ lcb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                mcbVar.E = 1.0f;
                mcbVar.invalidate();
                mcbVar.H = null;
                break;
            case 1:
                mcbVar.m(((Float) mcbVar.w.getAnimatedValue()).floatValue());
                mcbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                mcbVar.G = null;
                break;
        }
    }
}
