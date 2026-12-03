// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g24 extends goc {
    public final /* synthetic */ r44 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g24(r44 r44Var, Context context) {
        super(context);
        this.x0 = r44Var;
    }

    @Override // goc, android.view.ViewGroup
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

    @Override // goc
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
