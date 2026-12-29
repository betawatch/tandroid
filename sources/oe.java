// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oe extends ye {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final b1 n;
    public final /* synthetic */ ze o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(ze zeVar) {
        super(zeVar);
        this.o = zeVar;
        this.n = new b1(this, (byte) 11);
    }

    @Override // ye
    public final void c() {
        this.m = false;
        nm.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override // ye
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override // ye
    public final View f() {
        return this.o.b1;
    }

    @Override // ye
    public final float h() {
        ze zeVar = this.o;
        Window window = zeVar.getWindow();
        return (!this.i || window == null) ? zeVar.R0 : window.getAttributes().dimAmount;
    }

    @Override // ye
    public final View i() {
        return this.o.b1;
    }

    @Override // ye
    public final void k(boolean z) {
        if (z && this.m) {
            b1 b1Var = this.n;
            nm.r(b1Var);
            nm.h3(b1Var);
        }
    }

    @Override // ye
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // ye
    public final void o(View view) {
        ze zeVar = this.o;
        if (zeVar.a <= 0) {
            zeVar.setContentView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        zeVar.setContentView(view, layoutParams);
    }

    @Override // ye
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ze zeVar = this.o;
        if (zeVar.j0 == 3) {
            layoutParams.width = -1;
        } else {
            if (zeVar.Q0) {
                layoutParams.dimAmount = zeVar.R0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = zeVar.e();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 0;
        }
        if (!z || i < 30) {
            return;
        }
        this.i = true;
        layoutParams.windowAnimations = R.style.DialogNoAnimation;
        float f = (layoutParams.flags & 2) != 0 ? layoutParams.dimAmount : 0.0f;
        this.k = f;
        if (f > 0.0f) {
            layoutParams.dimAmount = 0.0f;
        }
    }

    @Override // ye
    public final void q() {
        Window window = this.o.getWindow();
        View peekDecorView = window != null ? window.peekDecorView() : null;
        this.m = true;
        b1 b1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (peekDecorView == null || !peekDecorView.hasWindowFocus())) {
            nm.i3(b1Var, 500L);
            return;
        }
        if (this.m) {
            this.m = false;
            nm.r(b1Var);
            ValueAnimator r = r(this.k);
            if (r != null) {
                r.start();
            }
        }
    }

    public final ValueAnimator r(float f) {
        Window window = this.o.getWindow();
        if (window == null || this.k <= 0.0f) {
            return null;
        }
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = window.getAttributes().dimAmount;
        xi7 xi7Var = new xi7(this, new ValueAnimator[]{r7}, window, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new f0(xi7Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(i63.g);
        this.l = ofFloat;
        return ofFloat;
    }
}
