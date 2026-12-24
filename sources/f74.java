// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f74 extends j5d {
    public final /* synthetic */ p94 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f74(p94 p94Var, Context context) {
        super(context);
        this.A0 = p94Var;
    }

    @Override // j5d, android.view.ViewGroup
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

    @Override // j5d
    public final void x(int i, boolean z) {
        p94 p94Var = this.A0;
        v74 v74Var = p94Var.M;
        p94Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                p94Var.l0.E0(0);
                return;
            } else {
                p94Var.H0.E0(1);
                return;
            }
        }
        p94Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v74Var, (Property<v74, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(m93.h);
        ofFloat.start();
        p94Var.E(1, 0);
        if (v74Var != null) {
            v74Var.j(0, true);
        }
    }
}
