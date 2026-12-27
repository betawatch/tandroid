// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f3e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u3e c;

    public /* synthetic */ f3e(u3e u3eVar, boolean z, byte b) {
        this.a = b;
        this.c = u3eVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        u3e u3eVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u3eVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = u3eVar.getParentActivity();
                    i = ((e) u3eVar).classGuid;
                    an.l3(parentActivity, i);
                    u3eVar.v0.setVisibility(8);
                    u3eVar.c1(true);
                    break;
                } else {
                    u3eVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    u3eVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
