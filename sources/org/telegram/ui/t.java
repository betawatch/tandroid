package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t extends AnimatorListenerAdapter {
    public final /* synthetic */ u a;

    public t(u uVar) {
        this.a = uVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        u uVar = this.a;
        PhotoViewer photoViewer = uVar.c;
        photoViewer.p4 = (byte) 0;
        photoViewer.H0();
        photoViewer.P0.setAlpha(ws7.d4);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.F0(uVar.b.intValue());
        }
        ki8 ki8Var = uVar.a;
        if (ki8Var != null) {
            ki8Var.e();
        }
    }
}
