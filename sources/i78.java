// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j78 b;

    public /* synthetic */ i78(j78 j78Var, byte b) {
        this.a = b;
        this.b = j78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j78 j78Var = this.b;
        switch (b) {
            case 0:
                q78 q78Var = j78Var.d;
                if (!q78Var.Q) {
                    q78Var.b0 = 1.0f;
                    q78Var.h(1.0f);
                    break;
                }
                break;
            default:
                q78 q78Var2 = j78Var.d;
                if (!q78Var2.Q) {
                    pj5 pj5Var = j78Var.c;
                    if (pj5Var != null) {
                        pj5Var.run();
                    }
                    if (doa.q == 1 && q78Var2.y.getVisibility() != 0 && (editTextBoldCursor = q78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(q78Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
