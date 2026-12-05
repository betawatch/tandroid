// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4c b;

    public /* synthetic */ k4c(o4c o4cVar, byte b) {
        this.a = b;
        this.b = o4cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4c o4cVar = this.b;
        switch (b) {
            case 0:
                o4cVar.w = 0;
                o4cVar.n.setVisibility(8);
                break;
            case 1:
                o4cVar.w = 0;
                break;
            default:
                o4cVar.G.setVisibility(8);
                break;
        }
    }
}
