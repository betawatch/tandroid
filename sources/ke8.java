// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ke8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le8 b;

    public /* synthetic */ ke8(le8 le8Var, byte b) {
        this.a = b;
        this.b = le8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) le8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                ie8 ie8Var = photoViewer.U1;
                ie8Var.l0 = false;
                if (ie8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ie8Var.o0.getLayoutParams()).topMargin = ie8Var.m0;
                    ie8Var.m0 = -1;
                    ie8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) le8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ie8 ie8Var = ((PhotoViewer) this.b.b).U1;
                Method method = ie8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(ie8Var, null);
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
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
