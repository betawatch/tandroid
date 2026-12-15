// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mm3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public ef9 E;
    public boolean F;
    public dl3 G;
    public ym3 H;
    public boolean I;
    public final nk3 J;
    public final nk3 K;
    public final /* synthetic */ nm3 L;
    public jm3 a;
    public kq b;
    public ok3 c;
    public sk3 d;
    public w06 e;
    public lm3 f;
    public int h;
    public rk3 n;
    public h27 r;
    public int s;
    public byte w;
    public oo4 x;
    public mk3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(nm3 nm3Var, Context context) {
        super(context);
        this.L = nm3Var;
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
            bm.g3(nk3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        j45 j45Var;
        mm3 mm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            nm3 nm3Var = this.L;
            if (nm3Var.j3 && (mm3Var = nm3Var.f0[0]) == this) {
                nm3Var.A0.j(Math.abs(mm3Var.getTranslationX()) / nm3Var.f0[0].getMeasuredWidth(), nm3Var.f0[1].h);
            }
            j45Var = ((e) nm3Var).glassEngine;
            j45Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        j45 j45Var;
        if (getTranslationY() != f) {
            j45Var = ((e) this.L).glassEngine;
            j45Var.g();
        }
        super.setTranslationY(f);
    }
}
