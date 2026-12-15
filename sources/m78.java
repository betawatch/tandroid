// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n78 b;

    public /* synthetic */ m78(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                u78 u78Var = n78Var.d;
                if (!u78Var.Q) {
                    u78Var.b0 = 1.0f;
                    u78Var.h(1.0f);
                    break;
                }
                break;
            default:
                u78 u78Var2 = n78Var.d;
                if (!u78Var2.Q) {
                    sj5 sj5Var = n78Var.c;
                    if (sj5Var != null) {
                        sj5Var.run();
                    }
                    if (hoa.q == 1 && u78Var2.y.getVisibility() != 0 && (editTextBoldCursor = u78Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(u78Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
