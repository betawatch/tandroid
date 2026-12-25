// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class se8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te8 b;

    public /* synthetic */ se8(te8 te8Var, byte b) {
        this.a = b;
        this.b = te8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        te8 te8Var = this.b;
        switch (b) {
            case 0:
                af8 af8Var = te8Var.d;
                if (!af8Var.T) {
                    af8Var.e0 = 1.0f;
                    af8Var.h(1.0f);
                    break;
                }
                break;
            default:
                af8 af8Var2 = te8Var.d;
                if (!af8Var2.T) {
                    mc6 mc6Var = te8Var.c;
                    if (mc6Var != null) {
                        mc6Var.run();
                    }
                    if (xwa.p == 1 && af8Var2.y.getVisibility() != 0 && (editTextBoldCursor = af8Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(af8Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
