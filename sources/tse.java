// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tse extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ use b;

    public /* synthetic */ tse(use useVar, byte b) {
        this.a = b;
        this.b = useVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        use useVar = this.b;
        switch (b) {
            case 0:
                useVar.b.setVisibility(8);
                break;
            default:
                useVar.c.setVisibility(8);
                break;
        }
    }
}
