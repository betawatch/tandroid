// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj8 b;

    public /* synthetic */ q5a(zj8 zj8Var, byte b) {
        this.a = b;
        this.b = zj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zj8 zj8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) zj8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                wj8 wj8Var = secretMediaViewer.Z;
                wj8Var.l0 = false;
                if (wj8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) wj8Var.o0.getLayoutParams()).topMargin = wj8Var.m0;
                    wj8Var.m0 = -1;
                    wj8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) zj8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wj8 wj8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = wj8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(wj8Var, null);
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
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
