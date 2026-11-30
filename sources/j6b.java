// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6b b;

    public /* synthetic */ j6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.E = 1.0f;
                k6bVar.invalidate();
                k6bVar.H = null;
                break;
            case 1:
                k6bVar.m(((Float) k6bVar.w.getAnimatedValue()).floatValue());
                k6bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                k6bVar.G = null;
                break;
        }
    }
}
