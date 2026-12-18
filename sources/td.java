// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class td extends de {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final b1 n;
    public final /* synthetic */ ee o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(ee eeVar) {
        super(eeVar);
        this.o = eeVar;
        this.n = new b1(this, (byte) 9);
    }

    @Override // de
    public final void c() {
        this.m = false;
        cm.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override // de
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override // de
    public final View f() {
        return this.o.b1;
    }

    @Override // de
    public final float h() {
        ee eeVar = this.o;
        Window window = eeVar.getWindow();
        return (!this.i || window == null) ? eeVar.R0 : window.getAttributes().dimAmount;
    }

    @Override // de
    public final View i() {
        return this.o.b1;
    }

    @Override // de
    public final void k(boolean z) {
        if (z && this.m) {
            b1 b1Var = this.n;
            cm.r(b1Var);
            cm.f3(b1Var);
        }
    }

    @Override // de
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // de
    public final void o(View view) {
        ee eeVar = this.o;
        if (eeVar.a <= 0) {
            eeVar.setContentView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        eeVar.setContentView(view, layoutParams);
    }

    @Override // de
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ee eeVar = this.o;
        if (eeVar.j0 == 3) {
            layoutParams.width = -1;
        } else {
            if (eeVar.Q0) {
                layoutParams.dimAmount = eeVar.R0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = eeVar.e();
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

    @Override // de
    public final void q() {
        Window window = this.o.getWindow();
        View peekDecorView = window != null ? window.peekDecorView() : null;
        this.m = true;
        b1 b1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (peekDecorView == null || !peekDecorView.hasWindowFocus())) {
            cm.g3(b1Var, 500L);
            return;
        }
        if (this.m) {
            this.m = false;
            cm.r(b1Var);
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
        sd sdVar = new sd(this, new ValueAnimator[]{r7}, window, (byte) 0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new f0(sdVar, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(i83.g);
        this.l = ofFloat;
        return ofFloat;
    }
}
