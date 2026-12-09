// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jyb extends AnimatorListenerAdapter {
    public final /* synthetic */ dzb a;

    public jyb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dzb dzbVar = this.a;
        dzbVar.L0[dzbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
