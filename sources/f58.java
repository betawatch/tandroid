// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g58 b;

    public /* synthetic */ f58(g58 g58Var, byte b) {
        this.a = b;
        this.b = g58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        g58 g58Var = this.b;
        switch (b) {
            case 0:
                n58 n58Var = g58Var.d;
                if (!n58Var.Q) {
                    n58Var.b0 = 1.0f;
                    n58Var.h(1.0f);
                    break;
                }
                break;
            default:
                n58 n58Var2 = g58Var.d;
                if (!n58Var2.Q) {
                    oh5 oh5Var = g58Var.c;
                    if (oh5Var != null) {
                        oh5Var.run();
                    }
                    if (tla.p == 1 && n58Var2.y.getVisibility() != 0 && (editTextBoldCursor = n58Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        pl.G3(n58Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
