// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk8 b;

    public /* synthetic */ u6a(zk8 zk8Var, byte b) {
        this.a = b;
        this.b = zk8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zk8 zk8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) zk8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                wk8 wk8Var = secretMediaViewer.Z;
                wk8Var.l0 = false;
                if (wk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) wk8Var.o0.getLayoutParams()).topMargin = wk8Var.m0;
                    wk8Var.m0 = -1;
                    wk8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) zk8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wk8 wk8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = wk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(wk8Var, null);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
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
