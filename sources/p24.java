// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p24 extends wqc {
    public final /* synthetic */ a54 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(a54 a54Var, Context context) {
        super(context);
        this.x0 = a54Var;
    }

    @Override // wqc, android.view.ViewGroup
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

    @Override // wqc
    public final void x(int i, boolean z) {
        a54 a54Var = this.x0;
        f34 f34Var = a54Var.J;
        a54Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                a54Var.i0.C0(0);
                return;
            } else {
                a54Var.E0.C0(1);
                return;
            }
        }
        a54Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f34Var, (Property<f34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t63.h);
        ofFloat.start();
        a54Var.F(1, 0);
        if (f34Var != null) {
            f34Var.j(0, true);
        }
    }
}
