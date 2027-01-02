// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d6f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ n6f c;

    public /* synthetic */ d6f(n6f n6fVar, boolean z, byte b) {
        this.a = b;
        this.c = n6fVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        n6f n6fVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                n6fVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = n6fVar.getParentActivity();
                    i = ((e) n6fVar).classGuid;
                    pm.l3(parentActivity, i);
                    n6fVar.v0.setVisibility(8);
                    n6fVar.c1(true);
                    break;
                } else {
                    n6fVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    n6fVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
