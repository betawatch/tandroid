// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0b b;

    public /* synthetic */ h0b(i0b i0bVar, byte b) {
        this.a = b;
        this.b = i0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i0b i0bVar = this.b;
        switch (b) {
            case 0:
                i0bVar.H = 1.0f;
                i0bVar.invalidate();
                i0bVar.K = null;
                break;
            case 1:
                i0bVar.m(((Float) i0bVar.w.getAnimatedValue()).floatValue());
                i0bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                i0bVar.J = null;
                break;
        }
    }
}
