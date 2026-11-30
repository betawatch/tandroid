// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t1c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k2c c;

    public /* synthetic */ t1c(k2c k2cVar, boolean z, byte b) {
        this.a = b;
        this.c = k2cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        k2c k2cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                k2cVar.V0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = k2cVar.getParentActivity();
                    i = ((e) k2cVar).classGuid;
                    gl.h3(parentActivity, i);
                    k2cVar.s0.setVisibility(8);
                    k2cVar.T0(true);
                    break;
                } else {
                    k2cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    k2cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
