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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tf8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pc6 c;
    public final /* synthetic */ ag8 d;

    public tf8(ag8 ag8Var, int i, int i2, pc6 pc6Var) {
        this.d = ag8Var;
        this.a = i;
        this.b = i2;
        this.c = pc6Var;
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
        ag8 ag8Var = this.d;
        b6 b6Var2 = ag8Var.e;
        ArrayList arrayList = ag8Var.d0;
        int[] iArr2 = ag8Var.l0;
        yj9 yj9Var = ag8Var.Q;
        ag8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (ag8Var.T || !ag8Var.isAttachedToWindow()) {
            return;
        }
        ag8Var.setAlpha(1.0f);
        byte b = 0;
        yj9Var.getAnimatedDrawable().J(0, false, false);
        yj9Var.getAnimatedDrawable().L(37);
        yj9Var.d();
        ag8Var.o(true);
        cn.h3(new x28(this, (byte) 12), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ag8Var.U = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = cn.q;
        int i = point.x;
        int i2 = point.y + cn.m;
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
            wf8 wf8Var = new wf8();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            wf8Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - cn.M(40.0f);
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
            wf8Var.a = animatorSet3;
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
            wf8Var.a.addListener(new o58(animatorSet, (byte) 5));
            wf8Var.a.setDuration(i12 == -1 ? 232L : 200L);
            wf8Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(wf8Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(ag8Var.w, (Property<wga, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rf8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ag8 ag8Var2 = tf8.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = ag8Var2.d0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    wf8 wf8Var2 = (wf8) arrayList3.get(i13);
                    if (wf8Var2.b <= animatedFraction) {
                        wf8Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        m93 m93Var = m93.h;
        animatorSet2.setInterpolator(m93Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ag8Var.e0, 1.0f);
        ofFloat3.addUpdateListener(new bm6(this, (byte) 13));
        ofFloat3.addListener(new sf8(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(m93Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new sf8(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        ag8Var.V = animatorSet4;
        animatorSet4.setDuration(332L);
        if (cn.S1() || ag8Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = cn.M(29.0f);
        } else {
            f = (yxa.p == 0 ? i / 2.0f : i) / 2.0f;
            M = cn.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) View.TRANSLATION_X, i3 - cn.M(29.0f), f - M), ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) View.TRANSLATION_Y, i6 - cn.M(29.0f), ag8Var.P), ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(m93.g);
        animatorSet4.start();
    }
}
