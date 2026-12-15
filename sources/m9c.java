// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ bac c;

    public /* synthetic */ m9c(bac bacVar, boolean z, byte b) {
        this.a = b;
        this.c = bacVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        bac bacVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bacVar.X0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = bacVar.getParentActivity();
                    i = ((e) bacVar).classGuid;
                    bm.j3(parentActivity, i);
                    bacVar.s0.setVisibility(8);
                    bacVar.V0(true);
                    break;
                } else {
                    bacVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    bacVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
