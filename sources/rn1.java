// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                float T1 = pl.T1(1.0f, 0.6f, floatValue2);
                sx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = sx1Var.b;
                chatActivityEnterView2.h = T1;
                chatActivityEnterView2.v2();
                sx1 sx1Var2 = chatActivityEnterView.P4;
                sx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = sx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.v2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((u7) obj).c;
                sx1 sx1Var3 = chatActivityEnterView4.N4;
                float T12 = pl.T1(0.6f, 1.0f, floatValue3);
                sx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = sx1Var3.b;
                chatActivityEnterView5.h = T12;
                chatActivityEnterView5.v2();
                sx1 sx1Var4 = chatActivityEnterView4.P4;
                sx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = sx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.v2();
                break;
            case 3:
                ((o82) obj).Q.setTranslationY(pl.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                zo4 zo4Var = (zo4) obj;
                WindowManager.LayoutParams layoutParams = zo4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                zo4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                zo4Var.v();
                break;
            case 6:
                ((jo8) obj).S.setTranslationY(pl.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 7:
                z39 z39Var = (z39) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float T13 = pl.T1(0.0f, f, floatValue6);
                z39Var.a.setTranslationX(T13);
                z39Var.b.setTranslationX(T13);
                ImageView imageView = z39Var.c;
                imageView.setTranslationX(T13);
                di2 di2Var = z39Var.f;
                di2Var.setTranslationX((ag6.a0 ? pl.M(32.0f) : -pl.M(32.0f)) + T13);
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
                twc twcVar = (twc) obj;
                twcVar.getClass();
                twcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                twcVar.a.invalidate();
                break;
            default:
                e1d e1dVar = (e1d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e1dVar.c = e1dVar.c();
                e1dVar.d = f * floatValue7;
                e1dVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
