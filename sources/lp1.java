// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lp1(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.g9 = floatValue;
                rx1Var.k9 = floatValue / f;
                View view = rx1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p02 p02Var = chatActivityEnterView.I0;
                if (p02Var != null) {
                    p02Var.setAlpha(1.0f - floatValue2);
                }
                lz1 lz1Var = chatActivityEnterView.Q4;
                float V1 = an.V1(1.0f, 0.6f, floatValue2);
                lz1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = lz1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                lz1 lz1Var2 = chatActivityEnterView.S4;
                lz1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = lz1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                lz1 lz1Var3 = chatActivityEnterView4.Q4;
                float V12 = an.V1(0.6f, 1.0f, floatValue3);
                lz1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = lz1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                lz1 lz1Var4 = chatActivityEnterView4.S4;
                lz1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = lz1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                break;
            case 3:
                ((oa2) obj).T.setTranslationY(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    View view2 = (View) arrayList.get(i);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                break;
            case 5:
                mu4 mu4Var = (mu4) obj;
                WindowManager.LayoutParams layoutParams = mu4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mu4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                mu4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                mu4Var.v();
                break;
            case 6:
                s sVar = (s) obj;
                float exp = (float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sVar.d2 = exp;
                float f3 = (exp - 1.0f) / (f - 1.0f);
                sVar.D0 = f3;
                sVar.V.G(f3);
                break;
            case 7:
                ((sy8) obj).V.setTranslationY(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                we9 we9Var = (we9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = an.V1(0.0f, f, floatValue6);
                we9Var.a.setTranslationX(V13);
                we9Var.b.setTranslationX(V13);
                ImageView imageView = we9Var.c;
                imageView.setTranslationX(V13);
                wk2 wk2Var = we9Var.f;
                wk2Var.setTranslationX((qo6.a0 ? an.M(32.0f) : -an.M(32.0f)) + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                wk2Var.setScaleX(f4);
                wk2Var.setScaleY(f4);
                wk2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                break;
            case 9:
                tve tveVar = (tve) obj;
                tveVar.getClass();
                tveVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                tveVar.a.invalidate();
                break;
            default:
                h0f h0fVar = (h0f) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0fVar.c = h0fVar.c();
                h0fVar.d = f * floatValue7;
                h0fVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
