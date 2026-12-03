// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g24 extends foc {
    public final /* synthetic */ r44 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g24(r44 r44Var, Context context) {
        super(context);
        this.x0 = r44Var;
    }

    @Override // foc, android.view.ViewGroup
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

    @Override // foc
    public final void x(int i, boolean z) {
        r44 r44Var = this.x0;
        w24 w24Var = r44Var.J;
        r44Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                r44Var.i0.C0(0);
                return;
            } else {
                r44Var.E0.C0(1);
                return;
            }
        }
        r44Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w24Var, (Property<w24, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(j63.h);
        ofFloat.start();
        r44Var.E(1, 0);
        if (w24Var != null) {
            w24Var.j(0, true);
        }
    }
}
