// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik8 b;

    public /* synthetic */ hk8(ik8 ik8Var, byte b) {
        this.a = b;
        this.b = ik8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ik8 ik8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) ik8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                fk8 fk8Var = photoViewer.U1;
                fk8Var.l0 = false;
                if (fk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) fk8Var.o0.getLayoutParams()).topMargin = fk8Var.m0;
                    fk8Var.m0 = -1;
                    fk8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) ik8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                fk8 fk8Var = ((PhotoViewer) this.b.b).U1;
                Method method = fk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(fk8Var, null);
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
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
