// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of8 b;

    public /* synthetic */ nf8(of8 of8Var, byte b) {
        this.a = b;
        this.b = of8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        of8 of8Var = this.b;
        switch (b) {
            case 0:
                vf8 vf8Var = of8Var.d;
                if (!vf8Var.T) {
                    vf8Var.e0 = 1.0f;
                    vf8Var.h(1.0f);
                    break;
                }
                break;
            default:
                vf8 vf8Var2 = of8Var.d;
                if (!vf8Var2.T) {
                    hc6 hc6Var = of8Var.c;
                    if (hc6Var != null) {
                        hc6Var.run();
                    }
                    if (pxa.p == 1 && vf8Var2.y.getVisibility() != 0 && (editTextBoldCursor = vf8Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        an.J3(vf8Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
