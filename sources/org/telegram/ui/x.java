package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ yt8 a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ PhotoViewer c;

    public x(PhotoViewer photoViewer, yt8 yt8Var, Integer num) {
        this.c = photoViewer;
        this.a = yt8Var;
        this.b = num;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        PhotoViewer photoViewer = this.c;
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        photoViewer.J.setTranslationY(-an.M(32.0f));
        ViewPropertyAnimator duration = photoViewer.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L);
        d93 d93Var = d93.f;
        duration.setInterpolator(d93Var).start();
        photoViewer.R0.setTranslationY(-an.M(32.0f));
        photoViewer.R0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
        photoViewer.S0.setTranslationY(-an.M(32.0f));
        photoViewer.S0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
        photoViewer.T0.setTranslationY(an.M(32.0f));
        photoViewer.T0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
        photoViewer.W0.setTranslationY(an.M(32.0f));
        photoViewer.W0.setAlpha(0.0f);
        photoViewer.W0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
        photoViewer.v3.setTranslationY(an.M(32.0f));
        photoViewer.v3.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(d93Var).start();
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.P0.setAlpha(0);
        photoViewer.p4 = (byte) 4;
        photoViewer.i0.invalidate();
        AnimatorSet animatorSet = new AnimatorSet();
        dr0 dr0Var = photoViewer.T0;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(dr0Var, (Property<dr0, Float>) View.TRANSLATION_Y, dr0Var.getTranslationY(), 0.0f).setDuration(220L);
        duration2.setInterpolator(d93Var);
        dr0 dr0Var2 = photoViewer.T0;
        Property property = View.ALPHA;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(dr0Var2, (Property<dr0, Float>) property, 1.0f).setDuration(220L);
        duration3.setInterpolator(d93Var);
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.i0, (Property<ut8, Float>) property, 0.0f, 1.0f).setDuration(220L), ObjectAnimator.ofFloat(photoViewer.n0, (Property<View, Float>) property, 0.0f, 1.0f).setDuration(220L), duration2, duration3);
        animatorSet.addListener(new w(this));
        animatorSet.start();
        return true;
    }
}
