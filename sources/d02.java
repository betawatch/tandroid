// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d02 implements bl {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ d02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        this.a.L1(z, i, i2, 0L, true);
    }

    public final void a() {
        AnimatorSet animatorSet;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
            chatActivityEnterView.F5 = true;
            chatActivityEnterView.E5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.I5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.K5 = 0.0f;
        chatActivityEnterView.J5 = 0.0f;
        ti9 ti9Var = chatActivityEnterView.k1;
        if (ti9Var != null) {
            ti9Var.setRotation(0.0f);
            chatActivityEnterView.k1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.k1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        u02 u02Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (u02Var != null) {
            u02Var.run();
        }
    }
}
