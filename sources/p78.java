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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p78 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uj5 c;
    public final /* synthetic */ w78 d;

    public p78(w78 w78Var, int i, int i2, uj5 uj5Var) {
        this.d = w78Var;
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
        w78 w78Var = this.d;
        b6 b6Var2 = w78Var.e;
        ArrayList arrayList = w78Var.a0;
        int[] iArr2 = w78Var.i0;
        jb9 jb9Var = w78Var.N;
        w78Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (w78Var.Q || !w78Var.isAttachedToWindow()) {
            return;
        }
        w78Var.setAlpha(1.0f);
        byte b = 0;
        jb9Var.getAnimatedDrawable().J(0, false, false);
        jb9Var.getAnimatedDrawable().L(37);
        jb9Var.d();
        w78Var.o(true);
        bm.g3(new j28(this, (byte) 5), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        w78Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = bm.q;
        int i = point.x;
        int i2 = point.y + bm.m;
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
            s78 s78Var = new s78();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
            s78Var.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - bm.M(40.0f);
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
            s78Var.a = animatorSet3;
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
            s78Var.a.addListener(new e48(animatorSet, (byte) 3));
            s78Var.a.setDuration(i12 == -1 ? 232L : 200L);
            s78Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(s78Var);
            i12++;
            b6Var2 = b6Var;
            iArr2 = iArr;
            max = d;
            i10 = 1;
        }
        final double d2 = max;
        arrayList2.add(ObjectAnimator.ofFloat(w78Var.w, (Property<p7a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList2.add(ofFloat2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n78
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w78 w78Var2 = p78.this.d;
                double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = w78Var2.a0;
                    if (i13 >= arrayList3.size()) {
                        return;
                    }
                    s78 s78Var2 = (s78) arrayList3.get(i13);
                    if (s78Var2.b <= animatedFraction) {
                        s78Var2.a.start();
                        arrayList3.remove(i13);
                        i13--;
                    }
                    i13++;
                }
            }
        });
        f73 f73Var = f73.h;
        animatorSet2.setInterpolator(f73Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(w78Var.b0, 1.0f);
        ofFloat3.addUpdateListener(new vf6(this, (byte) 11));
        ofFloat3.addListener(new o78(this, b));
        ofFloat3.setDuration(420L);
        ofFloat3.setInterpolator(f73Var);
        arrayList2.add(ofFloat3);
        animatorSet2.playTogether(arrayList2);
        animatorSet2.addListener(new o78(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        w78Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (bm.R1() || w78Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i / 2.0f;
            M = bm.M(29.0f);
        } else {
            f = (joa.q == 0 ? i / 2.0f : i) / 2.0f;
            M = bm.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) View.TRANSLATION_X, i3 - bm.M(29.0f), f - M), ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) View.TRANSLATION_Y, i6 - bm.M(29.0f), w78Var.M), ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(jb9Var, (Property<jb9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(f73.g);
        animatorSet4.start();
    }
}
