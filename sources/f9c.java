// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f9c extends AnimatorListenerAdapter {
    public final /* synthetic */ y9c a;

    public f9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y9c y9cVar = this.a;
        if (y9cVar.b1 == null) {
            y9cVar.O0[0].setVisibility(4);
        }
    }
}
