// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class am3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public le9 E;
    public boolean F;
    public rk3 G;
    public mm3 H;
    public boolean I;
    public final bk3 J;
    public final bk3 K;
    public final /* synthetic */ bm3 L;
    public xl3 a;
    public jq b;
    public ck3 c;
    public gk3 d;
    public c06 e;
    public zl3 f;
    public int h;
    public fk3 n;
    public z17 r;
    public int s;
    public byte w;
    public bo4 x;
    public ak3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(bm3 bm3Var, Context context) {
        super(context);
        this.L = bm3Var;
        this.J = new bk3(this, (byte) 1);
        this.K = new bk3(this, (byte) 2);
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
        bk3 bk3Var = this.K;
        if (z) {
            bm.r(bk3Var);
            this.a.setItemAnimator(this.y);
            bk3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            bm.g3(bk3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        y35 y35Var;
        am3 am3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bm3 bm3Var = this.L;
            if (bm3Var.j3 && (am3Var = bm3Var.f0[0]) == this) {
                bm3Var.A0.j(Math.abs(am3Var.getTranslationX()) / bm3Var.f0[0].getMeasuredWidth(), bm3Var.f0[1].h);
            }
            y35Var = ((e) bm3Var).glassEngine;
            y35Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        y35 y35Var;
        if (getTranslationY() != f) {
            y35Var = ((e) this.L).glassEngine;
            y35Var.g();
        }
        super.setTranslationY(f);
    }
}
