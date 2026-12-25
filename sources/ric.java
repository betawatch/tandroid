// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ric extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gjc c;

    public /* synthetic */ ric(gjc gjcVar, boolean z, byte b) {
        this.a = b;
        this.c = gjcVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        gjc gjcVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gjcVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = gjcVar.getParentActivity();
                    i = ((e) gjcVar).classGuid;
                    cn.k3(parentActivity, i);
                    gjcVar.v0.setVisibility(8);
                    gjcVar.c1(true);
                    break;
                } else {
                    gjcVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    gjcVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
