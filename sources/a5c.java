// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q5c c;

    public /* synthetic */ a5c(q5c q5cVar, boolean z, byte b) {
        this.a = b;
        this.c = q5cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        q5c q5cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                q5cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = q5cVar.getParentActivity();
                    i = ((e) q5cVar).classGuid;
                    ol.h3(parentActivity, i);
                    q5cVar.s0.setVisibility(8);
                    q5cVar.U0(true);
                    break;
                } else {
                    q5cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    q5cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
