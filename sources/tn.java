// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tn(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                ao aoVar = (ao) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aoVar.lastDrawnCy = an.V1(f4, f3, floatValue);
                aoVar.lastDrawnCx = an.V1(f2, f, floatValue);
                break;
            case 1:
                tn1 tn1Var = (tn1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn1Var.k = jl4.z(f3, f4, floatValue2, f4);
                tn1Var.l = jl4.z(f, f2, floatValue2, f2);
                tn1Var.a.a(f3, f, false);
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z15 z15Var = ((ds3) ((cs3) obj).b).a;
                z15Var.d = jl4.z(f3, f4, floatValue3, f4);
                z15Var.i = jl4.z(f, f2, floatValue3, f2);
                break;
            case 3:
                s sVar = (s) obj;
                tqd tqdVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.O2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.y.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                ChatActivityEnterView chatActivityEnterView = weakReference != null ? (ChatActivityEnterView) weakReference.get() : null;
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.U2();
                }
                for (int i = 0; i < tqdVar.getChildCount(); i++) {
                    View childAt = tqdVar.getChildAt(i);
                    if (childAt.getBackground() instanceof eo0) {
                        ((eo0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                eo0 eo0Var = sVar.P2;
                if (eo0Var != null) {
                    eo0Var.updateColors();
                }
                sVar.R1.invalidate();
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
                ue1 ue1Var = (ue1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d5a d5aVar = ue1Var.a;
                d5aVar.setScaleX(an.V1(f4, f3, floatValue5));
                d5aVar.setScaleY(an.V1(f4, f3, floatValue5));
                d5aVar.setTranslationX(f2 * floatValue5);
                d5aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                d5aVar.setAlpha(f5);
                ue1Var.s = f5;
                ue1Var.invalidate();
                break;
        }
    }
}
