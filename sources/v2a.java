// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg8 b;

    public /* synthetic */ v2a(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) xg8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                ug8 ug8Var = secretMediaViewer.Z;
                ug8Var.l0 = false;
                if (ug8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ug8Var.o0.getLayoutParams()).topMargin = ug8Var.m0;
                    ug8Var.m0 = -1;
                    ug8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) xg8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ug8 ug8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = ug8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(ug8Var, null);
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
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
