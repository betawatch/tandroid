// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uy1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uy1(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) frameLayout;
                if (b2 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                chatActivityEnterView.w2.setTranslationY(0.0f);
                chatActivityEnterView.w2.setVisibility(8);
                chatActivityEnterView.z4.e();
                az1 az1Var = chatActivityEnterView.O3;
                if (az1Var != null) {
                    az1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                p14 p14Var = (p14) frameLayout;
                p14Var.r.setVisibility(b2 == 1 ? 0 : 8);
                p14Var.h.setVisibility(b2 == 2 ? 0 : 8);
                p14Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                xc5 xc5Var = (xc5) frameLayout;
                if (!xc5Var.c()) {
                    xc5Var.b(b2);
                }
                xc5Var.e0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                p14 p14Var = (p14) this.c;
                p14Var.r.setVisibility(0);
                p14Var.h.setVisibility(0);
                p14Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
