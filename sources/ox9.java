// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ox9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye8 b;

    public /* synthetic */ ox9(ye8 ye8Var, byte b) {
        this.a = b;
        this.b = ye8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ye8 ye8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ye8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                ve8 ve8Var = secretMediaViewer.c0;
                ve8Var.o0 = false;
                if (ve8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ve8Var.r0.getLayoutParams()).topMargin = ve8Var.p0;
                    ve8Var.p0 = -1;
                    ve8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) ye8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ve8 ve8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = ve8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ve8Var, null);
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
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
