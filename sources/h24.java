// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h24 extends goc {
    public final /* synthetic */ s44 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h24(s44 s44Var, Context context) {
        super(context);
        this.x0 = s44Var;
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
        s44 s44Var = this.x0;
        x24 x24Var = s44Var.J;
        s44Var.R(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                s44Var.i0.C0(0);
                return;
            } else {
                s44Var.E0.C0(1);
                return;
            }
        }
        s44Var.R0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x24Var, (Property<x24, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(k63.h);
        ofFloat.start();
        s44Var.E(1, 0);
        if (x24Var != null) {
            x24Var.j(0, true);
        }
    }
}
