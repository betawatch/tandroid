// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class il3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public wa9 H;
    public boolean I;
    public ck3 J;
    public ul3 K;
    public boolean L;
    public final lj3 M;
    public final lj3 N;
    public final /* synthetic */ jl3 O;
    public fl3 a;
    public yq b;
    public mj3 c;
    public rj3 d;
    public cy5 e;
    public hl3 f;
    public int h;
    public qj3 n;
    public vz6 r;
    public int s;
    public byte w;
    public zm4 x;
    public kj3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(jl3 jl3Var, Context context) {
        super(context);
        this.O = jl3Var;
        this.M = new lj3(this, (byte) 1);
        this.N = new lj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        return i == 0 || i == 7 || i == 8;
    }

    public final void b(boolean z) {
        boolean z2;
        z2 = ((e) this.O).isPaused;
        if (z2) {
            return;
        }
        lj3 lj3Var = this.N;
        if (z) {
            pm.r(lj3Var);
            this.a.setItemAnimator(this.y);
            lj3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            pm.i3(lj3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        j35 j35Var;
        il3 il3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            jl3 jl3Var = this.O;
            if (jl3Var.m3 && (il3Var = jl3Var.i0[0]) == this) {
                jl3Var.D0.j(Math.abs(il3Var.getTranslationX()) / jl3Var.i0[0].getMeasuredWidth(), jl3Var.i0[1].h);
            }
            j35Var = ((e) jl3Var).glassEngine;
            j35Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        j35 j35Var;
        if (getTranslationY() != f) {
            j35Var = ((e) this.O).glassEngine;
            j35Var.g();
        }
        super.setTranslationY(f);
    }
}
