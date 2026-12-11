// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rd extends be {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final c1 n;
    public final /* synthetic */ ce o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(ce ceVar) {
        super(ceVar);
        this.o = ceVar;
        this.n = new c1(this, (byte) 9);
    }

    @Override // be
    public final void c() {
        this.m = false;
        am.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override // be
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override // be
    public final View f() {
        return this.o.Y0;
    }

    @Override // be
    public final float h() {
        ce ceVar = this.o;
        Window window = ceVar.getWindow();
        return (!this.i || window == null) ? ceVar.O0 : window.getAttributes().dimAmount;
    }

    @Override // be
    public final View i() {
        return this.o.Y0;
    }

    @Override // be
    public final void k(boolean z) {
        if (z && this.m) {
            c1 c1Var = this.n;
            am.r(c1Var);
            am.f3(c1Var);
        }
    }

    @Override // be
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override // be
    public final void o(View view) {
        ce ceVar = this.o;
        if (ceVar.a <= 0) {
            ceVar.setContentView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        ceVar.setContentView(view, layoutParams);
    }

    @Override // be
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ce ceVar = this.o;
        if (ceVar.g0 == 3) {
            layoutParams.width = -1;
        } else {
            if (ceVar.N0) {
                layoutParams.dimAmount = ceVar.O0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = ceVar.e();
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

    @Override // be
    public final void q() {
        Window window = this.o.getWindow();
        View peekDecorView = window != null ? window.peekDecorView() : null;
        this.m = true;
        c1 c1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (peekDecorView == null || !peekDecorView.hasWindowFocus())) {
            am.g3(c1Var, 500L);
            return;
        }
        if (this.m) {
            this.m = false;
            am.r(c1Var);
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
        qd qdVar = new qd(this, new ValueAnimator[]{r7}, window, (byte) 0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new g0(qdVar, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(r63.g);
        this.l = ofFloat;
        return ofFloat;
    }
}
