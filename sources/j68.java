// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j68 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ti5 c;
    public final /* synthetic */ q68 d;

    public j68(q68 q68Var, int i, int i2, ti5 ti5Var) {
        this.d = q68Var;
        this.a = i;
        this.b = i2;
        this.c = ti5Var;
    }

    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v38 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        b6 b6Var;
        int i;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i2;
        q68 q68Var = this.d;
        b6 b6Var2 = q68Var.e;
        ArrayList arrayList = q68Var.a0;
        int[] iArr2 = q68Var.i0;
        ca9 ca9Var = q68Var.N;
        q68Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (q68Var.Q || !q68Var.isAttachedToWindow()) {
            return;
        }
        q68Var.setAlpha(1.0f);
        byte b = 0;
        ca9Var.getAnimatedDrawable().J(0, false, false);
        ca9Var.getAnimatedDrawable().L(37);
        ca9Var.d();
        q68Var.o(true);
        am.g3(new w48(this, (byte) 2), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        q68Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = am.q;
        int i3 = point.x;
        int i4 = point.y + am.m;
        int i5 = this.a;
        int i6 = i3 - i5;
        int i7 = i6 * i6;
        int i8 = this.b;
        int i9 = i4 - i8;
        int i10 = i9 * i9;
        int i11 = 2;
        double sqrt = Math.sqrt(i10 + i7);
        int i12 = i5 * i5;
        int i13 = 1;
        double sqrt2 = Math.sqrt(i10 + i12);
        int i14 = i8 * i8;
        final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i14 + i12)), Math.sqrt(i14 + i7));
        arrayList.clear();
        int childCount = b6Var2.getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = b6Var2.getChildAt(i15);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            m68 m68Var = new m68();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i5 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i8 - ((childAt.getMeasuredHeight() / 2) + iArr2[i13]);
            m68Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - am.M(40.0f);
            if (i15 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
                int i16 = i13;
                float[] fArr = new float[i16];
                fArr[0] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, fArr);
                Property property2 = View.SCALE_Y;
                float[] fArr2 = new float[i16];
                fArr2[0] = 1.0f;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr2);
                Animator[] animatorArr = new Animator[i11];
                animatorArr[0] = ofFloat;
                animatorArr[i16] = ofFloat2;
                animatorSet.playTogether(animatorArr);
                i = i3;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                b6Var = b6Var2;
                i = i3;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            m68Var.a = animatorSet3;
            Property property3 = View.SCALE_X;
            float f5 = 0.6f;
            if (i15 == -1) {
                f3 = 1.0f;
                f2 = 0.9f;
            } else {
                f2 = 0.6f;
                f3 = 1.04f;
            }
            int i17 = i;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property3, f2, f3);
            Property property4 = View.SCALE_Y;
            if (i15 == -1) {
                f4 = 1.0f;
                f5 = 0.9f;
                objectAnimator = ofFloat3;
                i2 = 2;
                iArr = iArr2;
            } else {
                f4 = 1.04f;
                objectAnimator = ofFloat3;
                iArr = iArr2;
                i2 = 2;
            }
            float[] fArr3 = new float[i2];
            fArr3[0] = f5;
            fArr3[1] = f4;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property4, fArr3);
            float[] fArr4 = new float[i2];
            // fill-array-data instruction
            fArr4[0] = 0.0f;
            fArr4[1] = 1.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, fArr4);
            Animator[] animatorArr2 = new Animator[3];
            animatorArr2[0] = objectAnimator;
            animatorArr2[1] = ofFloat4;
            animatorArr2[i2] = ofFloat5;
            animatorSet3.playTogether(animatorArr2);
            m68Var.a.addListener(new j48(animatorSet, i2));
            m68Var.a.setDuration(i15 == -1 ? 232L : 200L);
            m68Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(m68Var);
            i15++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            i3 = i17;
            i11 = 2;
            i13 = 1;
        }
        int i18 = i3;
        arrayList2.add(ObjectAnimator.ofFloat(q68Var.w, (Property<f6a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat6);
        ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h68
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q68 q68Var2 = j68.this.d;
                double animatedFraction = max * valueAnimator.getAnimatedFraction();
                int i19 = 0;
                while (true) {
                    ArrayList arrayList3 = q68Var2.a0;
                    if (i19 >= arrayList3.size()) {
                        return;
                    }
                    m68 m68Var2 = (m68) arrayList3.get(i19);
                    if (m68Var2.b <= animatedFraction) {
                        m68Var2.a.start();
                        arrayList3.remove(i19);
                        i19--;
                    }
                    i19++;
                }
            }
        });
        r63 r63Var = r63.h;
        animatorSet2.setInterpolator(r63Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(q68Var.b0, 1.0f);
        ofFloat7.addUpdateListener(new ue6(this, (byte) 10));
        ofFloat7.addListener(new i68(this, b));
        ofFloat7.setDuration(420L);
        ofFloat7.setInterpolator(r63Var);
        arrayList2.add(ofFloat7);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new i68(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        q68Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (am.R1() || q68Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i18 / 2.0f;
            M = am.M(29.0f);
        } else {
            f = (uma.q == 0 ? i18 / 2.0f : i18) / 2.0f;
            M = am.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) View.TRANSLATION_X, i5 - am.M(29.0f), f - M), ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) View.TRANSLATION_Y, i8 - am.M(29.0f), q68Var.M), ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(r63.g);
        animatorSet4.start();
    }
}
