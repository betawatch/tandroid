// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fk3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public w99 E;
    public boolean F;
    public vi3 G;
    public rk3 H;
    public boolean I;
    public final fi3 J;
    public final fi3 K;
    public final /* synthetic */ gk3 L;
    public ck3 a;
    public kp b;
    public gi3 c;
    public ki3 d;
    public pw5 e;
    public ek3 f;
    public int h;
    public ji3 n;
    public my6 r;
    public int s;
    public byte w;
    public ul4 x;
    public ei3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(gk3 gk3Var, Context context) {
        super(context);
        this.L = gk3Var;
        this.J = new fi3(this, (byte) 1);
        this.K = new fi3(this, (byte) 2);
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
        fi3 fi3Var = this.K;
        if (z) {
            hl.r(fi3Var);
            this.a.setItemAnimator(this.y);
            fi3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            hl.e3(fi3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        n05 n05Var;
        fk3 fk3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            gk3 gk3Var = this.L;
            if (gk3Var.j3 && (fk3Var = gk3Var.f0[0]) == this) {
                gk3Var.A0.j(Math.abs(fk3Var.getTranslationX()) / gk3Var.f0[0].getMeasuredWidth(), gk3Var.f0[1].h);
            }
            n05Var = ((e) gk3Var).glassEngine;
            n05Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        n05 n05Var;
        if (getTranslationY() != f) {
            n05Var = ((e) this.L).glassEngine;
            n05Var.g();
        }
        super.setTranslationY(f);
    }
}
