// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ijb b;

    public /* synthetic */ gjb(ijb ijbVar, byte b) {
        this.a = b;
        this.b = ijbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ijb ijbVar = this.b;
        switch (b) {
            case 0:
                ujb ujbVar = ijbVar.C0;
                ujbVar.Y = 0.0f;
                ujbVar.V();
                break;
            default:
                ujb ujbVar2 = ijbVar.C0;
                ujbVar2.X = 0.0f;
                ujbVar2.a0 = 0.0f;
                ujbVar2.V();
                break;
        }
    }
}
