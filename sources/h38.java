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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h38 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uj5 c;
    public final /* synthetic */ o38 d;

    public h38(o38 o38Var, int i, int i2, uj5 uj5Var) {
        this.d = o38Var;
        this.a = i;
        this.b = i2;
        this.c = uj5Var;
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
        o38 o38Var = this.d;
        b6 b6Var2 = o38Var.e;
        ArrayList arrayList = o38Var.a0;
        int[] iArr2 = o38Var.i0;
        u69 u69Var = o38Var.N;
        o38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (o38Var.Q || !o38Var.isAttachedToWindow()) {
            return;
        }
        o38Var.setAlpha(1.0f);
        byte b = 0;
        u69Var.getAnimatedDrawable().I(0, false, false);
        u69Var.getAnimatedDrawable().K(37);
        u69Var.d();
        o38Var.o(true);
        gl.e3(new gg7(this, (byte) 23), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        o38Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = gl.q;
        int i = point.x;
        int i2 = point.y + gl.m;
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
            k38 k38Var = new k38();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            k38Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - gl.M(40.0f);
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
            k38Var.a = animatorSet3;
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
            k38Var.a.addListener(new gd5((Object) animatorSet, (byte) 26));
            k38Var.a.setDuration(i12 == -1 ? 232L : 200L);
            k38Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(k38Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(o38Var.w, (Property<rt, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f38
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                o38 o38Var2 = h38.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = o38Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    k38 k38Var2 = (k38) arrayList3.get(i13);
                    if (k38Var2.b <= animatedFraction) {
                        k38Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        q53 q53Var = q53.h;
        animatorSet2.setInterpolator(q53Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(o38Var.b0, 1.0f);
        ofFloat3.addUpdateListener(new vs7(this, (byte) 4));
        ofFloat3.addListener(new g38(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(q53Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new g38(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        o38Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (gl.P1() || o38Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = gl.M(29.0f);
        } else {
            f = (vja.q == 0 ? i / 2.0f : i) / 2.0f;
            M = gl.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) View.TRANSLATION_X, i3 - gl.M(29.0f), f - M), ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) View.TRANSLATION_Y, i6 - gl.M(29.0f), o38Var.M), ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(q53.g);
        animatorSet4.start();
    }
}
