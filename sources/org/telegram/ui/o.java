package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(p pVar, int i) {
        this.b = pVar;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.b.b.y8) {
            PhotoViewer photoViewer = this.b.b;
            if (photoViewer.v1) {
                photoViewer.R2();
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
        if (photoViewer.V2()) {
            photoViewer.r0.setVisibility(0);
        } else {
            photoViewer.W0.setVisibility(0);
        }
        photoViewer.J.setVisibility(0);
        if (photoViewer.m2) {
            ym8 ym8Var = photoViewer.U1;
            ym8Var.setVisibility(ym8Var.getTag() != null ? 0 : 4);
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
