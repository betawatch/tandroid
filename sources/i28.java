// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j28 b;

    public /* synthetic */ i28(j28 j28Var, byte b) {
        this.a = b;
        this.b = j28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j28 j28Var = this.b;
        switch (b) {
            case 0:
                q28 q28Var = j28Var.d;
                if (!q28Var.T) {
                    q28Var.e0 = 1.0f;
                    q28Var.h(1.0f);
                    break;
                }
                break;
            default:
                q28 q28Var2 = j28Var.d;
                if (!q28Var2.T) {
                    y06 y06Var = j28Var.c;
                    if (y06Var != null) {
                        y06Var.run();
                    }
                    if (yda.p == 1 && q28Var2.y.getVisibility() != 0 && (editTextBoldCursor = q28Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(q28Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
