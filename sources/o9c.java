// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dac c;

    public /* synthetic */ o9c(dac dacVar, boolean z, byte b) {
        this.a = b;
        this.c = dacVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        dac dacVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dacVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = dacVar.getParentActivity();
                    i = ((e) dacVar).classGuid;
                    bm.j3(parentActivity, i);
                    dacVar.s0.setVisibility(8);
                    dacVar.V0(true);
                    break;
                } else {
                    dacVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    dacVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
