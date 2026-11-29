// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class al3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public x89 E;
    public boolean F;
    public qj3 G;
    public ml3 H;
    public boolean I;
    public final aj3 J;
    public final aj3 K;
    public final /* synthetic */ bl3 L;
    public xk3 a;
    public kq b;
    public bj3 c;
    public fj3 d;
    public hw5 e;
    public zk3 f;
    public int h;
    public ej3 n;
    public ey6 r;
    public int s;
    public byte w;
    public xl4 x;
    public zi3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al3(bl3 bl3Var, Context context) {
        super(context);
        this.L = bl3Var;
        this.J = new aj3(this, (byte) 1);
        this.K = new aj3(this, (byte) 2);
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
        aj3 aj3Var = this.K;
        if (z) {
            hm.r(aj3Var);
            this.a.setItemAnimator(this.y);
            aj3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            hm.d3(aj3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        o05 o05Var;
        al3 al3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bl3 bl3Var = this.L;
            if (bl3Var.j3 && (al3Var = bl3Var.f0[0]) == this) {
                bl3Var.A0.j(Math.abs(al3Var.getTranslationX()) / bl3Var.f0[0].getMeasuredWidth(), bl3Var.f0[1].h);
            }
            o05Var = ((e) bl3Var).glassEngine;
            o05Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        o05 o05Var;
        if (getTranslationY() != f) {
            o05Var = ((e) this.L).glassEngine;
            o05Var.g();
        }
        super.setTranslationY(f);
    }
}
