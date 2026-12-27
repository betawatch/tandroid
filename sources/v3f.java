// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v3f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3f b;

    public /* synthetic */ v3f(w3f w3fVar, byte b) {
        this.a = b;
        this.b = w3fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3f w3fVar = this.b;
        switch (b) {
            case 0:
                w3fVar.H = null;
                break;
            default:
                w3fVar.H = null;
                break;
        }
    }
}
