package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    /* JADX WARN: Multi-variable type inference failed */
    public r(s sVar, int i) {
        this.b = sVar;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.b.b.u8) {
            PhotoViewer photoViewer = this.b.b;
            if (photoViewer.v1) {
                photoViewer.Q2();
            }
        }
        if (this.a == 3) {
            PhotoViewer photoViewer2 = this.b.b;
            photoViewer2.Q1(false, true, true, photoViewer2.R4);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        PhotoViewer photoViewer = this.b.b;
        photoViewer.T0.setVisibility(0);
        if (photoViewer.U2()) {
            photoViewer.r0.setVisibility(0);
        } else {
            photoViewer.W0.setVisibility(0);
        }
        photoViewer.J.setVisibility(0);
        if (photoViewer.m2) {
            ut8 ut8Var = photoViewer.U1;
            ut8Var.setVisibility(ut8Var.getTag() != null ? 0 : 4);
        }
        if (photoViewer.h2 || photoViewer.i2) {
            return;
        }
        int i = photoViewer.g2;
        if ((i == 0 || i == 4 || ((i == 2 || i == 5) && photoViewer.j7.size() > 1)) && !photoViewer.i4) {
            photoViewer.R0.setVisibility(0);
            photoViewer.S0.setVisibility(0);
            photoViewer.E2();
        }
    }
}
