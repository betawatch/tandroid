// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tm(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                an anVar = (an) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                anVar.lastDrawnCy = am.U1(f4, f3, floatValue);
                anVar.lastDrawnCx = am.U1(f2, f, floatValue);
                break;
            case 1:
                dm1 dm1Var = (dm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dm1Var.k = ah4.A(f3, f4, floatValue2, f4);
                dm1Var.l = ah4.A(f, f2, floatValue2, f2);
                dm1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = ah4.A(f3, f4, floatValue3, f4);
                ufa ufaVar = chatActivityEnterView.q0;
                if (ufaVar != null) {
                    ufaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.z2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw4 hw4Var = ((eo3) ((do3) obj).b).a;
                hw4Var.d = ah4.A(f3, f4, floatValue4, f4);
                hw4Var.i = ah4.A(f, f2, floatValue4, f2);
                break;
            default:
                hd1 hd1Var = (hd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw9 bw9Var = hd1Var.a;
                bw9Var.setScaleX(am.U1(f4, f3, floatValue5));
                bw9Var.setScaleY(am.U1(f4, f3, floatValue5));
                bw9Var.setTranslationX(f2 * floatValue5);
                bw9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                bw9Var.setAlpha(f5);
                hd1Var.s = f5;
                hd1Var.invalidate();
                break;
        }
    }
}
