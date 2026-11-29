// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ue8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve8 b;

    public /* synthetic */ ue8(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) ve8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                se8 se8Var = photoViewer.U1;
                se8Var.l0 = false;
                if (se8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) se8Var.o0.getLayoutParams()).topMargin = se8Var.m0;
                    se8Var.m0 = -1;
                    se8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) ve8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                se8 se8Var = ((PhotoViewer) this.b.b).U1;
                Method method = se8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(se8Var, null);
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
