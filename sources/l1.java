// default package

import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l1(t1 t1Var, AtomicReference atomicReference, float f, float f2, s1 s1Var) {
        this.d = t1Var;
        this.e = atomicReference;
        this.b = f;
        this.c = f2;
        this.f = s1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        float f = this.c;
        float f2 = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                t1 t1Var = (t1) frameLayout;
                s1 s1Var = (s1) obj;
                FrameLayout frameLayout2 = t1Var.K;
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                float floatValue = (f3.floatValue() - ((Float) ((AtomicReference) obj2).getAndSet(f3)).floatValue()) * 1000.0f * 8.0f;
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                Typeface typeface = bm.a;
                float min = Math.min(floatValue, 250.0f);
                while (true) {
                    float f4 = s1Var.a;
                    if (min <= 0.0f) {
                        float U1 = bm.U1(f2, f, f4);
                        t1Var.e0 = U1;
                        if (U1 > 0.8f && frameLayout2.getBackground() == null) {
                            frameLayout2.setBackground(t1Var.L);
                        }
                        t1Var.r.setAlpha(1.0f - t1Var.e0);
                        t1Var.s.setAlpha((float) Math.pow(1.0f - t1Var.e0, 2.0d));
                        t1Var.i();
                        frameLayout2.invalidate();
                        break;
                    } else {
                        float min2 = Math.min(min, 18.0f);
                        float f5 = s1Var.b;
                        float f6 = (((((-0.020170001f) * f5) + ((f4 - 1.0f) * (-3.8E-4f))) / 1.0f) * min2) + f5;
                        s1Var.b = f6;
                        s1Var.a = (f6 * min2) + f4;
                        min -= min2;
                    }
                }
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((HorizontalScrollView) frameLayout).setScrollX((int) go4.z(f, f2, floatValue2, f2));
                ((pc9) obj2).setOutlineProgress(1.0f - floatValue2);
                ((pc9) obj).setOutlineProgress(floatValue2);
                break;
        }
    }

    public /* synthetic */ l1(HorizontalScrollView horizontalScrollView, float f, float f2, pc9 pc9Var, pc9 pc9Var2) {
        this.d = horizontalScrollView;
        this.b = f;
        this.c = f2;
        this.e = pc9Var;
        this.f = pc9Var2;
    }
}
