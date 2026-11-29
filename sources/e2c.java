// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u2c c;

    public /* synthetic */ e2c(u2c u2cVar, boolean z, byte b) {
        this.a = b;
        this.c = u2cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        u2c u2cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u2cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = u2cVar.getParentActivity();
                    i = ((e) u2cVar).classGuid;
                    hm.g3(parentActivity, i);
                    u2cVar.s0.setVisibility(8);
                    u2cVar.U0(true);
                    break;
                } else {
                    u2cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    u2cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
