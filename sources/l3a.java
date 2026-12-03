// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh8 b;

    public /* synthetic */ l3a(nh8 nh8Var, byte b) {
        this.a = b;
        this.b = nh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nh8 nh8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) nh8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                kh8 kh8Var = secretMediaViewer.Z;
                kh8Var.l0 = false;
                if (kh8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) kh8Var.o0.getLayoutParams()).topMargin = kh8Var.m0;
                    kh8Var.m0 = -1;
                    kh8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) nh8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                kh8 kh8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = kh8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(kh8Var, null);
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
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
