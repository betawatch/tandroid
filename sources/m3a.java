// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh8 b;

    public /* synthetic */ m3a(oh8 oh8Var, byte b) {
        this.a = b;
        this.b = oh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oh8 oh8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) oh8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                lh8 lh8Var = secretMediaViewer.Z;
                lh8Var.l0 = false;
                if (lh8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) lh8Var.o0.getLayoutParams()).topMargin = lh8Var.m0;
                    lh8Var.m0 = -1;
                    lh8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) oh8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                lh8 lh8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = lh8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(lh8Var, null);
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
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
