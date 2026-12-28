// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p34 extends dff {
    public final /* synthetic */ t54 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(t54 t54Var, Context context) {
        super(context);
        this.A0 = t54Var;
    }

    @Override // dff, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0.f) {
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

    @Override // dff
    public final void x(int i, boolean z) {
        t54 t54Var = this.A0;
        a44 a44Var = t54Var.M;
        t54Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                t54Var.l0.E0(0);
                return;
            } else {
                t54Var.H0.E0(1);
                return;
            }
        }
        t54Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a44Var, (Property<a44, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(h63.h);
        ofFloat.start();
        t54Var.D(1, 0);
        if (a44Var != null) {
            a44Var.j(0, true);
        }
    }
}
