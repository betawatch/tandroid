// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s1e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ h2e c;

    public /* synthetic */ s1e(h2e h2eVar, boolean z, byte b) {
        this.a = b;
        this.c = h2eVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        h2e h2eVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h2eVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = h2eVar.getParentActivity();
                    i = ((e) h2eVar).classGuid;
                    an.l3(parentActivity, i);
                    h2eVar.v0.setVisibility(8);
                    h2eVar.c1(true);
                    break;
                } else {
                    h2eVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    h2eVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
