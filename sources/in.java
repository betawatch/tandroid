// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class in implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ in(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float max;
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                pn pnVar = (pn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnVar.lastDrawnCy = pm.V1(f4, f3, floatValue);
                pnVar.lastDrawnCx = pm.V1(f2, f, floatValue);
                break;
            case 1:
                kl1 kl1Var = (kl1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kl1Var.k = vd4.A(f3, f4, floatValue2, f4);
                kl1Var.l = vd4.A(f, f2, floatValue2, f2);
                kl1Var.a.a(f3, f, false);
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt4 rt4Var = ((gm3) ((fm3) obj).b).a;
                rt4Var.d = vd4.A(f3, f4, floatValue3, f4);
                rt4Var.i = vd4.A(f, f2, floatValue3, f2);
                break;
            case 3:
                s sVar = (s) obj;
                rve rveVar = sVar.L;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.P2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.H.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                ChatActivityEnterView chatActivityEnterView = weakReference != null ? (ChatActivityEnterView) weakReference.get() : null;
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.W2();
                }
                for (int i = 0; i < rveVar.getChildCount(); i++) {
                    View childAt = rveVar.getChildAt(i);
                    if (childAt.getBackground() instanceof zm0) {
                        ((zm0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                zm0 zm0Var = sVar.Q2;
                if (zm0Var != null) {
                    zm0Var.updateColors();
                }
                sVar.S1.invalidate();
                Activity parentActivity = sVar.f.getParentActivity();
                if (parentActivity != null) {
                    WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                    if (f2 >= 0.0f || floatValue4 < 1.0f) {
                        if (f2 < 0.0f) {
                            f2 = f;
                        }
                        max = Math.max(0.01f, ((f2 - f) * floatValue4) + f);
                    } else {
                        max = -1.0f;
                    }
                    attributes.screenBrightness = max;
                    parentActivity.getWindow().setAttributes(attributes);
                    break;
                }
                break;
            default:
                sc1 sc1Var = (sc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                go9 go9Var = sc1Var.a;
                go9Var.setScaleX(pm.V1(f4, f3, floatValue5));
                go9Var.setScaleY(pm.V1(f4, f3, floatValue5));
                go9Var.setTranslationX(f2 * floatValue5);
                go9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                go9Var.setAlpha(f5);
                sc1Var.s = f5;
                sc1Var.invalidate();
                break;
        }
    }
}
