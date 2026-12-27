// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm5 b;
    public final /* synthetic */ nl5 c;

    public /* synthetic */ fk5(nl5 nl5Var, nm5 nm5Var, byte b) {
        this.a = b;
        this.c = nl5Var;
        this.b = nm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nl5 nl5Var = this.c;
        nm5 nm5Var = this.b;
        switch (b) {
            case 0:
                if (nm5Var.getParent() != null) {
                    nl5Var.b.removeView(nm5Var);
                    break;
                }
                break;
            default:
                if (nm5Var.getParent() != null) {
                    nl5Var.b.removeView(nm5Var);
                    break;
                }
                break;
        }
    }
}
