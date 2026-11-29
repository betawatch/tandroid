// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u0a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve8 b;

    public /* synthetic */ u0a(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ve8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                se8 se8Var = secretMediaViewer.Z;
                se8Var.l0 = false;
                if (se8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) se8Var.o0.getLayoutParams()).topMargin = se8Var.m0;
                    se8Var.m0 = -1;
                    se8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) ve8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                se8 se8Var = ((SecretMediaViewer) this.b.b).Z;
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
