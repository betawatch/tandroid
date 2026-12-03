// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rl3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public qb9 E;
    public boolean F;
    public ik3 G;
    public dm3 H;
    public boolean I;
    public final sj3 J;
    public final sj3 K;
    public final /* synthetic */ sl3 L;
    public ol3 a;
    public xp b;
    public tj3 c;
    public xj3 d;
    public jy5 e;
    public ql3 f;
    public int h;
    public wj3 n;
    public e07 r;
    public int s;
    public byte w;
    public mn4 x;
    public rj3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl3(sl3 sl3Var, Context context) {
        super(context);
        this.L = sl3Var;
        this.J = new sj3(this, (byte) 1);
        this.K = new sj3(this, (byte) 2);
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
        sj3 sj3Var = this.K;
        if (z) {
            pl.r(sj3Var);
            this.a.setItemAnimator(this.y);
            sj3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            pl.f3(sj3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        f25 f25Var;
        rl3 rl3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            sl3 sl3Var = this.L;
            if (sl3Var.j3 && (rl3Var = sl3Var.f0[0]) == this) {
                sl3Var.A0.j(Math.abs(rl3Var.getTranslationX()) / sl3Var.f0[0].getMeasuredWidth(), sl3Var.f0[1].h);
            }
            f25Var = ((e) sl3Var).glassEngine;
            f25Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        f25 f25Var;
        if (getTranslationY() != f) {
            f25Var = ((e) this.L).glassEngine;
            f25Var.g();
        }
        super.setTranslationY(f);
    }
}
