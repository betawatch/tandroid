// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hz1(FrameLayout frameLayout, int i, byte b) {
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
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.z2.setTranslationY(0.0f);
                chatActivityEnterView.z2.setVisibility(8);
                chatActivityEnterView.C4.e();
                s12 s12Var = chatActivityEnterView.R3;
                if (s12Var != null) {
                    s12Var.h(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                a84 a84Var = (a84) frameLayout;
                a84Var.r.setVisibility(b2 == 1 ? 0 : 8);
                a84Var.h.setVisibility(b2 == 2 ? 0 : 8);
                a84Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                bo5 bo5Var = (bo5) frameLayout;
                if (!bo5Var.c()) {
                    bo5Var.b(b2);
                }
                bo5Var.h0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                a84 a84Var = (a84) this.c;
                a84Var.r.setVisibility(0);
                a84Var.h.setVisibility(0);
                a84Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
