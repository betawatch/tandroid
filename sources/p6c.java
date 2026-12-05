// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f7c c;

    public /* synthetic */ p6c(f7c f7cVar, boolean z, byte b) {
        this.a = b;
        this.c = f7cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        f7c f7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                f7cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = f7cVar.getParentActivity();
                    i = ((e) f7cVar).classGuid;
                    pl.i3(parentActivity, i);
                    f7cVar.s0.setVisibility(8);
                    f7cVar.U0(true);
                    break;
                } else {
                    f7cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    f7cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
