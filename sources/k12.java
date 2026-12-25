// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k12 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ChatActivityEnterView f;

    public k12(ChatActivityEnterView chatActivityEnterView, boolean z, float f, float f2, float f3, float f4) {
        this.f = chatActivityEnterView;
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.f;
        boolean z = this.a;
        if (z) {
            float f2 = ChatActivityEnterView.s9;
            chatActivityEnterView.j0();
        }
        qpa qpaVar = chatActivityEnterView.t0;
        if (qpaVar != null) {
            qpaVar.setVisibility(z ? 0 : 8);
            chatActivityEnterView.t0.setAlpha(this.d);
            chatActivityEnterView.t0.setTranslationX(this.e);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.I2();
        chatActivityEnterView.requestLayout();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            return;
        }
        ChatActivityEnterView chatActivityEnterView = this.f;
        qpa qpaVar = chatActivityEnterView.t0;
        if (qpaVar != null) {
            qpaVar.setVisibility(8);
        }
        chatActivityEnterView.U0.setTranslationX(0.0f);
        chatActivityEnterView.K = 0.0f;
        chatActivityEnterView.I2();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        float f;
        boolean z = this.a;
        ChatActivityEnterView chatActivityEnterView = this.f;
        if (z) {
            float f2 = ChatActivityEnterView.s9;
            chatActivityEnterView.j0();
            chatActivityEnterView.t0.setVisibility(0);
        }
        qpa qpaVar = chatActivityEnterView.t0;
        if (qpaVar != null) {
            qpaVar.setAlpha(this.b);
            chatActivityEnterView.t0.setTranslationX(this.c);
            f = chatActivityEnterView.t0.getTranslationX();
        } else {
            f = 0.0f;
        }
        chatActivityEnterView.U0.setTranslationX(f);
        chatActivityEnterView.K = f;
        chatActivityEnterView.I2();
        cs0 cs0Var = chatActivityEnterView.p0;
        if (cs0Var == null || cs0Var.getTag() != null) {
            return;
        }
        chatActivityEnterView.F0.clear();
    }
}
