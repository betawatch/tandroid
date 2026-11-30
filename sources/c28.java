// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d28 b;

    public /* synthetic */ c28(d28 d28Var, byte b) {
        this.a = b;
        this.b = d28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        d28 d28Var = this.b;
        switch (b) {
            case 0:
                k28 k28Var = d28Var.d;
                if (!k28Var.Q) {
                    k28Var.b0 = 1.0f;
                    k28Var.h(1.0f);
                    break;
                }
                break;
            default:
                k28 k28Var2 = d28Var.d;
                if (!k28Var2.Q) {
                    qi5 qi5Var = d28Var.c;
                    if (qi5Var != null) {
                        qi5Var.run();
                    }
                    if (qia.q == 1 && k28Var2.y.getVisibility() != 0 && (editTextBoldCursor = k28Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        hl.F3(k28Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
