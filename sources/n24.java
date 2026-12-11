// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n24 extends mqc {
    public final /* synthetic */ y44 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n24(y44 y44Var, Context context) {
        super(context);
        this.x0 = y44Var;
    }

    @Override // mqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.x0.f) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // mqc
    public final void x(int i, boolean z) {
        y44 y44Var = this.x0;
        d34 d34Var = y44Var.J;
        y44Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                y44Var.i0.C0(0);
                return;
            } else {
                y44Var.E0.C0(1);
                return;
            }
        }
        y44Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d34Var, (Property<d34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(r63.h);
        ofFloat.start();
        y44Var.E(1, 0);
        if (d34Var != null) {
            d34Var.j(0, true);
        }
    }
}
