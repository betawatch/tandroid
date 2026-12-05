// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4c b;

    public /* synthetic */ i4c(j4c j4cVar, byte b) {
        this.a = b;
        this.b = j4cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j4c j4cVar = this.b;
        switch (b) {
            case 0:
                j4cVar.b.s.setVisibility(8);
                break;
            default:
                j4cVar.b.a.setVisibility(8);
                break;
        }
    }
}
