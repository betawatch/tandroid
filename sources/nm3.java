// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nm3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public hf9 E;
    public boolean F;
    public el3 G;
    public ym3 H;
    public boolean I;
    public final ok3 J;
    public final ok3 K;
    public final /* synthetic */ om3 L;
    public km3 a;
    public kq b;
    public pk3 c;
    public tk3 d;
    public y06 e;
    public mm3 f;
    public int h;
    public sk3 n;
    public k27 r;
    public int s;
    public byte w;
    public qo4 x;
    public nk3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm3(om3 om3Var, Context context) {
        super(context);
        this.L = om3Var;
        this.J = new ok3(this, (byte) 1);
        this.K = new ok3(this, (byte) 2);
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
        ok3 ok3Var = this.K;
        if (z) {
            bm.r(ok3Var);
            this.a.setItemAnimator(this.y);
            ok3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            bm.g3(ok3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        l45 l45Var;
        nm3 nm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            om3 om3Var = this.L;
            if (om3Var.j3 && (nm3Var = om3Var.f0[0]) == this) {
                om3Var.A0.j(Math.abs(nm3Var.getTranslationX()) / om3Var.f0[0].getMeasuredWidth(), om3Var.f0[1].h);
            }
            l45Var = ((e) om3Var).glassEngine;
            l45Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        l45 l45Var;
        if (getTranslationY() != f) {
            l45Var = ((e) this.L).glassEngine;
            l45Var.g();
        }
        super.setTranslationY(f);
    }
}
