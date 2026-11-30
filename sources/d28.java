// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d28 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qi5 c;
    public final /* synthetic */ k28 d;

    public d28(k28 k28Var, int i, int i2, qi5 qi5Var) {
        this.d = k28Var;
        this.a = i;
        this.b = i2;
        this.c = qi5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        b6 b6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        float f5;
        k28 k28Var = this.d;
        b6 b6Var2 = k28Var.e;
        ArrayList arrayList = k28Var.a0;
        int[] iArr2 = k28Var.i0;
        s59 s59Var = k28Var.N;
        k28Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (k28Var.Q || !k28Var.isAttachedToWindow()) {
            return;
        }
        k28Var.setAlpha(1.0f);
        byte b = 0;
        s59Var.getAnimatedDrawable().I(0, false, false);
        s59Var.getAnimatedDrawable().K(37);
        s59Var.d();
        k28Var.o(true);
        hl.e3(new qg7(this, (byte) 22), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        k28Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = hl.q;
        int i = point.x;
        int i2 = point.y + hl.m;
        int i3 = this.a;
        int i4 = i - i3;
        int i5 = i4 * i4;
        int i6 = this.b;
        int i7 = i2 - i6;
        int i8 = i7 * i7;
        int i9 = i3 * i3;
        int i10 = 1;
        int i11 = i6 * i6;
        double max = Math.max(Math.max(Math.max(Math.sqrt(i8 + i5), Math.sqrt(i8 + i9)), Math.sqrt(i9 + i11)), Math.sqrt(i11 + i5));
        arrayList.clear();
        int childCount = b6Var2.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = b6Var2.getChildAt(i12);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            g28 g28Var = new g28();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            g28Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - hl.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
                float[] fArr = new float[i10];
                fArr[0] = 1.0f;
                view = childAt;
                iArr = iArr2;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
                d = max;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                b6Var = b6Var2;
                iArr = iArr2;
                d = max;
                view = childAt;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            g28Var.a = animatorSet3;
            Property property2 = View.SCALE_X;
            if (i12 == -1) {
                f2 = 1.0f;
                f3 = 0.9f;
            } else {
                f2 = 1.04f;
                f3 = 0.6f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f3, f2);
            Property property3 = View.SCALE_Y;
            if (i12 == -1) {
                f4 = 1.0f;
                f5 = 0.9f;
            } else {
                f4 = 1.04f;
                f5 = 0.6f;
            }
            animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, f5, f4), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
            g28Var.a.addListener(new cf5((Object) animatorSet, (byte) 24));
            g28Var.a.setDuration(i12 == -1 ? 232L : 200L);
            g28Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(g28Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(k28Var.w, (Property<st, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b28
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                k28 k28Var2 = d28.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = k28Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    g28 g28Var2 = (g28) arrayList3.get(i13);
                    if (g28Var2.b <= animatedFraction) {
                        g28Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        v43 v43Var = v43.h;
        animatorSet2.setInterpolator(v43Var);
        animatorSet2.setDuration(500L);
        byte b2 = 1;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(k28Var.b0, 1.0f);
        ofFloat3.addUpdateListener(new p18(this, b2));
        ofFloat3.addListener(new c28(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(v43Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new c28(this, b2));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        k28Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (hl.P1() || k28Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = hl.M(29.0f);
        } else {
            f = (qia.q == 0 ? i / 2.0f : i) / 2.0f;
            M = hl.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) View.TRANSLATION_X, i3 - hl.M(29.0f), f - M), ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) View.TRANSLATION_Y, i6 - hl.M(29.0f), k28Var.M), ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(v43.g);
        animatorSet4.start();
    }
}
