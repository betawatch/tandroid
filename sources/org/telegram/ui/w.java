package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w extends AnimatorListenerAdapter {
    public final /* synthetic */ x a;

    public w(x xVar) {
        this.a = xVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        x xVar = this.a;
        PhotoViewer photoViewer = xVar.c;
        photoViewer.p4 = (byte) 0;
        photoViewer.I0();
        photoViewer.P0.setAlpha(e38.d4);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.H0(xVar.b.intValue());
        }
        yt8 yt8Var = xVar.a;
        if (yt8Var != null) {
            yt8Var.e();
        }
    }
}
