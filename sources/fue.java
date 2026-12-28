// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fue extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ uue c;

    public /* synthetic */ fue(uue uueVar, boolean z, byte b) {
        this.a = b;
        this.c = uueVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        uue uueVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                uueVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = uueVar.getParentActivity();
                    i = ((e) uueVar).classGuid;
                    nm.l3(parentActivity, i);
                    uueVar.v0.setVisibility(8);
                    uueVar.c1(true);
                    break;
                } else {
                    uueVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    uueVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
