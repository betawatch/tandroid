// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qe extends af {
    public float k;
    public ValueAnimator l;
    public boolean m;
    public final b1 n;
    public final /* synthetic */ bf o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(bf bfVar) {
        super(bfVar);
        this.o = bfVar;
        this.n = new b1(this, (byte) 11);
    }

    @Override // af
    public final void c() {
        this.m = false;
        pm.r(this.n);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            this.l = null;
            valueAnimator.cancel();
        }
    }

    @Override // af
    public final ValueAnimator e() {
        return r(0.0f);
    }

    @Override // af
    public final View f() {
        return this.o.b1;
    }

    @Override // af
    public final float h() {
        bf bfVar = this.o;
        Window window = bfVar.getWindow();
        return (!this.i || window == null) ? bfVar.R0 : window.getAttributes().dimAmount;
    }

    @Override // af
    public final View i() {
        return this.o.b1;
    }

    @Override // af
    public final void k(boolean z) {
        if (z && this.m) {
            b1 b1Var = this.n;
            pm.r(b1Var);
            pm.h3(b1Var);
        }
    }

    @Override // af
    public final void n(int i) {
        Window window = this.o.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.width = i;
        try {
            window.setAttributes(layoutParams);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // af
    public final void o(View view) {
        bf bfVar = this.o;
        if (bfVar.a <= 0) {
            bfVar.setContentView(view);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bfVar.setContentView(view, layoutParams);
    }

    @Override // af
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        bf bfVar = this.o;
        if (bfVar.j0 == 3) {
            layoutParams.width = -1;
        } else {
            if (bfVar.Q0) {
                layoutParams.dimAmount = bfVar.R0;
                layoutParams.flags |= 2;
            } else {
                layoutParams.dimAmount = 0.0f;
                layoutParams.flags &= -3;
            }
            layoutParams.width = bfVar.e();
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

    @Override // af
    public final void q() {
        Window window = this.o.getWindow();
        View peekDecorView = window != null ? window.peekDecorView() : null;
        this.m = true;
        b1 b1Var = this.n;
        if (window != null && (window.getAttributes().flags & 131072) == 0 && (peekDecorView == null || !peekDecorView.hasWindowFocus())) {
            pm.i3(b1Var, 500L);
            return;
        }
        if (this.m) {
            this.m = false;
            pm.r(b1Var);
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
        ec7 ec7Var = new ec7(this, new ValueAnimator[]{r7}, window, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new f0(ec7Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(q33.g);
        this.l = ofFloat;
        return ofFloat;
    }
}
