// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gn(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                nn nnVar = (nn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nnVar.lastDrawnCy = nm.V1(f4, f3, floatValue);
                nnVar.lastDrawnCx = nm.V1(f2, f, floatValue);
                break;
            case 1:
                km1 km1Var = (km1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                km1Var.k = sh4.z(f3, f4, floatValue2, f4);
                km1Var.l = sh4.z(f, f2, floatValue2, f2);
                km1Var.a.a(f3, f, false);
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by4 by4Var = ((ep3) ((dp3) obj).b).a;
                by4Var.d = sh4.z(f3, f4, floatValue3, f4);
                by4Var.i = sh4.z(f, f2, floatValue3, f2);
                break;
            case 3:
                s sVar = (s) obj;
                mme mmeVar = sVar.L;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.P2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.H.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                ChatActivityEnterView chatActivityEnterView = weakReference != null ? (ChatActivityEnterView) weakReference.get() : null;
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.U2();
                }
                for (int i = 0; i < mmeVar.getChildCount(); i++) {
                    View childAt = mmeVar.getChildAt(i);
                    if (childAt.getBackground() instanceof in0) {
                        ((in0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                in0 in0Var = sVar.Q2;
                if (in0Var != null) {
                    in0Var.updateColors();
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
                nd1 nd1Var = (nd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy9 oy9Var = nd1Var.a;
                oy9Var.setScaleX(nm.V1(f4, f3, floatValue5));
                oy9Var.setScaleY(nm.V1(f4, f3, floatValue5));
                oy9Var.setTranslationX(f2 * floatValue5);
                oy9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                oy9Var.setAlpha(f5);
                nd1Var.s = f5;
                nd1Var.invalidate();
                break;
        }
    }
}
