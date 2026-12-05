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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g58 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ oh5 c;
    public final /* synthetic */ n58 d;

    public g58(n58 n58Var, int i, int i2, oh5 oh5Var) {
        this.d = n58Var;
        this.a = i;
        this.b = i2;
        this.c = oh5Var;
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
        n58 n58Var = this.d;
        b6 b6Var2 = n58Var.e;
        ArrayList arrayList = n58Var.a0;
        int[] iArr2 = n58Var.i0;
        x89 x89Var = n58Var.N;
        n58Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (n58Var.Q || !n58Var.isAttachedToWindow()) {
            return;
        }
        n58Var.setAlpha(1.0f);
        x89Var.getAnimatedDrawable().J(0, false, false);
        x89Var.getAnimatedDrawable().L(37);
        x89Var.d();
        n58Var.o(true);
        pl.f3(new ob7(this, (byte) 29), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        n58Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = pl.q;
        int i = point.x;
        int i2 = point.y + pl.m;
        int i3 = this.a;
        int i4 = i - i3;
        int i5 = i4 * i4;
        int i6 = this.b;
        int i7 = i2 - i6;
        int i8 = i7 * i7;
        byte b = 0;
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
            j58 j58Var = new j58();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[b]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            j58Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - pl.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
                float[] fArr = new float[i10];
                fArr[b] = 1.0f;
                view = childAt;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
                Property property2 = View.SCALE_Y;
                iArr = iArr2;
                float[] fArr2 = new float[1];
                fArr2[b] = 1.0f;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
                Animator[] animatorArr = new Animator[2];
                animatorArr[b] = ofFloat;
                animatorArr[1] = ofFloat2;
                animatorSet.playTogether(animatorArr);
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
            j58Var.a = animatorSet3;
            Property property3 = View.SCALE_X;
            if (i12 == -1) {
                f2 = 1.0f;
                f3 = 0.9f;
            } else {
                f2 = 1.04f;
                f3 = 0.6f;
            }
            float[] fArr3 = new float[2];
            fArr3[b] = f3;
            fArr3[1] = f2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, fArr3);
            Property property4 = View.SCALE_Y;
            if (i12 == -1) {
                f4 = 1.0f;
                f5 = 0.9f;
            } else {
                f4 = 1.04f;
                f5 = 0.6f;
            }
            float[] fArr4 = new float[2];
            fArr4[b] = f5;
            fArr4[1] = f4;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property4, fArr4);
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            Animator[] animatorArr2 = new Animator[3];
            animatorArr2[b] = ofFloat3;
            animatorArr2[1] = ofFloat4;
            animatorArr2[2] = ofFloat5;
            animatorSet3.playTogether(animatorArr2);
            j58Var.a.addListener(new e58(animatorSet, b));
            j58Var.a.setDuration(i12 == -1 ? 232L : 200L);
            j58Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(j58Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            b = 0;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(n58Var.w, (Property<fu, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat6);
        ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d58
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                n58 n58Var2 = g58.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = n58Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    j58 j58Var2 = (j58) arrayList3.get(i13);
                    if (j58Var2.b <= animatedFraction) {
                        j58Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        j63 j63Var = j63.h;
        animatorSet2.setInterpolator(j63Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(n58Var.b0, 1.0f);
        ofFloat7.addUpdateListener(new pd6(this, (byte) 8));
        ofFloat7.addListener(new f58(this, (byte) 0));
        ofFloat7.setDuration(420L);
        ofFloat7.setInterpolator(j63Var);
        arrayList2.add(ofFloat7);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new f58(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        n58Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (pl.Q1() || n58Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = pl.M(29.0f);
        } else {
            f = (tla.p == 0 ? i / 2.0f : i) / 2.0f;
            M = pl.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) View.TRANSLATION_X, i3 - pl.M(29.0f), f - M), ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) View.TRANSLATION_Y, i6 - pl.M(29.0f), n58Var.M), ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(j63.g);
        animatorSet4.start();
    }
}
