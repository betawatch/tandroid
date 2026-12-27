// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class is5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms5 b;

    public /* synthetic */ is5(ms5 ms5Var, byte b) {
        this.a = b;
        this.b = ms5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ms5 ms5Var = this.b;
        switch (b) {
            case 0:
                ms5Var.d = null;
                kb5 kb5Var = new kb5(this, (byte) 20);
                ms5Var.e = kb5Var;
                an.i3(kb5Var, ms5Var.w);
                break;
            default:
                ms5Var.setVisibility(4);
                ms5Var.c = null;
                ms5Var.d = null;
                break;
        }
    }
}
