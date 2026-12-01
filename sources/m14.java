// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m14 extends hnc {
    public final /* synthetic */ x34 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m14(x34 x34Var, Context context) {
        super(context);
        this.x0 = x34Var;
    }

    @Override // hnc, android.view.ViewGroup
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

    @Override // hnc
    public final void x(int i, boolean z) {
        x34 x34Var = this.x0;
        c24 c24Var = x34Var.J;
        x34Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                x34Var.i0.C0(0);
                return;
            } else {
                x34Var.E0.C0(1);
                return;
            }
        }
        x34Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c24Var, (Property<c24, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(q53.h);
        ofFloat.start();
        x34Var.F(1, 0);
        if (c24Var != null) {
            c24Var.j(0, true);
        }
    }
}
