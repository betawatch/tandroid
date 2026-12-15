package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ChatActivityEnterView b;

    public h(ChatActivityEnterView chatActivityEnterView, boolean z) {
        this.b = chatActivityEnterView;
        this.a = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (animator.equals(chatActivityEnterView.i3)) {
            chatActivityEnterView.i3 = null;
        }
        chatActivityEnterView.X0();
        chatActivityEnterView.Z1.setAlpha(1.0f);
        chatActivityEnterView.Z1.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.D2;
        if (lVar != null && joa.N < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
            chatActivityEnterView2.S4 = true;
            chatActivityEnterView2.T4 = System.currentTimeMillis();
        }
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var != null) {
            az1Var.setAlpha(chatActivityEnterView.k0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            af9 af9Var = chatActivityEnterView.i1;
            if (af9Var != null) {
                af9Var.setVisibility(8);
            }
            zx1 zx1Var = chatActivityEnterView.f1;
            if (zx1Var != null) {
                zx1Var.setVisibility(8);
            }
            chatActivityEnterView.X0();
        }
    }
}
