// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8b b;

    public /* synthetic */ h8b(i8b i8bVar, byte b) {
        this.a = b;
        this.b = i8bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i8b i8bVar = this.b;
        switch (b) {
            case 0:
                i8bVar.E = 1.0f;
                i8bVar.invalidate();
                i8bVar.H = null;
                break;
            case 1:
                i8bVar.m(((Float) i8bVar.w.getAnimatedValue()).floatValue());
                i8bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                i8bVar.G = null;
                break;
        }
    }
}
