// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class uz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uz1(FrameLayout frameLayout, int i, byte b) {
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
                a02 a02Var = chatActivityEnterView.O3;
                if (a02Var != null) {
                    a02Var.n(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                k34 k34Var = (k34) frameLayout;
                k34Var.r.setVisibility(b2 == 1 ? 0 : 8);
                k34Var.h.setVisibility(b2 == 2 ? 0 : 8);
                k34Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                vf5 vf5Var = (vf5) frameLayout;
                if (!vf5Var.c()) {
                    vf5Var.b(b2);
                }
                vf5Var.e0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                k34 k34Var = (k34) this.c;
                k34Var.r.setVisibility(0);
                k34Var.h.setVisibility(0);
                k34Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
