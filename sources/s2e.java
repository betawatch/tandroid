// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s2e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3e b;

    public /* synthetic */ s2e(a3e a3eVar, byte b) {
        this.a = b;
        this.b = a3eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a3e a3eVar = this.b;
        switch (b) {
            case 0:
                if (a3eVar.e0 == animator) {
                    a3eVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (a3eVar.n0 == animator) {
                    a3eVar.n0 = null;
                }
                a3eVar.b(1.0f);
                break;
            default:
                if (a3eVar.N == animator) {
                    a3eVar.N = null;
                    break;
                }
                break;
        }
    }
}
