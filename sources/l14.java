// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l14 extends lnc {
    public final /* synthetic */ w34 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l14(w34 w34Var, Context context) {
        super(context);
        this.x0 = w34Var;
    }

    @Override // lnc, android.view.ViewGroup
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

    @Override // lnc
    public final void x(int i, boolean z) {
        w34 w34Var = this.x0;
        b24 b24Var = w34Var.J;
        w34Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                w34Var.i0.C0(0);
                return;
            } else {
                w34Var.E0.C0(1);
                return;
            }
        }
        w34Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b24Var, (Property<b24, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(q53.h);
        ofFloat.start();
        w34Var.F(1, 0);
        if (b24Var != null) {
            b24Var.j(0, true);
        }
    }
}
