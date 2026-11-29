// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i14 extends hlc {
    public final /* synthetic */ t34 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i14(t34 t34Var, Context context) {
        super(context);
        this.x0 = t34Var;
    }

    @Override // hlc, android.view.ViewGroup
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

    @Override // hlc
    public final void x(int i, boolean z) {
        t34 t34Var = this.x0;
        y14 y14Var = t34Var.J;
        t34Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                t34Var.i0.A0(0);
                return;
            } else {
                t34Var.E0.A0(1);
                return;
            }
        }
        t34Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y14Var, (Property<y14, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(r53.h);
        ofFloat.start();
        t34Var.E(1, 0);
        if (y14Var != null) {
            y14Var.j(0, true);
        }
    }
}
