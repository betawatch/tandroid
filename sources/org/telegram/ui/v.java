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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClippingImageView[] a;
    public final /* synthetic */ ViewGroup.LayoutParams b;
    public final /* synthetic */ float c;
    public final /* synthetic */ dt8 d;
    public final /* synthetic */ float e;
    public final /* synthetic */ ct8 f;
    public final /* synthetic */ List h;
    public final /* synthetic */ Integer n;
    public final /* synthetic */ PhotoViewer r;

    public v(PhotoViewer photoViewer, ClippingImageView[] clippingImageViewArr, ViewGroup.LayoutParams layoutParams, float f, dt8 dt8Var, float f2, ct8 ct8Var, List list, Integer num) {
        this.r = photoViewer;
        this.a = clippingImageViewArr;
        this.b = layoutParams;
        this.c = f;
        this.d = dt8Var;
        this.e = f2;
        this.f = ct8Var;
        this.h = list;
        this.n = num;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        float c;
        float f;
        float f2;
        boolean z;
        byte b;
        PhotoViewer photoViewer = this.r;
        Rect rect = photoViewer.w2;
        PhotoViewer.BackgroundDrawable backgroundDrawable = photoViewer.P0;
        float[][] fArr = photoViewer.m4;
        ClippingImageView[] clippingImageViewArr = this.a;
        if (clippingImageViewArr.length > 1) {
            clippingImageViewArr[1].setAlpha(1.0f);
            ClippingImageView clippingImageView = clippingImageViewArr[1];
            Drawable[] drawableArr = PhotoViewer.i9;
            clippingImageView.setAdditionalTranslationX(-rect.left);
        }
        ClippingImageView clippingImageView2 = clippingImageViewArr[0];
        float translationX = clippingImageView2.getTranslationX();
        Drawable[] drawableArr2 = PhotoViewer.i9;
        clippingImageView2.setTranslationX(translationX + rect.left);
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        int i = photoViewer.g2;
        ViewGroup.LayoutParams layoutParams = this.b;
        if (i == 1) {
            float f3 = !photoViewer.s ? cn.m : 0;
            float measuredHeight = (photoViewer.G1.getMeasuredHeight() - cn.M(64.0f)) - f3;
            float min = Math.min(photoViewer.G1.getMeasuredWidth(), measuredHeight) - (cn.M(16.0f) << 1);
            float measuredWidth = photoViewer.G1.getMeasuredWidth() / 2.0f;
            float f4 = (measuredHeight / 2.0f) + f3;
            float f5 = min / 2.0f;
            float f6 = f4 - f5;
            float f7 = (f4 + f5) - f6;
            f = Math.max(((measuredWidth + f5) - (measuredWidth - f5)) / layoutParams.width, f7 / layoutParams.height);
            c = ((f7 - (layoutParams.height * f)) / 2.0f) + f6;
            int measuredWidth2 = photoViewer.k0.getMeasuredWidth();
            f2 = y50.c(layoutParams.width, f, (measuredWidth2 - r15) - rect.right, 2.0f) + rect.left;
        } else {
            float measuredWidth3 = photoViewer.k0.getMeasuredWidth() / layoutParams.width;
            Point point = cn.q;
            float min2 = Math.min(measuredWidth3, (point.y + (!photoViewer.s ? cn.m : 0)) / layoutParams.height);
            if (photoViewer.g2 == 11) {
                min2 = photoViewer.A1(true) * min2;
            }
            c = y50.c(layoutParams.height, min2, point.y + (!photoViewer.s ? cn.m : 0), 2.0f);
            float c2 = y50.c(layoutParams.width, min2, photoViewer.k0.getMeasuredWidth(), 2.0f);
            photoViewer.d6 = 0.0f;
            photoViewer.h6 = 0.0f;
            f = min2;
            f2 = c2;
        }
        dt8 dt8Var = this.d;
        int abs = (int) Math.abs(this.c - dt8Var.a.O0);
        float f8 = dt8Var.a.P0;
        float f9 = this.e;
        int abs2 = (int) Math.abs(f9 - f8);
        if (dt8Var.a.V0) {
            abs = 0;
        }
        int[] iArr = new int[2];
        int i2 = 2;
        dt8Var.d.getLocationInWindow(iArr);
        float f10 = dt8Var.c + f9;
        int i3 = (int) ((iArr[1] - f10) + dt8Var.j);
        if (i3 < 0) {
            i3 = 0;
        }
        int height = (int) (((f10 + layoutParams.height) - (dt8Var.d.getHeight() + r10)) + dt8Var.i);
        if (height < 0) {
            height = 0;
        }
        int max = Math.max(i3, abs2);
        int max2 = Math.max(height, abs2);
        fArr[0][0] = photoViewer.l0.getScaleX();
        fArr[0][1] = photoViewer.l0.getScaleY();
        fArr[0][2] = photoViewer.l0.getTranslationX();
        fArr[0][3] = photoViewer.l0.getTranslationY();
        float[] fArr2 = fArr[0];
        float f11 = abs;
        float f12 = dt8Var.k;
        fArr2[4] = f11 * f12;
        fArr2[5] = max * f12;
        float f13 = max2 * f12;
        char c3 = 6;
        fArr2[6] = f13;
        int[] radius = photoViewer.l0.getRadius();
        int i4 = 0;
        while (i4 < 4) {
            char c4 = c3;
            fArr[0][i4 + 7] = radius != null ? radius[i4] : 0.0f;
            i4++;
            c3 = c4;
        }
        float[] fArr3 = fArr[0];
        float f14 = dt8Var.k;
        fArr3[11] = abs2 * f14;
        float f15 = f11 * f14;
        byte b2 = 12;
        fArr3[12] = f15;
        float[] fArr4 = fArr[1];
        fArr4[0] = f;
        fArr4[1] = f;
        fArr4[2] = f2;
        fArr4[3] = c;
        fArr4[4] = 0.0f;
        fArr4[5] = 0.0f;
        fArr4[c3] = 0.0f;
        fArr4[7] = 0.0f;
        fArr4[8] = 0.0f;
        fArr4[9] = 0.0f;
        fArr4[10] = 0.0f;
        fArr4[11] = 0.0f;
        fArr4[12] = 0.0f;
        for (ClippingImageView clippingImageView3 : clippingImageViewArr) {
            clippingImageView3.setAnimationProgress(0.0f);
        }
        backgroundDrawable.setAlpha(0);
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.n0.setAlpha(0.0f);
        fz7 fz7Var = new fz7((Object) this, (Object) clippingImageViewArr, (Object) this.h, (Object) this.n, (Object) this.f, (byte) 8);
        photoViewer.r4 = fz7Var;
        if (photoViewer.p2) {
            fz7Var.run();
            photoViewer.r4 = null;
            photoViewer.i0.setAlpha(1.0f);
            backgroundDrawable.setAlpha(v28.d4);
            for (ClippingImageView clippingImageView4 : clippingImageViewArr) {
                clippingImageView4.setAnimationProgress(1.0f);
            }
            if (photoViewer.g2 == 1) {
                photoViewer.G1.setAlpha(1.0f);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList((photoViewer.g2 != 1 ? 2 : 3) + clippingImageViewArr.length + (clippingImageViewArr.length > 1 ? 1 : 0));
            int i5 = 0;
            while (true) {
                b = 20;
                if (i5 >= clippingImageViewArr.length) {
                    break;
                }
                float[] fArr5 = new float[i2];
                // fill-array-data instruction
                fArr5[0] = 0.0f;
                fArr5[1] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(clippingImageViewArr[i5], up.f, fArr5);
                if (i5 == 0) {
                    ofFloat.addUpdateListener(new qg6(this, b));
                }
                arrayList.add(ofFloat);
                i5++;
                i2 = 2;
            }
            if (clippingImageViewArr.length > 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.l0, (Property<ClippingImageView, Float>) View.ALPHA, 0.0f, 1.0f));
            }
            arrayList.add(ObjectAnimator.ofInt(backgroundDrawable, up.d, 0, v28.d4));
            ys8 ys8Var = photoViewer.i0;
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ys8Var, (Property<ys8, Float>) property, 0.0f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(photoViewer.n0, (Property<View, Float>) property, 0.0f, 1.0f));
            if (photoViewer.g2 == 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.G1, (Property<fo8, Float>) property, 0.0f, 1.0f));
            }
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new a58(this, b));
            photoViewer.i0.setLayerType(2, null);
            photoViewer.I1(false);
            photoViewer.q4 = System.currentTimeMillis();
            cn.g3(new vk8(this, animatorSet, b2));
        }
        backgroundDrawable.d = new vk8(this, dt8Var, (byte) 13);
        wx1 wx1Var = photoViewer.n4;
        if (wx1Var == null || wx1Var.getFragmentView() == null) {
            return true;
        }
        wx1 wx1Var2 = photoViewer.n4;
        wx1Var2.o6();
        UndoView undoView = wx1Var2.R3;
        if (undoView != null) {
            z = true;
            undoView.d(1, false);
        } else {
            z = true;
        }
        photoViewer.n4.getFragmentView().invalidate();
        return z;
    }
}
