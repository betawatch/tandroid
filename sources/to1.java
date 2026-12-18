// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ to1(Object obj, float f, byte b) {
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
                zw1 zw1Var = (zw1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.d9 = floatValue;
                zw1Var.h9 = floatValue / f;
                View view = zw1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f2 = ChatActivityEnterView.j9;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null) {
                    yz1Var.setAlpha(1.0f - floatValue2);
                }
                uy1 uy1Var = chatActivityEnterView.Q4;
                float U1 = cm.U1(1.0f, 0.6f, floatValue2);
                uy1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = uy1Var.b;
                chatActivityEnterView2.h = U1;
                chatActivityEnterView2.y2();
                uy1 uy1Var2 = chatActivityEnterView.S4;
                uy1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = uy1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.y2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                uy1 uy1Var3 = chatActivityEnterView4.Q4;
                float U12 = cm.U1(0.6f, 1.0f, floatValue3);
                uy1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = uy1Var3.b;
                chatActivityEnterView5.h = U12;
                chatActivityEnterView5.y2();
                uy1 uy1Var4 = chatActivityEnterView4.S4;
                uy1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = uy1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.y2();
                break;
            case 3:
                ((y92) obj).T.setTranslationY(cm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                nt4 nt4Var = (nt4) obj;
                WindowManager.LayoutParams layoutParams = nt4Var.g;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt4Var.F = floatValue5;
                layoutParams.x = (int) floatValue5;
                nt4Var.k.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                nt4Var.v();
                break;
            case 6:
                s sVar = (s) obj;
                float exp = (float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sVar.a2 = exp;
                float f3 = (exp - 1.0f) / (f - 1.0f);
                sVar.D0 = f3;
                sVar.V.E(f3);
                break;
            case 7:
                ((kx8) obj).V.setTranslationY(cm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 8:
                hd9 hd9Var = (hd9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float U13 = cm.U1(0.0f, f, floatValue6);
                hd9Var.a.setTranslationX(U13);
                hd9Var.b.setTranslationX(U13);
                ImageView imageView = hd9Var.c;
                imageView.setTranslationX(U13);
                ck2 ck2Var = hd9Var.f;
                ck2Var.setTranslationX((on6.a0 ? cm.M(32.0f) : -cm.M(32.0f)) + U13);
                float f4 = (floatValue6 * 0.5f) + 0.5f;
                ck2Var.setScaleX(f4);
                ck2Var.setScaleY(f4);
                ck2Var.setAlpha(floatValue6);
                float f5 = 1.0f - floatValue6;
                float f6 = (f5 * 0.5f) + 0.5f;
                imageView.setScaleX(f6);
                imageView.setScaleY(f6);
                imageView.setAlpha(f5);
                break;
            case 9:
                aad aadVar = (aad) obj;
                aadVar.getClass();
                aadVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                aadVar.a.invalidate();
                break;
            default:
                led ledVar = (led) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ledVar.c = ledVar.c();
                ledVar.d = f * floatValue7;
                ledVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
