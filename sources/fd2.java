// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fd2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md2 b;

    public /* synthetic */ fd2(md2 md2Var, byte b) {
        this.a = b;
        this.b = md2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        md2 md2Var = this.b;
        switch (b) {
            case 0:
                md2Var.T5.O0 = true;
                md2Var.invalidate();
                break;
            default:
                md2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
