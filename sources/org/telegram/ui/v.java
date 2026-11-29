package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClippingImageView[] a;
    public final /* synthetic */ ViewGroup.LayoutParams b;
    public final /* synthetic */ float c;
    public final /* synthetic */ pf8 d;
    public final /* synthetic */ float e;
    public final /* synthetic */ of8 f;
    public final /* synthetic */ List h;
    public final /* synthetic */ Integer n;
    public final /* synthetic */ PhotoViewer r;

    public v(PhotoViewer photoViewer, ClippingImageView[] clippingImageViewArr, ViewGroup.LayoutParams layoutParams, float f, pf8 pf8Var, float f2, of8 of8Var, List list, Integer num) {
        this.r = photoViewer;
        this.a = clippingImageViewArr;
        this.b = layoutParams;
        this.c = f;
        this.d = pf8Var;
        this.e = f2;
        this.f = of8Var;
        this.h = list;
        this.n = num;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        float c;
        float f;
        float f2;
        boolean z;
        PhotoViewer photoViewer = this.r;
        Rect rect = photoViewer.t2;
        PhotoViewer.BackgroundDrawable backgroundDrawable = photoViewer.M0;
        float[][] fArr = photoViewer.j4;
        ClippingImageView[] clippingImageViewArr = this.a;
        if (clippingImageViewArr.length > 1) {
            clippingImageViewArr[1].setAlpha(1.0f);
            ClippingImageView clippingImageView = clippingImageViewArr[1];
            Drawable[] drawableArr = PhotoViewer.e9;
            clippingImageView.setAdditionalTranslationX(-rect.left);
        }
        ClippingImageView clippingImageView2 = clippingImageViewArr[0];
        float translationX = clippingImageView2.getTranslationX();
        Drawable[] drawableArr2 = PhotoViewer.e9;
        clippingImageView2.setTranslationX(translationX + rect.left);
        photoViewer.h0.getViewTreeObserver().removeOnPreDrawListener(this);
        int i = photoViewer.d2;
        byte b = 11;
        ViewGroup.LayoutParams layoutParams = this.b;
        if (i == 1) {
            float f3 = !photoViewer.s ? hm.m : 0;
            float measuredHeight = (photoViewer.D1.getMeasuredHeight() - hm.L(64.0f)) - f3;
            float min = Math.min(photoViewer.D1.getMeasuredWidth(), measuredHeight) - (hm.L(16.0f) << 1);
            float measuredWidth = photoViewer.D1.getMeasuredWidth() / 2.0f;
            float f4 = (measuredHeight / 2.0f) + f3;
            float f5 = min / 2.0f;
            float f6 = f4 - f5;
            float f7 = (f4 + f5) - f6;
            f = Math.max(((measuredWidth + f5) - (measuredWidth - f5)) / layoutParams.width, f7 / layoutParams.height);
            c = ((f7 - (layoutParams.height * f)) / 2.0f) + f6;
            int measuredWidth2 = photoViewer.h0.getMeasuredWidth();
            f2 = b10.c(layoutParams.width, f, (measuredWidth2 - r15) - rect.right, 2.0f) + rect.left;
        } else {
            float measuredWidth3 = photoViewer.h0.getMeasuredWidth() / layoutParams.width;
            Point point = hm.q;
            float min2 = Math.min(measuredWidth3, (point.y + (!photoViewer.s ? hm.m : 0)) / layoutParams.height);
            if (photoViewer.d2 == 11) {
                min2 = photoViewer.z1(true) * min2;
            }
            c = b10.c(layoutParams.height, min2, point.y + (!photoViewer.s ? hm.m : 0), 2.0f);
            float c2 = b10.c(layoutParams.width, min2, photoViewer.h0.getMeasuredWidth(), 2.0f);
            photoViewer.a6 = 0.0f;
            photoViewer.e6 = 0.0f;
            f = min2;
            f2 = c2;
        }
        pf8 pf8Var = this.d;
        int abs = (int) Math.abs(this.c - pf8Var.a.L0);
        float f8 = pf8Var.a.M0;
        float f9 = this.e;
        int abs2 = (int) Math.abs(f9 - f8);
        if (pf8Var.a.S0) {
            abs = 0;
        }
        int[] iArr = new int[2];
        int i2 = 2;
        pf8Var.d.getLocationInWindow(iArr);
        float f10 = pf8Var.c + f9;
        int i3 = (int) ((iArr[1] - f10) + pf8Var.j);
        if (i3 < 0) {
            i3 = 0;
        }
        int height = (int) (((f10 + layoutParams.height) - (pf8Var.d.getHeight() + r10)) + pf8Var.i);
        if (height < 0) {
            height = 0;
        }
        int max = Math.max(i3, abs2);
        int max2 = Math.max(height, abs2);
        fArr[0][0] = photoViewer.i0.getScaleX();
        fArr[0][1] = photoViewer.i0.getScaleY();
        fArr[0][2] = photoViewer.i0.getTranslationX();
        fArr[0][3] = photoViewer.i0.getTranslationY();
        float[] fArr2 = fArr[0];
        float f11 = abs;
        float f12 = pf8Var.k;
        fArr2[4] = f11 * f12;
        fArr2[5] = max * f12;
        char c3 = 6;
        fArr2[6] = max2 * f12;
        int[] radius = photoViewer.i0.getRadius();
        int i4 = 0;
        while (i4 < 4) {
            char c4 = c3;
            fArr[0][i4 + 7] = radius != null ? radius[i4] : 0.0f;
            i4++;
            c3 = c4;
        }
        char c5 = c3;
        float[] fArr3 = fArr[0];
        float f13 = pf8Var.k;
        fArr3[11] = abs2 * f13;
        byte b2 = 12;
        fArr3[12] = f11 * f13;
        float[] fArr4 = fArr[1];
        fArr4[0] = f;
        fArr4[1] = f;
        fArr4[2] = f2;
        fArr4[3] = c;
        fArr4[4] = 0.0f;
        fArr4[5] = 0.0f;
        fArr4[c5] = 0.0f;
        fArr4[7] = 0.0f;
        byte b3 = 8;
        fArr4[8] = 0.0f;
        fArr4[9] = 0.0f;
        fArr4[10] = 0.0f;
        fArr4[11] = 0.0f;
        fArr4[12] = 0.0f;
        for (ClippingImageView clippingImageView3 : clippingImageViewArr) {
            clippingImageView3.setAnimationProgress(0.0f);
        }
        backgroundDrawable.setAlpha(0);
        photoViewer.f0.setAlpha(0.0f);
        photoViewer.k0.setAlpha(0.0f);
        hr7 hr7Var = new hr7(this, clippingImageViewArr, this.h, this.n, this.f, (byte) 7);
        photoViewer.o4 = hr7Var;
        if (photoViewer.m2) {
            hr7Var.run();
            photoViewer.o4 = null;
            photoViewer.f0.setAlpha(1.0f);
            backgroundDrawable.setAlpha(op7.d4);
            for (ClippingImageView clippingImageView4 : clippingImageViewArr) {
                clippingImageView4.setAnimationProgress(1.0f);
            }
            if (photoViewer.d2 == 1) {
                photoViewer.D1.setAlpha(1.0f);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList((photoViewer.d2 != 1 ? 2 : 3) + clippingImageViewArr.length + (clippingImageViewArr.length > 1 ? 1 : 0));
            int i5 = 0;
            while (i5 < clippingImageViewArr.length) {
                float[] fArr5 = new float[i2];
                // fill-array-data instruction
                fArr5[0] = 0.0f;
                fArr5[1] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(clippingImageViewArr[i5], to.f, fArr5);
                if (i5 == 0) {
                    ofFloat.addUpdateListener(new fx7(this, b3));
                }
                arrayList.add(ofFloat);
                i5++;
                i2 = 2;
            }
            if (clippingImageViewArr.length > 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.i0, (Property<ClippingImageView, Float>) View.ALPHA, 0.0f, 1.0f));
            }
            arrayList.add(ObjectAnimator.ofInt(backgroundDrawable, to.d, 0, op7.d4));
            kf8 kf8Var = photoViewer.f0;
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kf8Var, (Property<kf8, Float>) property, 0.0f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(photoViewer.k0, (Property<View, Float>) property, 0.0f, 1.0f));
            if (photoViewer.d2 == 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.D1, (Property<ta8, Float>) property, 0.0f, 1.0f));
            }
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new t88(this, b));
            photoViewer.f0.setLayerType(2, null);
            photoViewer.H1(false);
            photoViewer.n4 = System.currentTimeMillis();
            hm.c3(new h78(this, animatorSet, b2));
        }
        backgroundDrawable.d = new h78(this, pf8Var, (byte) 13);
        zv1 zv1Var = photoViewer.k4;
        if (zv1Var == null || zv1Var.getFragmentView() == null) {
            return true;
        }
        zv1 zv1Var2 = photoViewer.k4;
        zv1Var2.i6();
        UndoView undoView = zv1Var2.N3;
        if (undoView != null) {
            z = true;
            undoView.d(1, false);
        } else {
            z = true;
        }
        photoViewer.k4.getFragmentView().invalidate();
        return z;
    }
}
