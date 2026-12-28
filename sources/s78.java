// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t78 b;

    public /* synthetic */ s78(t78 t78Var, byte b) {
        this.a = b;
        this.b = t78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        t78 t78Var = this.b;
        switch (b) {
            case 0:
                a88 a88Var = t78Var.d;
                if (!a88Var.T) {
                    a88Var.e0 = 1.0f;
                    a88Var.h(1.0f);
                    break;
                }
                break;
            default:
                a88 a88Var2 = t78Var.d;
                if (!a88Var2.T) {
                    j66 j66Var = t78Var.c;
                    if (j66Var != null) {
                        j66Var.run();
                    }
                    if (fna.p == 1 && a88Var2.y.getVisibility() != 0 && (editTextBoldCursor = a88Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(a88Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
