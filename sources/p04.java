// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p04 extends emc {
    public final /* synthetic */ a34 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p04(a34 a34Var, Context context) {
        super(context);
        this.x0 = a34Var;
    }

    @Override // emc, android.view.ViewGroup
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

    @Override // emc
    public final void x(int i, boolean z) {
        a34 a34Var = this.x0;
        f14 f14Var = a34Var.J;
        a34Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                a34Var.i0.B0(0);
                return;
            } else {
                a34Var.E0.B0(1);
                return;
            }
        }
        a34Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f14Var, (Property<f14, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(v43.h);
        ofFloat.start();
        a34Var.E(1, 0);
        if (f14Var != null) {
            f14Var.j(0, true);
        }
    }
}
