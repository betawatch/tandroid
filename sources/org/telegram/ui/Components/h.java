package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        if (animator.equals(chatActivityEnterView.l3)) {
            chatActivityEnterView.l3 = null;
        }
        chatActivityEnterView.d1();
        chatActivityEnterView.c2.setAlpha(1.0f);
        chatActivityEnterView.c2.setTranslationX(0.0f);
        l lVar = chatActivityEnterView.G2;
        if (lVar != null && xwa.M < 3) {
            ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
            chatActivityEnterView2.V4 = true;
            chatActivityEnterView2.W4 = System.currentTimeMillis();
        }
        u02 u02Var = chatActivityEnterView.I0;
        if (u02Var != null) {
            u02Var.setAlpha(chatActivityEnterView.l0() ? 1.0f : 0.0f);
        }
        if (this.a) {
            pm9 pm9Var = chatActivityEnterView.l1;
            if (pm9Var != null) {
                pm9Var.setVisibility(8);
            }
            rz1 rz1Var = chatActivityEnterView.i1;
            if (rz1Var != null) {
                rz1Var.setVisibility(8);
            }
            chatActivityEnterView.d1();
        }
    }
}
