// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w4c c;

    public /* synthetic */ g4c(w4c w4cVar, boolean z, byte b) {
        this.a = b;
        this.c = w4cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        w4c w4cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                w4cVar.V0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = w4cVar.getParentActivity();
                    i = ((e) w4cVar).classGuid;
                    gl.h3(parentActivity, i);
                    w4cVar.s0.setVisibility(8);
                    w4cVar.T0(true);
                    break;
                } else {
                    w4cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    w4cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
