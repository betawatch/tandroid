package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    /* JADX WARN: Multi-variable type inference failed */
    public t(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        PhotoViewer photoViewer = this.b;
        rs8 rs8Var = photoViewer.Z4;
        photoViewer.s6 = null;
        photoViewer.T0.setVisibility(8);
        photoViewer.W0.setVisibility(8);
        photoViewer.r0.setVisibility(8);
        photoViewer.i1.setVisibility(8);
        photoViewer.j1.setVisibility(8);
        photoViewer.k1.setVisibility(8);
        photoViewer.s1.setVisibility(8);
        photoViewer.s1.setAlpha(0.0f);
        photoViewer.s1.setTranslationY(-an.M(10.0f));
        photoViewer.S0.setRotationX(0.0f);
        photoViewer.s1.setEnabled(false);
        photoViewer.O = false;
        if (photoViewer.m2) {
            photoViewer.U1.setVisibility(4);
        }
        int i = photoViewer.g2;
        if (i == 0 || i == 4 || ((i == 2 || i == 5) && photoViewer.j7.size() > 1)) {
            photoViewer.R0.setVisibility(8);
            photoViewer.S0.setVisibility(8);
            photoViewer.E2();
        }
        if (photoViewer.g2 == 11) {
            photoViewer.k6 = photoViewer.a6;
            photoViewer.j6 = photoViewer.Z5;
            photoViewer.l6 = photoViewer.c6;
            photoViewer.m6 = photoViewer.d6;
            photoViewer.h6 = 0.0f;
        }
        Bitmap m = photoViewer.E4.m();
        if (m != null || photoViewer.v1) {
            photoViewer.G1.b(m, photoViewer.E4.Y, photoViewer.g2 != 1, false, photoViewer.H1, photoViewer.v1 ? (zhe) photoViewer.F2 : null, rs8Var.c);
            photoViewer.G1.a();
            int p = photoViewer.E4.p();
            int n = photoViewer.E4.n();
            x07 x07Var = rs8Var.c;
            if (x07Var != null) {
                int i2 = x07Var.k;
                if (i2 == 90 || i2 == 270) {
                    n = p;
                    p = n;
                }
                p = (int) (p * x07Var.e);
                n = (int) (n * x07Var.f);
            }
            float f = p;
            float f2 = n;
            float min = Math.min(photoViewer.j0(photoViewer.w4) / f, photoViewer.h0() / f2);
            float min2 = Math.min(photoViewer.j0(1) / f, photoViewer.g0(1, false) / f2);
            if (photoViewer.g2 == 1) {
                float min3 = Math.min(photoViewer.j0(1), photoViewer.g0(1, false));
                min2 = Math.max(min3 / f, min3 / f2);
            }
            photoViewer.g6 = min2 / min;
            Rect rect = photoViewer.w2;
            photoViewer.e6 = (rect.left / 2) - (rect.right / 2);
            photoViewer.f6 = (-an.M(56.0f)) + (!photoViewer.s ? an.m / 2 : 0);
            photoViewer.p6 = System.currentTimeMillis();
            photoViewer.T6 = true;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        photoViewer.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.Y0, (Property<me2, Float>) View.TRANSLATION_Y, an.M(48.0f), 0.0f), ObjectAnimator.ofFloat(photoViewer, sp.g, 0.0f, 1.0f), ObjectAnimator.ofFloat(photoViewer.G1, (Property<bo8, Float>) View.ALPHA, 0.0f, 1.0f));
        photoViewer.r6.setDuration(200L);
        photoViewer.r6.addListener(new v48(this, (byte) 15));
        photoViewer.r6.start();
    }
}
