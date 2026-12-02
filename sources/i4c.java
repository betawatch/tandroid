// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ y4c c;

    public /* synthetic */ i4c(y4c y4cVar, boolean z, byte b) {
        this.a = b;
        this.c = y4cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        y4c y4cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                y4cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = y4cVar.getParentActivity();
                    i = ((e) y4cVar).classGuid;
                    gl.h3(parentActivity, i);
                    y4cVar.s0.setVisibility(8);
                    y4cVar.U0(true);
                    break;
                } else {
                    y4cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    y4cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
