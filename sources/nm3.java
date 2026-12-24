// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nm3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public fh9 E;
    public boolean F;
    public dl3 G;
    public ym3 H;
    public boolean I;
    public final nk3 J;
    public final nk3 K;
    public final /* synthetic */ om3 L;
    public km3 a;
    public kq b;
    public ok3 c;
    public sk3 d;
    public m16 e;
    public mm3 f;
    public int h;
    public rk3 n;
    public q37 r;
    public int s;
    public byte w;
    public po4 x;
    public mk3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm3(om3 om3Var, Context context) {
        super(context);
        this.L = om3Var;
        this.J = new nk3(this, (byte) 1);
        this.K = new nk3(this, (byte) 2);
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
        nk3 nk3Var = this.K;
        if (z) {
            bm.r(nk3Var);
            this.a.setItemAnimator(this.y);
            nk3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            bm.h3(nk3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        x45 x45Var;
        nm3 nm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            om3 om3Var = this.L;
            if (om3Var.j3 && (nm3Var = om3Var.f0[0]) == this) {
                om3Var.A0.j(Math.abs(nm3Var.getTranslationX()) / om3Var.f0[0].getMeasuredWidth(), om3Var.f0[1].h);
            }
            x45Var = ((e) om3Var).glassEngine;
            x45Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        x45 x45Var;
        if (getTranslationY() != f) {
            x45Var = ((e) this.L).glassEngine;
            x45Var.g();
        }
        super.setTranslationY(f);
    }
}
