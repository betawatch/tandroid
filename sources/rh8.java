// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh8 b;

    public /* synthetic */ rh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) sh8Var.b;
                photoViewer.U1.getNextView().setText((CharSequence) null);
                ph8 ph8Var = photoViewer.X1;
                ph8Var.o0 = false;
                if (ph8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ph8Var.r0.getLayoutParams()).topMargin = ph8Var.p0;
                    ph8Var.p0 = -1;
                    ph8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) sh8Var.b).U1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ph8 ph8Var = ((PhotoViewer) this.b.b).X1;
                Method method = ph8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ph8Var, null);
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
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
