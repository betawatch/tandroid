// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tuc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vuc b;

    public /* synthetic */ tuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.r = 0;
                vucVar.invalidate();
                break;
            default:
                vucVar.s = 0;
                vucVar.invalidate();
                break;
        }
    }
}
