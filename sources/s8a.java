// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8a b;

    public /* synthetic */ s8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.b0 = null;
                break;
            case 1:
                y8aVar.Y = null;
                break;
            default:
                y8aVar.s0 = null;
                break;
        }
    }
}
