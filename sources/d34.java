// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class d34 extends yvc {
    public final /* synthetic */ n54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d34(n54 n54Var, Context context) {
        super(context);
        this.x0 = n54Var;
    }

    @Override // yvc, android.view.ViewGroup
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

    @Override // yvc
    public final void x(int i, boolean z) {
        n54 n54Var = this.x0;
        t34 t34Var = n54Var.J;
        n54Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                n54Var.i0.E0(0);
                return;
            } else {
                n54Var.E0.E0(1);
                return;
            }
        }
        n54Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t34Var, (Property<t34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(a73.h);
        ofFloat.start();
        n54Var.E(1, 0);
        if (t34Var != null) {
            t34Var.j(0, true);
        }
    }
}
