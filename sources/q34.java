// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q34 extends ajf {
    public final /* synthetic */ u54 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(u54 u54Var, Context context) {
        super(context);
        this.A0 = u54Var;
    }

    @Override // ajf, android.view.ViewGroup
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

    @Override // ajf
    public final void x(int i, boolean z) {
        u54 u54Var = this.A0;
        b44 b44Var = u54Var.M;
        u54Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                u54Var.l0.E0(0);
                return;
            } else {
                u54Var.H0.E0(1);
                return;
            }
        }
        u54Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b44Var, (Property<b44, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(i63.h);
        ofFloat.start();
        u54Var.D(1, 0);
        if (b44Var != null) {
            b44Var.j(0, true);
        }
    }
}
