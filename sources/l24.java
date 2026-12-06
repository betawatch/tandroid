// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l24 extends cqc {
    public final /* synthetic */ w44 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l24(w44 w44Var, Context context) {
        super(context);
        this.x0 = w44Var;
    }

    @Override // cqc, android.view.ViewGroup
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

    @Override // cqc
    public final void x(int i, boolean z) {
        w44 w44Var = this.x0;
        b34 b34Var = w44Var.J;
        w44Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                w44Var.i0.C0(0);
                return;
            } else {
                w44Var.E0.C0(1);
                return;
            }
        }
        w44Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b34Var, (Property<b34, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(n63.h);
        ofFloat.start();
        w44Var.E(1, 0);
        if (b34Var != null) {
            b34Var.j(0, true);
        }
    }
}
