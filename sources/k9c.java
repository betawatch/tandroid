// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z9c c;

    public /* synthetic */ k9c(z9c z9cVar, boolean z, byte b) {
        this.a = b;
        this.c = z9cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        z9c z9cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                z9cVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = z9cVar.getParentActivity();
                    i = ((e) z9cVar).classGuid;
                    bm.j3(parentActivity, i);
                    z9cVar.s0.setVisibility(8);
                    z9cVar.V0(true);
                    break;
                } else {
                    z9cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    z9cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
