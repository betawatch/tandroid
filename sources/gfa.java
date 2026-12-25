// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gfa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js8 b;

    public /* synthetic */ gfa(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) js8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                gs8 gs8Var = secretMediaViewer.c0;
                gs8Var.o0 = false;
                if (gs8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) gs8Var.r0.getLayoutParams()).topMargin = gs8Var.p0;
                    gs8Var.p0 = -1;
                    gs8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) js8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                gs8 gs8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = gs8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(gs8Var, null);
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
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
