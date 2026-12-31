// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b6f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l6f c;

    public /* synthetic */ b6f(l6f l6fVar, boolean z, byte b) {
        this.a = b;
        this.c = l6fVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        l6f l6fVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                l6fVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = l6fVar.getParentActivity();
                    i = ((e) l6fVar).classGuid;
                    pm.l3(parentActivity, i);
                    l6fVar.v0.setVisibility(8);
                    l6fVar.c1(true);
                    break;
                } else {
                    l6fVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    l6fVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
