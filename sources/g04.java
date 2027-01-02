// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g04 extends drf {
    public final /* synthetic */ d24 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(d24 d24Var, Context context) {
        super(context);
        this.A0 = d24Var;
    }

    @Override // drf, android.view.ViewGroup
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

    @Override // drf
    public final void x(int i, boolean z) {
        d24 d24Var = this.A0;
        ex3 ex3Var = d24Var.M;
        d24Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                d24Var.l0.E0(0);
                return;
            } else {
                d24Var.H0.E0(1);
                return;
            }
        }
        d24Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ex3Var, (Property<ex3, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(q33.h);
        ofFloat.start();
        d24Var.D(1, 0);
        if (ex3Var != null) {
            ex3Var.j(0, true);
        }
    }
}
