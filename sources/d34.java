// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d34 extends nsc {
    public final /* synthetic */ o54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d34(o54 o54Var, Context context) {
        super(context);
        this.x0 = o54Var;
    }

    @Override // nsc, android.view.ViewGroup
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

    @Override // nsc
    public final void x(int i, boolean z) {
        o54 o54Var = this.x0;
        t34 t34Var = o54Var.J;
        o54Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                o54Var.i0.D0(0);
                return;
            } else {
                o54Var.E0.D0(1);
                return;
            }
        }
        o54Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t34Var, (Property<t34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(f73.h);
        ofFloat.start();
        o54Var.F(1, 0);
        if (t34Var != null) {
            t34Var.j(0, true);
        }
    }
}
