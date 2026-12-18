// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pha extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rha b;

    public /* synthetic */ pha(rha rhaVar, byte b) {
        this.a = b;
        this.b = rhaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rha rhaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rhaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                rhaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                rhaVar.P = 0.0f;
                rhaVar.K = null;
                rhaVar.O = false;
                rhaVar.d(true, false);
                break;
        }
    }
}
