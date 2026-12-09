// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ um(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                bn bnVar = (bn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bnVar.lastDrawnCy = bm.U1(f4, f3, floatValue);
                bnVar.lastDrawnCx = bm.U1(f2, f, floatValue);
                break;
            case 1:
                gm1 gm1Var = (gm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm1Var.k = bh4.A(f3, f4, floatValue2, f4);
                gm1Var.l = bh4.A(f, f2, floatValue2, f2);
                gm1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = bh4.A(f3, f4, floatValue3, f4);
                cga cgaVar = chatActivityEnterView.q0;
                if (cgaVar != null) {
                    cgaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.z2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4 jw4Var = ((fo3) ((eo3) obj).b).a;
                jw4Var.d = bh4.A(f3, f4, floatValue4, f4);
                jw4Var.i = bh4.A(f, f2, floatValue4, f2);
                break;
            default:
                hd1 hd1Var = (hd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lw9 lw9Var = hd1Var.a;
                lw9Var.setScaleX(bm.U1(f4, f3, floatValue5));
                lw9Var.setScaleY(bm.U1(f4, f3, floatValue5));
                lw9Var.setTranslationX(f2 * floatValue5);
                lw9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                lw9Var.setAlpha(f5);
                hd1Var.s = f5;
                hd1Var.invalidate();
                break;
        }
    }
}
