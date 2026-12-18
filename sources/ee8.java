// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ee8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe8 b;

    public /* synthetic */ ee8(fe8 fe8Var, byte b) {
        this.a = b;
        this.b = fe8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        fe8 fe8Var = this.b;
        switch (b) {
            case 0:
                me8 me8Var = fe8Var.d;
                if (!me8Var.T) {
                    me8Var.e0 = 1.0f;
                    me8Var.h(1.0f);
                    break;
                }
                break;
            default:
                me8 me8Var2 = fe8Var.d;
                if (!me8Var2.T) {
                    xb6 xb6Var = fe8Var.c;
                    if (xb6Var != null) {
                        xb6Var.run();
                    }
                    if (hwa.q == 1 && me8Var2.y.getVisibility() != 0 && (editTextBoldCursor = me8Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        cm.H3(me8Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
