// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f8c c;

    public /* synthetic */ q7c(f8c f8cVar, boolean z, byte b) {
        this.a = b;
        this.c = f8cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        f8c f8cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                f8cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = f8cVar.getParentActivity();
                    i = ((e) f8cVar).classGuid;
                    bm.j3(parentActivity, i);
                    f8cVar.s0.setVisibility(8);
                    f8cVar.U0(true);
                    break;
                } else {
                    f8cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    f8cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
