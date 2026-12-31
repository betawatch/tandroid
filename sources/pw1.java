// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pw1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ pw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 5:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    break;
                }
                break;
            case 9:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 10:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.Z0 = null;
                vy1 vy1Var = chatActivityEnterView.R3;
                if (vy1Var != null) {
                    vy1Var.v(0.0f);
                }
                chatActivityEnterView.requestLayout();
                chatActivityEnterView.C4.e();
                break;
            case 1:
                chatActivityEnterView.t4 = null;
                chatActivityEnterView.Y0.setLayerType(0, null);
                break;
            case 2:
                chatActivityEnterView.t4 = null;
                chatActivityEnterView.Y0.setLayerType(0, null);
                chatActivityEnterView.C4.e();
                break;
            case 3:
                chatActivityEnterView.f0.setVisibility(8);
                break;
            case 4:
                rw1 rw1Var = chatActivityEnterView.i1;
                if (rw1Var != null) {
                    rw1Var.setVisibility(8);
                }
                chatActivityEnterView.H1();
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                }
                chatActivityEnterView.e1();
                break;
            case 5:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.h2.setVisibility(8);
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.T0.setVisibility(8);
                    chatActivityEnterView.d1.setVisibility(8);
                    vw1 vw1Var = chatActivityEnterView.W0;
                    if (vw1Var != null) {
                        vw1Var.setVisibility(8);
                    }
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    break;
                }
                break;
            case 7:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    chatActivityEnterView.T0.setVisibility(8);
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.d1.setVisibility(8);
                    chatActivityEnterView.W0.setVisibility(0);
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    break;
                }
                break;
            case 9:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            case 10:
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.j3 = null;
                    chatActivityEnterView.n3 = (byte) 0;
                    a aVar = chatActivityEnterView.d1;
                    if (aVar != null) {
                        aVar.setVisibility(0);
                        break;
                    }
                }
                break;
            case 11:
                ax1 ax1Var = chatActivityEnterView.f1;
                if (ax1Var != null) {
                    ax1Var.setScaleX(1.0f);
                    ax1Var.setScaleY(1.0f);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                ax1 ax1Var2 = chatActivityEnterView.f1;
                if (ax1Var2 != null) {
                    ax1Var2.setAlpha(1.0f);
                }
                a aVar2 = chatActivityEnterView.d1;
                if (aVar2 != null) {
                    aVar2.setAlpha(1.0f);
                    break;
                }
                break;
            case 13:
                if (!chatActivityEnterView.H7 && chatActivityEnterView.L7 <= 0.001f && chatActivityEnterView.I7 <= 0.001f) {
                    chatActivityEnterView.c3();
                    break;
                }
                break;
            default:
                if (chatActivityEnterView.M7 <= 0.001f) {
                    chatActivityEnterView.c3();
                    break;
                }
                break;
        }
    }
}
