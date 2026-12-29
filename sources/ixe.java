// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ixe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xxe c;

    public /* synthetic */ ixe(xxe xxeVar, boolean z, byte b) {
        this.a = b;
        this.c = xxeVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        xxe xxeVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                xxeVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = xxeVar.getParentActivity();
                    i = ((e) xxeVar).classGuid;
                    nm.l3(parentActivity, i);
                    xxeVar.v0.setVisibility(8);
                    xxeVar.c1(true);
                    break;
                } else {
                    xxeVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    xxeVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
