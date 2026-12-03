// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ f6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                h6aVar.O = 0.0f;
                h6aVar.J = null;
                h6aVar.N = false;
                h6aVar.d(true, false);
                break;
        }
    }
}
