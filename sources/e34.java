// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e34 extends psc {
    public final /* synthetic */ p54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e34(p54 p54Var, Context context) {
        super(context);
        this.x0 = p54Var;
    }

    @Override // psc, android.view.ViewGroup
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

    @Override // psc
    public final void x(int i, boolean z) {
        p54 p54Var = this.x0;
        u34 u34Var = p54Var.J;
        p54Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                p54Var.i0.D0(0);
                return;
            } else {
                p54Var.E0.D0(1);
                return;
            }
        }
        p54Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u34Var, (Property<u34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(f73.h);
        ofFloat.start();
        p54Var.F(1, 0);
        if (u34Var != null) {
            u34Var.j(0, true);
        }
    }
}
