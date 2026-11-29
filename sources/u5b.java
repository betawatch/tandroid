// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v5b b;

    public /* synthetic */ u5b(v5b v5bVar, byte b) {
        this.a = b;
        this.b = v5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v5b v5bVar = this.b;
        switch (b) {
            case 0:
                v5bVar.s.setVisibility(8);
                break;
            case 1:
                v5bVar.s.setVisibility(8);
                break;
            default:
                v5bVar.s.setVisibility(8);
                break;
        }
    }
}
