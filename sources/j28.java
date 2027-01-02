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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j28 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ y06 c;
    public final /* synthetic */ q28 d;

    public j28(q28 q28Var, int i, int i2, y06 y06Var) {
        this.d = q28Var;
        this.a = i;
        this.b = i2;
        this.c = y06Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        c6 c6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        float f5;
        q28 q28Var = this.d;
        c6 c6Var2 = q28Var.e;
        ArrayList arrayList = q28Var.d0;
        int[] iArr2 = q28Var.l0;
        p39 p39Var = q28Var.Q;
        q28Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (q28Var.T || !q28Var.isAttachedToWindow()) {
            return;
        }
        q28Var.setAlpha(1.0f);
        byte b = 0;
        p39Var.getAnimatedDrawable().J(0, false, false);
        p39Var.getAnimatedDrawable().L(37);
        p39Var.d();
        q28Var.o(true);
        pm.i3(new xp7(this, (byte) 12), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        q28Var.U = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = pm.q;
        int i = point.x;
        int i2 = point.y + pm.m;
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
        int childCount = c6Var2.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = c6Var2.getChildAt(i12);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            m28 m28Var = new m28();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            m28Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - pm.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                c6Var = c6Var2;
                float[] fArr = new float[i10];
                fArr[0] = 1.0f;
                view = childAt;
                iArr = iArr2;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
                d = max;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                c6Var = c6Var2;
                iArr = iArr2;
                d = max;
                view = childAt;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            m28Var.a = animatorSet3;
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
            m28Var.a.addListener(new rr7(animatorSet, (byte) 6));
            m28Var.a.setDuration(i12 == -1 ? 232L : 200L);
            m28Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(m28Var);
            i12++;
            c6Var2 = c6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(q28Var.w, (Property<ey9, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h28
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q28 q28Var2 = j28.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = q28Var2.d0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    m28 m28Var2 = (m28) arrayList3.get(i13);
                    if (m28Var2.b <= animatedFraction) {
                        m28Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        q33 q33Var = q33.h;
        animatorSet2.setInterpolator(q33Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(q28Var.e0, 1.0f);
        ofFloat3.addUpdateListener(new x46(this, (byte) 14));
        ofFloat3.addListener(new i28(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(q33Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new i28(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        q28Var.V = animatorSet4;
        animatorSet4.setDuration(332L);
        if (pm.S1() || q28Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = pm.M(29.0f);
        } else {
            f = (yda.p == 0 ? i / 2.0f : i) / 2.0f;
            M = pm.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) View.TRANSLATION_X, i3 - pm.M(29.0f), f - M), ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) View.TRANSLATION_Y, i6 - pm.M(29.0f), q28Var.P), ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(q33.g);
        animatorSet4.start();
    }
}
