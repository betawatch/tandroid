// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a3c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r3c c;

    public /* synthetic */ a3c(r3c r3cVar, boolean z, byte b) {
        this.a = b;
        this.c = r3cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        r3c r3cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r3cVar.V0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = r3cVar.getParentActivity();
                    i = ((e) r3cVar).classGuid;
                    hl.h3(parentActivity, i);
                    r3cVar.s0.setVisibility(8);
                    r3cVar.T0(true);
                    break;
                } else {
                    r3cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    r3cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
