// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ wy1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public kz1(ChatActivityEnterView chatActivityEnterView, wy1 wy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = wy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        pda pdaVar;
        wy1 wy1Var = this.a;
        wy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        wx1 wx1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == wy1Var && (pdaVar = chatActivityEnterView.q0) != null && pdaVar.getVisibility() != 0) {
            float left = (this.b - wy1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - wx1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(k63.f);
            duration.addUpdateListener(new jz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.A2();
            wx1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
