// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        zga zgaVar;
        az1 az1Var = this.a;
        az1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        by1 by1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == az1Var && (zgaVar = chatActivityEnterView.q0) != null && zgaVar.getVisibility() != 0) {
            float left = (this.b - az1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - by1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(f73.f);
            duration.addUpdateListener(new nz1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 12));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.z2();
            by1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
