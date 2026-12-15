// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b34 extends fsc {
    public final /* synthetic */ m54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b34(m54 m54Var, Context context) {
        super(context);
        this.x0 = m54Var;
    }

    @Override // fsc, android.view.ViewGroup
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

    @Override // fsc
    public final void x(int i, boolean z) {
        m54 m54Var = this.x0;
        r34 r34Var = m54Var.J;
        m54Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                m54Var.i0.D0(0);
                return;
            } else {
                m54Var.E0.D0(1);
                return;
            }
        }
        m54Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(r34Var, (Property<r34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(f73.h);
        ofFloat.start();
        m54Var.E(1, 0);
        if (r34Var != null) {
            r34Var.j(0, true);
        }
    }
}
