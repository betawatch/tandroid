// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ mk5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                nl5Var.N1.setVisibility(4);
                nl5Var.O1.setVisibility(4);
                nl5Var.M1.setVisibility(4);
                break;
            default:
                nl5Var.Z1 = null;
                break;
        }
    }
}
