// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5b b;

    public /* synthetic */ h5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i5b i5bVar = this.b;
        switch (b) {
            case 0:
                i5bVar.H = 1.0f;
                i5bVar.invalidate();
                i5bVar.K = null;
                break;
            case 1:
                i5bVar.m(((Float) i5bVar.w.getAnimatedValue()).floatValue());
                i5bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                i5bVar.J = null;
                break;
        }
    }
}
