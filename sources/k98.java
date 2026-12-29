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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k98 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ m66 c;
    public final /* synthetic */ r98 d;

    public k98(r98 r98Var, int i, int i2, m66 m66Var) {
        this.d = r98Var;
        this.a = i;
        this.b = i2;
        this.c = m66Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        a6 a6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        float f5;
        r98 r98Var = this.d;
        a6 a6Var2 = r98Var.e;
        ArrayList arrayList = r98Var.d0;
        int[] iArr2 = r98Var.l0;
        lc9 lc9Var = r98Var.Q;
        r98Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (r98Var.T || !r98Var.isAttachedToWindow()) {
            return;
        }
        r98Var.setAlpha(1.0f);
        byte b = 0;
        lc9Var.getAnimatedDrawable().J(0, false, false);
        lc9Var.getAnimatedDrawable().L(37);
        lc9Var.d();
        r98Var.o(true);
        nm.i3(new kv7(this, (byte) 16), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        r98Var.U = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = nm.q;
        int i = point.x;
        int i2 = point.y + nm.m;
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
        int childCount = a6Var2.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = a6Var2.getChildAt(i12);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            n98 n98Var = new n98();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            n98Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - nm.M(40.0f);
            if (i12 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                a6Var = a6Var2;
                float[] fArr = new float[i10];
                fArr[0] = 1.0f;
                view = childAt;
                iArr = iArr2;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
                d = max;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                a6Var = a6Var2;
                iArr = iArr2;
                d = max;
                view = childAt;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            n98Var.a = animatorSet3;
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
            n98Var.a.addListener(new my7(animatorSet, (byte) 6));
            n98Var.a.setDuration(i12 == -1 ? 232L : 200L);
            n98Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(n98Var);
            i12++;
            a6Var2 = a6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(r98Var.w, (Property<p8a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i98
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                r98 r98Var2 = k98.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = r98Var2.d0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    n98 n98Var2 = (n98) arrayList3.get(i13);
                    if (n98Var2.b <= animatedFraction) {
                        n98Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        i63 i63Var = i63.h;
        animatorSet2.setInterpolator(i63Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(r98Var.e0, 1.0f);
        ofFloat3.addUpdateListener(new na6(this, (byte) 14));
        ofFloat3.addListener(new j98(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(i63Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new j98(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        r98Var.V = animatorSet4;
        animatorSet4.setDuration(332L);
        if (nm.S1() || r98Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = nm.M(29.0f);
        } else {
            f = (apa.p == 0 ? i / 2.0f : i) / 2.0f;
            M = nm.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) View.TRANSLATION_X, i3 - nm.M(29.0f), f - M), ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) View.TRANSLATION_Y, i6 - nm.M(29.0f), r98Var.P), ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(i63.g);
        animatorSet4.start();
    }
}
