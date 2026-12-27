// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s08 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ValueAnimator[] e;
    public final /* synthetic */ float[] f;
    public final /* synthetic */ w66 h;

    public s08(LinearLayout linearLayout, int[] iArr, int i, int i2, ValueAnimator[] valueAnimatorArr, float[] fArr, w66 w66Var) {
        this.a = linearLayout;
        this.b = iArr;
        this.c = i;
        this.d = i2;
        this.e = valueAnimatorArr;
        this.f = fArr;
        this.h = w66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onGlobalLayout() {
        final float f;
        ValueAnimator valueAnimator;
        final float f2;
        final float f3;
        int i;
        int z;
        int i2;
        final LinearLayout linearLayout = this.a;
        if (!linearLayout.isAttachedToWindow()) {
            linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            return;
        }
        int[] iArr = this.b;
        if (iArr[1] == 0) {
            int[] iArr2 = new int[2];
            linearLayout.getLocationOnScreen(iArr2);
            iArr[1] = iArr2[1];
        }
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(linearLayout);
        boolean z2 = a != null && a.a.p(8);
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (z2) {
            int i4 = iArr[0];
            if ((i4 != Integer.MAX_VALUE && i4 != Integer.MIN_VALUE) || (i2 = a.a.f(8).d) <= 0) {
                return;
            }
            View rootView = linearLayout.getRootView();
            int[] iArr3 = new int[2];
            rootView.getLocationOnScreen(iArr3);
            i3 = (rootView.getHeight() + iArr3[1]) - i2;
        }
        if (i3 != iArr[0]) {
            iArr[0] = i3;
            int i5 = this.c;
            final float f4 = i5;
            float f5 = 0.0f;
            if (z2 && (z = cz6.z(8.0f, i3, (i = iArr[1]))) < i5) {
                int i6 = this.d;
                float max = Math.max(z, i6);
                if (z >= i6) {
                    f = 0.0f;
                    f4 = max;
                    ValueAnimator[] valueAnimatorArr = this.e;
                    valueAnimator = valueAnimatorArr[0];
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    final float[] fArr = this.f;
                    f2 = fArr[0];
                    f3 = fArr[1];
                    if (f2 == f || f3 != f4) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorArr[0] = ofFloat;
                        final w66 w66Var = this.h;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r08
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                float f6 = f;
                                float f7 = f2;
                                float z3 = jl4.z(f6, f7, floatValue, f7);
                                float[] fArr2 = fArr;
                                fArr2[0] = z3;
                                float f8 = f4;
                                float f9 = f3;
                                fArr2[1] = jl4.z(f8, f9, floatValue, f9);
                                w66Var.a0(z3);
                                LinearLayout linearLayout2 = linearLayout;
                                linearLayout2.getLayoutParams().height = Math.round(fArr2[1]);
                                linearLayout2.requestLayout();
                            }
                        });
                        valueAnimatorArr[0].setDuration(250L);
                        valueAnimatorArr[0].setInterpolator(new c93(0.2d, 0.0d, 0.0d, 1.0d));
                        valueAnimatorArr[0].start();
                    }
                    return;
                }
                int max2 = Math.max(0, Math.min(i6 - z, i - (an.M(8.0f) + (a.getCurrentActionBarHeight() + an.m))));
                f5 = -max2;
                f4 = Math.min(i5, z + max2);
            }
            f = f5;
            ValueAnimator[] valueAnimatorArr2 = this.e;
            valueAnimator = valueAnimatorArr2[0];
            if (valueAnimator != null) {
            }
            final float[] fArr2 = this.f;
            f2 = fArr2[0];
            f3 = fArr2[1];
            if (f2 == f) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorArr2[0] = ofFloat2;
            final w66 w66Var2 = this.h;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r08
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f6 = f;
                    float f7 = f2;
                    float z3 = jl4.z(f6, f7, floatValue, f7);
                    float[] fArr22 = fArr2;
                    fArr22[0] = z3;
                    float f8 = f4;
                    float f9 = f3;
                    fArr22[1] = jl4.z(f8, f9, floatValue, f9);
                    w66Var2.a0(z3);
                    LinearLayout linearLayout2 = linearLayout;
                    linearLayout2.getLayoutParams().height = Math.round(fArr22[1]);
                    linearLayout2.requestLayout();
                }
            });
            valueAnimatorArr2[0].setDuration(250L);
            valueAnimatorArr2[0].setInterpolator(new c93(0.2d, 0.0d, 0.0d, 1.0d));
            valueAnimatorArr2[0].start();
        }
    }
}
