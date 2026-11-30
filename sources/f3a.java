// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;

    public /* synthetic */ f3a(h3a h3aVar, byte b) {
        this.a = b;
        this.b = h3aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h3aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                h3aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                h3aVar.O = 0.0f;
                h3aVar.J = null;
                h3aVar.N = false;
                h3aVar.d(true, false);
                break;
        }
    }
}
