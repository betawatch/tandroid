// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z7c c;

    public /* synthetic */ k7c(z7c z7cVar, boolean z, byte b) {
        this.a = b;
        this.c = z7cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        z7c z7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                z7cVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = z7cVar.getParentActivity();
                    i = ((e) z7cVar).classGuid;
                    am.j3(parentActivity, i);
                    z7cVar.s0.setVisibility(8);
                    z7cVar.V0(true);
                    break;
                } else {
                    z7cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    z7cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
