// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncb b;

    public /* synthetic */ mcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.E = 1.0f;
                ncbVar.invalidate();
                ncbVar.H = null;
                break;
            case 1:
                ncbVar.m(((Float) ncbVar.w.getAnimatedValue()).floatValue());
                ncbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                ncbVar.G = null;
                break;
        }
    }
}
