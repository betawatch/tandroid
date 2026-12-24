// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g98 b;

    public /* synthetic */ f98(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                n98 n98Var = g98Var.d;
                if (!n98Var.Q) {
                    n98Var.b0 = 1.0f;
                    n98Var.h(1.0f);
                    break;
                }
                break;
            default:
                n98 n98Var2 = g98Var.d;
                if (!n98Var2.Q) {
                    ek5 ek5Var = g98Var.c;
                    if (ek5Var != null) {
                        ek5Var.run();
                    }
                    if (hqa.p == 1 && n98Var2.y.getVisibility() != 0 && (editTextBoldCursor = n98Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.I3(n98Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
