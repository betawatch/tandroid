// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ql3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public qb9 E;
    public boolean F;
    public hk3 G;
    public cm3 H;
    public boolean I;
    public final rj3 J;
    public final rj3 K;
    public final /* synthetic */ rl3 L;
    public nl3 a;
    public wp b;
    public sj3 c;
    public wj3 d;
    public iy5 e;
    public pl3 f;
    public int h;
    public vj3 n;
    public e07 r;
    public int s;
    public byte w;
    public ln4 x;
    public qj3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(rl3 rl3Var, Context context) {
        super(context);
        this.L = rl3Var;
        this.J = new rj3(this, (byte) 1);
        this.K = new rj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        return i == 0 || i == 7 || i == 8;
    }

    public final void b(boolean z) {
        boolean z2;
        z2 = ((e) this.L).isPaused;
        if (z2) {
            return;
        }
        rj3 rj3Var = this.K;
        if (z) {
            ol.r(rj3Var);
            this.a.setItemAnimator(this.y);
            rj3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            ol.e3(rj3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        e25 e25Var;
        ql3 ql3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            rl3 rl3Var = this.L;
            if (rl3Var.j3 && (ql3Var = rl3Var.f0[0]) == this) {
                rl3Var.A0.j(Math.abs(ql3Var.getTranslationX()) / rl3Var.f0[0].getMeasuredWidth(), rl3Var.f0[1].h);
            }
            e25Var = ((e) rl3Var).glassEngine;
            e25Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        e25 e25Var;
        if (getTranslationY() != f) {
            e25Var = ((e) this.L).glassEngine;
            e25Var.g();
        }
        super.setTranslationY(f);
    }
}
