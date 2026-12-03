// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rn1(Object obj, float f, byte b) {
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
                bw1 bw1Var = (bw1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Z8 = floatValue;
                bw1Var.d9 = floatValue / f;
                View view = bw1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vy1 vy1Var = chatActivityEnterView.F0;
                if (vy1Var != null) {
                    vy1Var.setAlpha(1.0f - floatValue2);
                }
                sx1 sx1Var = chatActivityEnterView.N4;
                float S1 = ol.S1(1.0f, 0.6f, floatValue2);
                sx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = sx1Var.b;
                chatActivityEnterView2.h = S1;
                chatActivityEnterView2.x2();
                sx1 sx1Var2 = chatActivityEnterView.P4;
                sx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = sx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.x2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((t7) obj).c;
                sx1 sx1Var3 = chatActivityEnterView4.N4;
                float S12 = ol.S1(0.6f, 1.0f, floatValue3);
                sx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = sx1Var3.b;
                chatActivityEnterView5.h = S12;
                chatActivityEnterView5.x2();
                sx1 sx1Var4 = chatActivityEnterView4.P4;
                sx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = sx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.x2();
                break;
            case 3:
                ((o82) obj).Q.setTranslationY(ol.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    View view2 = (View) arrayList.get(i2);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                break;
            case 5:
                qo4 qo4Var = (qo4) obj;
                WindowManager.LayoutParams layoutParams = qo4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                qo4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                qo4Var.v();
                break;
            case 6:
                ((cn8) obj).S.setTranslationY(ol.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 7:
                r29 r29Var = (r29) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float S13 = ol.S1(0.0f, f, floatValue6);
                r29Var.a.setTranslationX(S13);
                r29Var.b.setTranslationX(S13);
                ImageView imageView = r29Var.c;
                imageView.setTranslationX(S13);
                di2 di2Var = r29Var.f;
                di2Var.setTranslationX((pf6.a0 ? ol.M(32.0f) : -ol.M(32.0f)) + S13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                di2Var.setScaleX(f2);
                di2Var.setScaleY(f2);
                di2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                break;
            case 8:
                dvc dvcVar = (dvc) obj;
                dvcVar.getClass();
                dvcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                dvcVar.a.invalidate();
                break;
            default:
                pzc pzcVar = (pzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pzcVar.c = pzcVar.c();
                pzcVar.d = f * floatValue7;
                pzcVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
