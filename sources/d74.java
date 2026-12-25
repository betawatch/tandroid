// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d74 extends y3d {
    public final /* synthetic */ n94 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d74(n94 n94Var, Context context) {
        super(context);
        this.A0 = n94Var;
    }

    @Override // y3d, android.view.ViewGroup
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

    @Override // y3d
    public final void x(int i, boolean z) {
        n94 n94Var = this.A0;
        t74 t74Var = n94Var.M;
        n94Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                n94Var.l0.E0(0);
                return;
            } else {
                n94Var.H0.E0(1);
                return;
            }
        }
        n94Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t74Var, (Property<t74, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(k93.h);
        ofFloat.start();
        n94Var.E(1, 0);
        if (t74Var != null) {
            t74Var.j(0, true);
        }
    }
}
