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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class te8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ mc6 c;
    public final /* synthetic */ af8 d;

    public te8(af8 af8Var, int i, int i2, mc6 mc6Var) {
        this.d = af8Var;
        this.a = i;
        this.b = i2;
        this.c = mc6Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        b6 b6Var;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        float f2;
        float f3;
        float f4;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        af8 af8Var = this.d;
        b6 b6Var2 = af8Var.e;
        ArrayList arrayList = af8Var.d0;
        int[] iArr2 = af8Var.l0;
        yi9 yi9Var = af8Var.Q;
        af8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (af8Var.T || !af8Var.isAttachedToWindow()) {
            return;
        }
        af8Var.setAlpha(1.0f);
        byte b = 0;
        yi9Var.getAnimatedDrawable().J(0, false, false);
        yi9Var.getAnimatedDrawable().L(37);
        yi9Var.d();
        af8Var.o(true);
        cn.h3(new p18(this, (byte) 14), 350L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        af8Var.U = animatorSet3;
        ArrayList arrayList2 = new ArrayList();
        Point point = cn.q;
        int i2 = point.x;
        int i3 = point.y + cn.m;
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
        int childCount = b6Var2.getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = b6Var2.getChildAt(i13);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            we8 we8Var = new we8();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i4 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i7 - ((childAt.getMeasuredHeight() / 2) + iArr2[i11]);
            we8Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - cn.M(40.0f);
            if (i13 != -1) {
                animatorSet2 = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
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
                b6Var = b6Var2;
                animatorSet = animatorSet3;
                animatorSet2 = null;
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            we8Var.a = animatorSet4;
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
            we8Var.a.addListener(new a58(animatorSet2, (byte) 5));
            we8Var.a.setDuration(i13 == -1 ? 232L : 200L);
            we8Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(we8Var);
            i13++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            animatorSet3 = animatorSet5;
            i11 = 1;
        }
        AnimatorSet animatorSet6 = animatorSet3;
        arrayList2.add(ObjectAnimator.ofFloat(af8Var.w, (Property<xfa, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat6);
        ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: re8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                af8 af8Var2 = te8.this.d;
                double animatedFraction = max * valueAnimator.getAnimatedFraction();
                int i15 = 0;
                while (true) {
                    ArrayList arrayList3 = af8Var2.d0;
                    if (i15 >= arrayList3.size()) {
                        return;
                    }
                    we8 we8Var2 = (we8) arrayList3.get(i15);
                    if (we8Var2.b <= animatedFraction) {
                        we8Var2.a.start();
                        arrayList3.remove(i15);
                        i15--;
                    }
                    i15++;
                }
            }
        });
        k93 k93Var = k93.h;
        animatorSet6.setInterpolator(k93Var);
        animatorSet6.setDuration(500L);
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(af8Var.e0, 1.0f);
        ofFloat7.addUpdateListener(new qg6(this, (byte) 14));
        ofFloat7.addListener(new se8(this, b));
        ofFloat7.setDuration(420L);
        ofFloat7.setInterpolator(k93Var);
        arrayList2.add(ofFloat7);
        animatorSet6.playTogether(arrayList2);
        animatorSet6.addListener(new se8(this, (byte) 1));
        animatorSet6.start();
        AnimatorSet animatorSet7 = new AnimatorSet();
        af8Var.V = animatorSet7;
        animatorSet7.setDuration(332L);
        if (cn.S1() || af8Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i2 / 2.0f;
            M = cn.M(29.0f);
        } else {
            f = (xwa.p == 0 ? i2 / 2.0f : i2) / 2.0f;
            M = cn.M(30.0f);
        }
        animatorSet7.playTogether(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) View.TRANSLATION_X, i4 - cn.M(29.0f), f - M), ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) View.TRANSLATION_Y, i7 - cn.M(29.0f), af8Var.P), ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet7.setInterpolator(k93.g);
        animatorSet7.start();
    }
}
