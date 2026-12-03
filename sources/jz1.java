// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ vy1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public jz1(ChatActivityEnterView chatActivityEnterView, vy1 vy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = vy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        oda odaVar;
        vy1 vy1Var = this.a;
        vy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        vx1 vx1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == vy1Var && (odaVar = chatActivityEnterView.q0) != null && odaVar.getVisibility() != 0) {
            float left = (this.b - vy1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - vx1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new iz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.B2();
            vx1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
