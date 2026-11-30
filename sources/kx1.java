// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kx1 implements gj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ kx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        int i = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.C5 && (animatorSet = chatActivityEnterView.B5) != null) {
            chatActivityEnterView.C5 = true;
            chatActivityEnterView.B5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.F5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.H5 = 0.0f;
        chatActivityEnterView.G5 = 0.0f;
        m49 m49Var = chatActivityEnterView.h1;
        if (m49Var != null) {
            m49Var.setRotation(0.0f);
            chatActivityEnterView.h1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.h1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.h1.getAnimatedDrawable() == chatActivityEnterView.D5) {
                chatActivityEnterView.h1.setProgress(0.0f);
            }
        }
        gy1 gy1Var = chatActivityEnterView.A5;
        chatActivityEnterView.A5 = null;
        if (gy1Var != null) {
            gy1Var.run();
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        this.a.F1(z, i, i2, 0L, true);
    }
}
