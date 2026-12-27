// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kp1(Object obj, float f, byte b) {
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
                qx1 qx1Var = (qx1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.g9 = floatValue;
                qx1Var.k9 = floatValue / f;
                View view = qx1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.s9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o02 o02Var = chatActivityEnterView.I0;
                if (o02Var != null) {
                    o02Var.setAlpha(1.0f - floatValue2);
                }
                kz1 kz1Var = chatActivityEnterView.Q4;
                float V1 = an.V1(1.0f, 0.6f, floatValue2);
                kz1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = kz1Var.b;
                chatActivityEnterView2.h = V1;
                chatActivityEnterView2.E2();
                kz1 kz1Var2 = chatActivityEnterView.S4;
                kz1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = kz1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.E2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                kz1 kz1Var3 = chatActivityEnterView4.Q4;
                float V12 = an.V1(0.6f, 1.0f, floatValue3);
                kz1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = kz1Var3.b;
                chatActivityEnterView5.h = V12;
                chatActivityEnterView5.E2();
                kz1 kz1Var4 = chatActivityEnterView4.S4;
                kz1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = kz1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.E2();
                break;
            case 3:
                ((na2) obj).T.setTranslationY(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                lu4 lu4Var = (lu4) obj;
                WindowManager.LayoutParams layoutParams = lu4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lu4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                lu4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                lu4Var.v();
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
                ((sx8) obj).V.setTranslationY(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                wd9 wd9Var = (wd9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float V13 = an.V1(0.0f, f, floatValue6);
                wd9Var.a.setTranslationX(V13);
                wd9Var.b.setTranslationX(V13);
                ImageView imageView = wd9Var.c;
                imageView.setTranslationX(V13);
                vk2 vk2Var = wd9Var.f;
                vk2Var.setTranslationX((oo6.a0 ? an.M(32.0f) : -an.M(32.0f)) + V13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                vk2Var.setScaleX(f4);
                vk2Var.setScaleY(f4);
                vk2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                break;
            case 9:
                fue fueVar = (fue) obj;
                fueVar.getClass();
                fueVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                fueVar.a.invalidate();
                break;
            default:
                tye tyeVar = (tye) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tyeVar.c = tyeVar.c();
                tyeVar.d = f * floatValue7;
                tyeVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
