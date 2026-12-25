// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dq3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public zm9 H;
    public boolean I;
    public uo3 J;
    public pq3 K;
    public boolean L;
    public final eo3 M;
    public final eo3 N;
    public final /* synthetic */ eq3 O;
    public aq3 a;
    public lr b;
    public fo3 c;
    public jo3 d;
    public j76 e;
    public cq3 f;
    public int h;
    public io3 n;
    public c97 r;
    public int s;
    public byte w;
    public nt4 x;
    public do3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq3(eq3 eq3Var, Context context) {
        super(context);
        this.O = eq3Var;
        this.M = new eo3(this, (byte) 1);
        this.N = new eo3(this, (byte) 2);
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
        eo3 eo3Var = this.N;
        if (z) {
            cn.r(eo3Var);
            this.a.setItemAnimator(this.y);
            eo3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            cn.h3(eo3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        ia5 ia5Var;
        dq3 dq3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            eq3 eq3Var = this.O;
            if (eq3Var.m3 && (dq3Var = eq3Var.i0[0]) == this) {
                eq3Var.D0.j(Math.abs(dq3Var.getTranslationX()) / eq3Var.i0[0].getMeasuredWidth(), eq3Var.i0[1].h);
            }
            ia5Var = ((e) eq3Var).glassEngine;
            ia5Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        ia5 ia5Var;
        if (getTranslationY() != f) {
            ia5Var = ((e) this.O).glassEngine;
            ia5Var.g();
        }
        super.setTranslationY(f);
    }
}
