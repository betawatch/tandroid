// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hkb b;

    public /* synthetic */ gkb(hkb hkbVar, byte b) {
        this.a = b;
        this.b = hkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                hkbVar.H = 1.0f;
                hkbVar.invalidate();
                hkbVar.K = null;
                break;
            case 1:
                hkbVar.m(((Float) hkbVar.w.getAnimatedValue()).floatValue());
                hkbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                hkbVar.J = null;
                break;
        }
    }
}
