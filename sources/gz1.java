// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gz1(FrameLayout frameLayout, int i, byte b) {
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
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    mz1Var.o(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                o24 o24Var = (o24) frameLayout;
                o24Var.r.setVisibility(b2 == 1 ? 0 : 8);
                o24Var.h.setVisibility(b2 == 2 ? 0 : 8);
                o24Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                ze5 ze5Var = (ze5) frameLayout;
                if (!ze5Var.c()) {
                    ze5Var.b(b2);
                }
                ze5Var.e0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                o24 o24Var = (o24) this.c;
                o24Var.r.setVisibility(0);
                o24Var.h.setVisibility(0);
                o24Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
