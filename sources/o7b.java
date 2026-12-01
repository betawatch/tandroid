// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o7b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7b b;

    public /* synthetic */ o7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.E = 1.0f;
                p7bVar.invalidate();
                p7bVar.H = null;
                break;
            case 1:
                p7bVar.m(((Float) p7bVar.w.getAnimatedValue()).floatValue());
                p7bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                p7bVar.G = null;
                break;
        }
    }
}
