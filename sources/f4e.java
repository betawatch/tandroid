// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f4e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4e b;

    public /* synthetic */ f4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                if (n4eVar.e0 == animator) {
                    n4eVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (n4eVar.n0 == animator) {
                    n4eVar.n0 = null;
                }
                n4eVar.b(1.0f);
                break;
            default:
                if (n4eVar.N == animator) {
                    n4eVar.N = null;
                    break;
                }
                break;
        }
    }
}
