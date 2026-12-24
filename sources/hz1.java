// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ty1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public hz1(ChatActivityEnterView chatActivityEnterView, ty1 ty1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = ty1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        bja bjaVar;
        ty1 ty1Var = this.a;
        ty1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ux1 ux1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == ty1Var && (bjaVar = chatActivityEnterView.q0) != null && bjaVar.getVisibility() != 0) {
            float left = (this.b - ty1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - ux1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(a73.f);
            duration.addUpdateListener(new gz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 12));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.A2();
            ux1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
