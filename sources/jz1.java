// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ jz1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                s12 s12Var = chatActivityEnterView.R3;
                if (s12Var != null) {
                    s12Var.h(0.0f);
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
                lz1 lz1Var = chatActivityEnterView.i1;
                if (lz1Var != null) {
                    lz1Var.setVisibility(8);
                }
                chatActivityEnterView.G1();
                o02 o02Var = chatActivityEnterView.I0;
                if (o02Var != null) {
                    o02Var.requestFocus();
                }
                chatActivityEnterView.d1();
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
                    pz1 pz1Var = chatActivityEnterView.W0;
                    if (pz1Var != null) {
                        pz1Var.setVisibility(8);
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
                uz1 uz1Var = chatActivityEnterView.f1;
                if (uz1Var != null) {
                    uz1Var.setScaleX(1.0f);
                    uz1Var.setScaleY(1.0f);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                uz1 uz1Var2 = chatActivityEnterView.f1;
                if (uz1Var2 != null) {
                    uz1Var2.setAlpha(1.0f);
                }
                a aVar2 = chatActivityEnterView.d1;
                if (aVar2 != null) {
                    aVar2.setAlpha(1.0f);
                    break;
                }
                break;
            case 13:
                if (!chatActivityEnterView.H7 && chatActivityEnterView.L7 <= 0.001f && chatActivityEnterView.I7 <= 0.001f) {
                    chatActivityEnterView.a3();
                    break;
                }
                break;
            default:
                if (chatActivityEnterView.M7 <= 0.001f) {
                    chatActivityEnterView.a3();
                    break;
                }
                break;
        }
    }
}
