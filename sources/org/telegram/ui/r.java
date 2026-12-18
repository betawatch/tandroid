package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                photoViewer.P2();
            }
        }
        if (this.a == 3) {
            PhotoViewer photoViewer2 = this.b.b;
            photoViewer2.P1(false, true, true, photoViewer2.R4);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        PhotoViewer photoViewer = this.b.b;
        photoViewer.T0.setVisibility(0);
        if (photoViewer.T2()) {
            photoViewer.r0.setVisibility(0);
        } else {
            photoViewer.W0.setVisibility(0);
        }
        photoViewer.J.setVisibility(0);
        if (photoViewer.m2) {
            hs8 hs8Var = photoViewer.U1;
            hs8Var.setVisibility(hs8Var.getTag() != null ? 0 : 4);
        }
        if (photoViewer.h2 || photoViewer.i2) {
            return;
        }
        int i = photoViewer.g2;
        if ((i == 0 || i == 4 || ((i == 2 || i == 5) && photoViewer.j7.size() > 1)) && !photoViewer.i4) {
            photoViewer.R0.setVisibility(0);
            photoViewer.S0.setVisibility(0);
            photoViewer.D2();
        }
    }
}
