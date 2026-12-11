// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n8a b;

    public /* synthetic */ l8a(n8a n8aVar, byte b) {
        this.a = b;
        this.b = n8aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                n8aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                n8aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                n8aVar.O = 0.0f;
                n8aVar.J = null;
                n8aVar.N = false;
                n8aVar.d(true, false);
                break;
        }
    }
}
