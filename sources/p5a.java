// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class p5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;

    public /* synthetic */ p5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                r5aVar.O = 0.0f;
                r5aVar.J = null;
                r5aVar.N = false;
                r5aVar.d(true, false);
                break;
        }
    }
}
