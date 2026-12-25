package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        vs8 vs8Var = photoViewer.Z4;
        photoViewer.s6 = null;
        photoViewer.T0.setVisibility(8);
        photoViewer.W0.setVisibility(8);
        photoViewer.r0.setVisibility(8);
        photoViewer.i1.setVisibility(8);
        photoViewer.j1.setVisibility(8);
        photoViewer.k1.setVisibility(8);
        photoViewer.s1.setVisibility(8);
        photoViewer.s1.setAlpha(0.0f);
        photoViewer.s1.setTranslationY(-cn.M(10.0f));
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
            photoViewer.G1.b(m, photoViewer.E4.Y, photoViewer.g2 != 1, false, photoViewer.H1, photoViewer.v1 ? (xyc) photoViewer.F2 : null, vs8Var.c);
            photoViewer.G1.a();
            int p = photoViewer.E4.p();
            int n = photoViewer.E4.n();
            d17 d17Var = vs8Var.c;
            if (d17Var != null) {
                int i2 = d17Var.k;
                if (i2 == 90 || i2 == 270) {
                    n = p;
                    p = n;
                }
                p = (int) (p * d17Var.e);
                n = (int) (n * d17Var.f);
            }
            float f = p;
            float f2 = n;
            float min = Math.min(photoViewer.i0(photoViewer.w4) / f, photoViewer.g0() / f2);
            float min2 = Math.min(photoViewer.i0(1) / f, photoViewer.f0(1, false) / f2);
            if (photoViewer.g2 == 1) {
                float min3 = Math.min(photoViewer.i0(1), photoViewer.f0(1, false));
                min2 = Math.max(min3 / f, min3 / f2);
            }
            photoViewer.g6 = min2 / min;
            Rect rect = photoViewer.w2;
            photoViewer.e6 = (rect.left / 2) - (rect.right / 2);
            photoViewer.f6 = (-cn.M(56.0f)) + (!photoViewer.s ? cn.m / 2 : 0);
            photoViewer.p6 = System.currentTimeMillis();
            photoViewer.T6 = true;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        photoViewer.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.Y0, (Property<ue2, Float>) View.TRANSLATION_Y, cn.M(48.0f), 0.0f), ObjectAnimator.ofFloat(photoViewer, up.g, 0.0f, 1.0f), ObjectAnimator.ofFloat(photoViewer.G1, (Property<fo8, Float>) View.ALPHA, 0.0f, 1.0f));
        photoViewer.r6.setDuration(200L);
        photoViewer.r6.addListener(new a58(this, (byte) 15));
        photoViewer.r6.start();
    }
}
