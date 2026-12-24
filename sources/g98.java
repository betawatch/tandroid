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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g98 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ek5 c;
    public final /* synthetic */ n98 d;

    public g98(n98 n98Var, int i, int i2, ek5 ek5Var) {
        this.d = n98Var;
        this.a = i;
        this.b = i2;
        this.c = ek5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        int M;
        b6 b6Var;
        fd9 fd9Var;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        float f4;
        ObjectAnimator objectAnimator;
        int[] iArr;
        int i;
        n98 n98Var = this.d;
        b6 b6Var2 = n98Var.e;
        ArrayList arrayList = n98Var.a0;
        int[] iArr2 = n98Var.i0;
        fd9 fd9Var2 = n98Var.N;
        n98Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (n98Var.Q || !n98Var.isAttachedToWindow()) {
            return;
        }
        n98Var.setAlpha(1.0f);
        byte b = 0;
        fd9Var2.getAnimatedDrawable().J(0, false, false);
        fd9Var2.getAnimatedDrawable().L(37);
        fd9Var2.d();
        n98Var.o(true);
        bm.h3(new a58(this, (byte) 4), 350L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        n98Var.R = animatorSet2;
        ArrayList arrayList2 = new ArrayList();
        Point point = bm.q;
        int i2 = point.x;
        int i3 = point.y + bm.m;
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
        fd9 fd9Var3 = fd9Var2;
        final double max = Math.max(Math.max(Math.max(sqrt, sqrt2), Math.sqrt(i10 + i12)), Math.sqrt(i12 + i6));
        arrayList.clear();
        int childCount = b6Var2.getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = b6Var2.getChildAt(i13);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.setAlpha(0.0f);
            j98 j98Var = new j98();
            childAt.getLocationInWindow(iArr2);
            int measuredWidth = i4 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
            int measuredHeight = i7 - ((childAt.getMeasuredHeight() / 2) + iArr2[i11]);
            int i14 = (measuredHeight * measuredHeight) + (measuredWidth * measuredWidth);
            ArrayList arrayList3 = arrayList2;
            j98Var.b = ((float) Math.sqrt(i14)) - bm.M(40.0f);
            if (i13 != -1) {
                animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                b6Var = b6Var2;
                int i15 = i11;
                float[] fArr = new float[i15];
                fArr[0] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, fArr);
                Property property2 = View.SCALE_Y;
                float[] fArr2 = new float[i15];
                fArr2[0] = 1.0f;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr2);
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = ofFloat;
                animatorArr[i15] = ofFloat2;
                animatorSet.playTogether(animatorArr);
                fd9Var = fd9Var3;
                animatorSet.setDuration(140L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                b6Var = b6Var2;
                fd9Var = fd9Var3;
                animatorSet = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            j98Var.a = animatorSet3;
            Property property3 = View.SCALE_X;
            float f5 = 0.6f;
            if (i13 == -1) {
                f3 = 1.0f;
                f2 = 0.9f;
            } else {
                f2 = 0.6f;
                f3 = 1.04f;
            }
            fd9 fd9Var4 = fd9Var;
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
            animatorSet3.playTogether(animatorArr2);
            j98Var.a.addListener(new t58(animatorSet, (byte) 3));
            j98Var.a.setDuration(i13 == -1 ? 232L : 200L);
            j98Var.a.setInterpolator(new DecelerateInterpolator());
            arrayList.add(j98Var);
            i13++;
            arrayList2 = arrayList3;
            b6Var2 = b6Var;
            iArr2 = iArr;
            fd9Var3 = fd9Var4;
            i11 = 1;
        }
        ArrayList arrayList4 = arrayList2;
        fd9 fd9Var5 = fd9Var3;
        arrayList4.add(ObjectAnimator.ofFloat(n98Var.w, (Property<k9a, Float>) View.ALPHA, 0.0f, 1.0f));
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        arrayList4.add(ofFloat6);
        ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e98
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                n98 n98Var2 = g98.this.d;
                double animatedFraction = max * valueAnimator.getAnimatedFraction();
                int i16 = 0;
                while (true) {
                    ArrayList arrayList5 = n98Var2.a0;
                    if (i16 >= arrayList5.size()) {
                        return;
                    }
                    j98 j98Var2 = (j98) arrayList5.get(i16);
                    if (j98Var2.b <= animatedFraction) {
                        j98Var2.a.start();
                        arrayList5.remove(i16);
                        i16--;
                    }
                    i16++;
                }
            }
        });
        a73 a73Var = a73.h;
        animatorSet2.setInterpolator(a73Var);
        animatorSet2.setDuration(500L);
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(n98Var.b0, 1.0f);
        ofFloat7.addUpdateListener(new hg6(this, (byte) 11));
        ofFloat7.addListener(new f98(this, b));
        ofFloat7.setDuration(420L);
        ofFloat7.setInterpolator(a73Var);
        arrayList4.add(ofFloat7);
        animatorSet2.playTogether(arrayList4);
        animatorSet2.addListener(new f98(this, (byte) 1));
        animatorSet2.start();
        AnimatorSet animatorSet4 = new AnimatorSet();
        n98Var.S = animatorSet4;
        animatorSet4.setDuration(332L);
        if (bm.S1() || n98Var.getContext().getResources().getConfiguration().orientation != 2) {
            f = i2 / 2.0f;
            M = bm.M(29.0f);
        } else {
            f = (hqa.p == 0 ? i2 / 2.0f : i2) / 2.0f;
            M = bm.M(30.0f);
        }
        animatorSet4.playTogether(ObjectAnimator.ofFloat(fd9Var5, (Property<fd9, Float>) View.TRANSLATION_X, i4 - bm.M(29.0f), f - M), ObjectAnimator.ofFloat(fd9Var5, (Property<fd9, Float>) View.TRANSLATION_Y, i7 - bm.M(29.0f), n98Var.M), ObjectAnimator.ofFloat(fd9Var5, (Property<fd9, Float>) View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(fd9Var5, (Property<fd9, Float>) View.SCALE_Y, 0.5f, 1.0f));
        animatorSet4.setInterpolator(a73.g);
        animatorSet4.start();
    }
}
