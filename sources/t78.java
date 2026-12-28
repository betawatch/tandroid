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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t78 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ j66 c;
    public final /* synthetic */ a88 d;

    public t78(a88 a88Var, int i, int i2, j66 j66Var) {
        this.d = a88Var;
        this.a = i;
        this.b = i2;
        this.c = j66Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        a6 a6Var;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        float f2;
        float f3;
        float f4;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        a88 a88Var = this.d;
        a6 a6Var2 = a88Var.e;
        ArrayList arrayList = a88Var.d0;
        int[] iArr2 = a88Var.l0;
        sa9 sa9Var = a88Var.Q;
        a88Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (a88Var.T || !a88Var.isAttachedToWindow()) {
            return;
        }
        a88Var.setAlpha(1.0f);
        byte b = 0;
        sa9Var.getAnimatedDrawable().J(0, false, false);
        sa9Var.getAnimatedDrawable().L(37);
        sa9Var.d();
        a88Var.o(true);
        nm.i3(new su7(this, (byte) 14), 350L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        a88Var.U = animatorSet3;
        ArrayList arrayList2 = new ArrayList();
        Point point = nm.q;
        int i2 = point.x;
        int i3 = point.y + nm.m;
        int i4 = this.a;
        int i5 = i2 - i4;
        int i6 = i5 * i5;
        int i7 = this.b;
        int i8 = i3 - i7;
        int i9 = i8 * i8;
        double sqrt = Math.sqrt(i9 + i6);
        int i10 = i4 * i4;
        int i11 = 1;
        double sqrt2 = Math.sqrt(i9 + i10);
        int i12 = i7 * i7;
        final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i12 + i10)), Math.sqrt(i12 + i6));
        arrayList.clear();
        int childCount = a6Var2.getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = a6Var2.getChildAt(i13);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            w78 w78Var = new w78();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i4 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i7 - ((childAt.getMeasuredHeight() / 2) + iArr2[i11]);
            w78Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - nm.M(40.0f);
            if (i13 != -1) {
                animatorSet2 = new AnimatorSet();
                Property property = View.SCALE_X;
                a6Var = a6Var2;
                int i14 = i11;
                float[] fArr = new float[i14];
                fArr[0] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, fArr);
                Property property2 = View.SCALE_Y;
                float[] fArr2 = new float[i14];
                fArr2[0] = 1.0f;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr2);
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = ofFloat;
                animatorArr[i14] = ofFloat2;
                animatorSet2.playTogether(animatorArr);
                animatorSet = animatorSet3;
                animatorSet2.setDuration(140L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
            } else {
                a6Var = a6Var2;
                animatorSet = animatorSet3;
                animatorSet2 = null;
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            w78Var.a = animatorSet4;
            Property property3 = View.SCALE_X;
            float f5 = 0.6f;
            if (i13 == -1) {
                f3 = 1.0f;
                f2 = 0.9f;
            } else {
                f2 = 0.6f;
                f3 = 1.04f;
            }
            AnimatorSet animatorSet5 = animatorSet;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property3, f2, f3);
            Property property4 = View.SCALE_Y;
            if (i13 == -1) {
                f4 = 1.0f;
                f5 = 0.9f;
                objectAnimator = ofFloat3;
                i = 2;
                iArr = iArr2;
            } else {
                f4 = 1.04f;
                objectAnimator = ofFloat3;
                iArr = iArr2;
                i = 2;
            }
            float[] fArr3 = new float[i];
            fArr3[0] = f5;
            fArr3[1] = f4;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property4, fArr3);
            float[] fArr4 = new float[i];
            // fill-array-data instruction
            fArr4[0] = 0.0f;
            fArr4[1] = 1.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, fArr4);
            Animator[] animatorArr2 = new Animator[3];
            animatorArr2[0] = objectAnimator;
            animatorArr2[1] = ofFloat4;
            animatorArr2[i] = ofFloat5;
            animatorSet4.playTogether(animatorArr2);
            w78Var.a.addListener(new gx7(animatorSet2, (byte) 6));
            w78Var.a.setDuration(i13 == -1 ? 232L : 200L);
            w78Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(w78Var);
            i13++;
            a6Var2 = a6Var;
            iArr2 = iArr;
            animatorSet3 = animatorSet5;
            i11 = 1;
        }
        AnimatorSet animatorSet6 = animatorSet3;
        arrayList2.add(ObjectAnimator.ofFloat(a88Var.w, (Property<u6a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat6);
        ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r78
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a88 a88Var2 = t78.this.d;
                double animatedFraction = max * valueAnimator.getAnimatedFraction();
                int i15 = 0;
                while (true) {
                    ArrayList arrayList3 = a88Var2.d0;
                    if (i15 >= arrayList3.size()) {
                        return;
                    }
                    w78 w78Var2 = (w78) arrayList3.get(i15);
                    if (w78Var2.b <= animatedFraction) {
                        w78Var2.a.start();
                        arrayList3.remove(i15);
                        i15--;
                    }
                    i15++;
                }
            }
        });
        h63 h63Var = h63.h;
        animatorSet6.setInterpolator(h63Var);
        animatorSet6.setDuration(500L);
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(a88Var.e0, 1.0f);
        ofFloat7.addUpdateListener(new ja6(this, (byte) 14));
        ofFloat7.addListener(new s78(this, b));
        ofFloat7.setDuration(420L);
        ofFloat7.setInterpolator(h63Var);
        arrayList2.add(ofFloat7);
        animatorSet6.playTogether(arrayList2);
        animatorSet6.addListener(new s78(this, (byte) 1));
        animatorSet6.start();
        AnimatorSet animatorSet7 = new AnimatorSet();
        a88Var.V = animatorSet7;
        animatorSet7.setDuration(332L);
        if (nm.S1() || a88Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i2 / 2.0f;
            M = nm.M(29.0f);
        } else {
            f = (fna.p == 0 ? i2 / 2.0f : i2) / 2.0f;
            M = nm.M(30.0f);
        }
        animatorSet7.playTogether(ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) View.TRANSLATION_X, i4 - nm.M(29.0f), f - M), ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) View.TRANSLATION_Y, i7 - nm.M(29.0f), a88Var.P), ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet7.setInterpolator(h63.g);
        animatorSet7.start();
    }
}
