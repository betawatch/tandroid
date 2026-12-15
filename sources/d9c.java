// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s9c c;

    public /* synthetic */ d9c(s9c s9cVar, boolean z, byte b) {
        this.a = b;
        this.c = s9cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        s9c s9cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                s9cVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = s9cVar.getParentActivity();
                    i = ((e) s9cVar).classGuid;
                    bm.j3(parentActivity, i);
                    s9cVar.s0.setVisibility(8);
                    s9cVar.V0(true);
                    break;
                } else {
                    s9cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    s9cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
