// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ieb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ ieb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.E = 1.0f;
                jebVar.invalidate();
                jebVar.H = null;
                break;
            case 1:
                jebVar.m(((Float) jebVar.w.getAnimatedValue()).floatValue());
                jebVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                jebVar.G = null;
                break;
        }
    }
}
