// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ap3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public fm9 H;
    public boolean I;
    public rn3 J;
    public mp3 K;
    public boolean L;
    public final bn3 M;
    public final bn3 N;
    public final /* synthetic */ bp3 O;
    public xo3 a;
    public lq b;
    public cn3 c;
    public gn3 d;
    public e66 e;
    public zo3 f;
    public int h;
    public fn3 n;
    public f87 r;
    public int s;
    public byte w;
    public js4 x;
    public an3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap3(bp3 bp3Var, Context context) {
        super(context);
        this.O = bp3Var;
        this.M = new bn3(this, (byte) 1);
        this.N = new bn3(this, (byte) 2);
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
        bn3 bn3Var = this.N;
        if (z) {
            cm.r(bn3Var);
            this.a.setItemAnimator(this.y);
            bn3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            cm.g3(bn3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        b95 b95Var;
        ap3 ap3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bp3 bp3Var = this.O;
            if (bp3Var.m3 && (ap3Var = bp3Var.i0[0]) == this) {
                bp3Var.D0.j(Math.abs(ap3Var.getTranslationX()) / bp3Var.i0[0].getMeasuredWidth(), bp3Var.i0[1].h);
            }
            b95Var = ((e) bp3Var).glassEngine;
            b95Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        b95 b95Var;
        if (getTranslationY() != f) {
            b95Var = ((e) this.O).glassEngine;
            b95Var.g();
        }
        super.setTranslationY(f);
    }
}
