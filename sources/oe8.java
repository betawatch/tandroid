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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oe8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fc6 c;
    public final /* synthetic */ ve8 d;

    public oe8(ve8 ve8Var, int i, int i2, fc6 fc6Var) {
        this.d = ve8Var;
        this.a = i;
        this.b = i2;
        this.c = fc6Var;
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
        ve8 ve8Var = this.d;
        b6 b6Var2 = ve8Var.e;
        ArrayList arrayList = ve8Var.d0;
        int[] iArr2 = ve8Var.l0;
        ti9 ti9Var = ve8Var.Q;
        ve8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (ve8Var.T || !ve8Var.isAttachedToWindow()) {
            return;
        }
        ve8Var.setAlpha(1.0f);
        byte b = 0;
        ti9Var.getAnimatedDrawable().J(0, false, false);
        ti9Var.getAnimatedDrawable().L(37);
        ti9Var.d();
        ve8Var.o(true);
        an.i3(new e28(this, (byte) 12), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ve8Var.U = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = an.q;
        int i = point.x;
        int i2 = point.y + an.m;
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
            re8 re8Var = new re8();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            re8Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - an.M(40.0f);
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
            re8Var.a = animatorSet3;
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
            re8Var.a.addListener(new v48(animatorSet, (byte) 5));
            re8Var.a.setDuration(i12 == -1 ? 232L : 200L);
            re8Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(re8Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(ve8Var.w, (Property<qfa, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: me8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ve8 ve8Var2 = oe8.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = ve8Var2.d0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    re8 re8Var2 = (re8) arrayList3.get(i13);
                    if (re8Var2.b <= animatedFraction) {
                        re8Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        c93 c93Var = c93.h;
        animatorSet2.setInterpolator(c93Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ve8Var.e0, 1.0f);
        ofFloat3.addUpdateListener(new jg6(this, (byte) 14));
        ofFloat3.addListener(new ne8(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(c93Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new ne8(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        ve8Var.V = animatorSet4;
        animatorSet4.setDuration(332L);
        if (an.S1() || ve8Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = an.M(29.0f);
        } else {
            f = (pwa.p == 0 ? i / 2.0f : i) / 2.0f;
            M = an.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) View.TRANSLATION_X, i3 - an.M(29.0f), f - M), ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) View.TRANSLATION_Y, i6 - an.M(29.0f), ve8Var.P), ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(c93.g);
        animatorSet4.start();
    }
}
