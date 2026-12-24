package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        photoViewer.P0.setAlpha(j38.d4);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.H0(xVar.b.intValue());
        }
        cu8 cu8Var = xVar.a;
        if (cu8Var != null) {
            cu8Var.e();
        }
    }
}
