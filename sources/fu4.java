// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu4 b;

    public /* synthetic */ fu4(lu4 lu4Var, byte b) {
        this.a = b;
        this.b = lu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lu4 lu4Var = this.b;
        switch (b) {
            case 0:
                lu4Var.a.c(false, true);
                break;
            default:
                lu4Var.z = null;
                break;
        }
    }
}
