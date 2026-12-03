// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r5c c;

    public /* synthetic */ b5c(r5c r5cVar, boolean z, byte b) {
        this.a = b;
        this.c = r5cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        r5c r5cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r5cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = r5cVar.getParentActivity();
                    i = ((e) r5cVar).classGuid;
                    ol.h3(parentActivity, i);
                    r5cVar.s0.setVisibility(8);
                    r5cVar.U0(true);
                    break;
                } else {
                    r5cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    r5cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
