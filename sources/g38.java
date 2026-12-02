// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h38 b;

    public /* synthetic */ g38(h38 h38Var, byte b) {
        this.a = b;
        this.b = h38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        h38 h38Var = this.b;
        switch (b) {
            case 0:
                o38 o38Var = h38Var.d;
                if (!o38Var.Q) {
                    o38Var.b0 = 1.0f;
                    o38Var.h(1.0f);
                    break;
                }
                break;
            default:
                o38 o38Var2 = h38Var.d;
                if (!o38Var2.Q) {
                    tj5 tj5Var = h38Var.c;
                    if (tj5Var != null) {
                        tj5Var.run();
                    }
                    if (wja.q == 1 && o38Var2.y.getVisibility() != 0 && (editTextBoldCursor = o38Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(o38Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
