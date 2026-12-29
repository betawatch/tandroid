// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class px1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ px1(FrameLayout frameLayout, int i, byte b) {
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
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.i(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                n44 n44Var = (n44) frameLayout;
                n44Var.r.setVisibility(b2 == 1 ? 0 : 8);
                n44Var.h.setVisibility(b2 == 2 ? 0 : 8);
                n44Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                ui5 ui5Var = (ui5) frameLayout;
                if (!ui5Var.c()) {
                    ui5Var.b(b2);
                }
                ui5Var.h0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                n44 n44Var = (n44) this.c;
                n44Var.r.setVisibility(0);
                n44Var.h.setVisibility(0);
                n44Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
