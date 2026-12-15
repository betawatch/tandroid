// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sd extends ce {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final c1 n;
    public final /* synthetic */ de o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(de deVar) {
        super(deVar);
        this.o = deVar;
        this.n = new c1(this, (byte) 9);
    }

    @Override // ce
    public final void c() {
        this.m = false;
        bm.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override // ce
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override // ce
    public final View f() {
        return this.o.Y0;
    }

    @Override // ce
    public final float h() {
        de deVar = this.o;
        Window window = deVar.getWindow();
        return (!this.i || window == null) ? deVar.O0 : window.getAttributes().dimAmount;
    }

    @Override // ce
    public final View i() {
        return this.o.Y0;
    }

    @Override // ce
    public final void k(boolean z) {
        if (z && this.m) {
            c1 c1Var = this.n;
            bm.r(c1Var);
            bm.f3(c1Var);
        }
    }

    @Override // ce
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // ce
    public final void o(View view) {
        de deVar = this.o;
        if (deVar.a <= 0) {
            deVar.setContentView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        deVar.setContentView(view, layoutParams);
    }

    @Override // ce
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        de deVar = this.o;
        if (deVar.g0 == 3) {
            layoutParams.width = -1;
        } else {
            if (deVar.N0) {
                layoutParams.dimAmount = deVar.O0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = deVar.e();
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

    @Override // ce
    public final void q() {
        Window window = this.o.getWindow();
        View peekDecorView = window != null ? window.peekDecorView() : null;
        this.m = true;
        c1 c1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (peekDecorView == null || !peekDecorView.hasWindowFocus())) {
            bm.g3(c1Var, 500L);
            return;
        }
        if (this.m) {
            this.m = false;
            bm.r(c1Var);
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
        rd rdVar = new rd(this, new ValueAnimator[]{r7}, window, (byte) 0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new g0(rdVar, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(f73.g);
        this.l = ofFloat;
        return ofFloat;
    }
}
