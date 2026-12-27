// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ne8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe8 b;

    public /* synthetic */ ne8(oe8 oe8Var, byte b) {
        this.a = b;
        this.b = oe8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        oe8 oe8Var = this.b;
        switch (b) {
            case 0:
                ve8 ve8Var = oe8Var.d;
                if (!ve8Var.T) {
                    ve8Var.e0 = 1.0f;
                    ve8Var.h(1.0f);
                    break;
                }
                break;
            default:
                ve8 ve8Var2 = oe8Var.d;
                if (!ve8Var2.T) {
                    fc6 fc6Var = oe8Var.c;
                    if (fc6Var != null) {
                        fc6Var.run();
                    }
                    if (pwa.p == 1 && ve8Var2.y.getVisibility() != 0 && (editTextBoldCursor = ve8Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        an.J3(ve8Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
