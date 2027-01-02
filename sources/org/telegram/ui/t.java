package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        photoViewer.I0();
        photoViewer.P0.setAlpha(jq7.d4);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.H0(uVar.b.intValue());
        }
        qf8 qf8Var = uVar.a;
        if (qf8Var != null) {
            qf8Var.e();
        }
    }
}
