// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fsb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hsb c;

    public /* synthetic */ fsb(hsb hsbVar, int i, byte b) {
        this.a = b;
        this.c = hsbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        hsb hsbVar = this.c;
        switch (b) {
            case 0:
                hsbVar.r = 0;
                hsbVar.setBackgroundColor(i);
                hsbVar.invalidate();
                break;
            default:
                hsbVar.setBackgroundColor(i);
                hsbVar.r = 0;
                hsbVar.invalidate();
                break;
        }
    }
}
