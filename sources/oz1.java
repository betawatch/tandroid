// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ az1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public oz1(ChatActivityEnterView chatActivityEnterView, az1 az1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = az1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        hfa hfaVar;
        az1 az1Var = this.a;
        az1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ay1 ay1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == az1Var && (hfaVar = chatActivityEnterView.q0) != null && hfaVar.getVisibility() != 0) {
            float left = (this.b - az1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - ay1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(n63.f);
            duration.addUpdateListener(new nz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 12));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.z2();
            ay1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
