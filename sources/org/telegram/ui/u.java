package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ qf8 a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ PhotoViewer c;

    public u(PhotoViewer photoViewer, qf8 qf8Var, Integer num) {
        this.c = photoViewer;
        this.a = qf8Var;
        this.b = num;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        PhotoViewer photoViewer = this.c;
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        photoViewer.J.setTranslationY(-pm.M(32.0f));
        ViewPropertyAnimator duration = photoViewer.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L);
        q33 q33Var = q33.f;
        duration.setInterpolator(q33Var).start();
        photoViewer.R0.setTranslationY(-pm.M(32.0f));
        photoViewer.R0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
        photoViewer.S0.setTranslationY(-pm.M(32.0f));
        photoViewer.S0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
        photoViewer.T0.setTranslationY(pm.M(32.0f));
        photoViewer.T0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
        photoViewer.W0.setTranslationY(pm.M(32.0f));
        photoViewer.W0.setAlpha(0.0f);
        photoViewer.W0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
        photoViewer.v3.setTranslationY(pm.M(32.0f));
        photoViewer.v3.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.P0.setAlpha(0);
        photoViewer.p4 = (byte) 4;
        photoViewer.i0.invalidate();
        AnimatorSet animatorSet = new AnimatorSet();
        up0 up0Var = photoViewer.T0;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(up0Var, (Property<up0, Float>) View.TRANSLATION_Y, up0Var.getTranslationY(), 0.0f).setDuration(220L);
        duration2.setInterpolator(q33Var);
        up0 up0Var2 = photoViewer.T0;
        Property property = View.ALPHA;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(up0Var2, (Property<up0, Float>) property, 1.0f).setDuration(220L);
        duration3.setInterpolator(q33Var);
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.i0, (Property<mf8, Float>) property, 0.0f, 1.0f).setDuration(220L), ObjectAnimator.ofFloat(photoViewer.n0, (Property<View, Float>) property, 0.0f, 1.0f).setDuration(220L), duration2, duration3);
        animatorSet.addListener(new t(this));
        animatorSet.start();
        return true;
    }
}
