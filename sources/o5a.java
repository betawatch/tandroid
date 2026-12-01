// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5a b;

    public /* synthetic */ o5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                q5aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                q5aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                q5aVar.O = 0.0f;
                q5aVar.J = null;
                q5aVar.N = false;
                q5aVar.d(true, false);
                break;
        }
    }
}
