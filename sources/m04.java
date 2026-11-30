// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m04 extends wkc {
    public final /* synthetic */ x24 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m04(x24 x24Var, Context context) {
        super(context);
        this.x0 = x24Var;
    }

    @Override // wkc, android.view.ViewGroup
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

    @Override // wkc
    public final void x(int i, boolean z) {
        x24 x24Var = this.x0;
        c14 c14Var = x24Var.J;
        x24Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                x24Var.i0.B0(0);
                return;
            } else {
                x24Var.E0.B0(1);
                return;
            }
        }
        x24Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c14Var, (Property<c14, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t43.h);
        ofFloat.start();
        x24Var.E(1, 0);
        if (c14Var != null) {
            c14Var.j(0, true);
        }
    }
}
