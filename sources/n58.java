// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;

    public /* synthetic */ n58(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                v58 v58Var = o58Var.d;
                if (!v58Var.Q) {
                    v58Var.b0 = 1.0f;
                    v58Var.h(1.0f);
                    break;
                }
                break;
            default:
                v58 v58Var2 = o58Var.d;
                if (!v58Var2.Q) {
                    uh5 uh5Var = o58Var.c;
                    if (uh5Var != null) {
                        uh5Var.run();
                    }
                    if (fma.q == 1 && v58Var2.y.getVisibility() != 0 && (editTextBoldCursor = v58Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        ul.G3(v58Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
