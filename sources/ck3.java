// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ck3 extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public q89 E;
    public boolean F;
    public si3 G;
    public pk3 H;
    public boolean I;
    public final ci3 J;
    public final ci3 K;
    public final /* synthetic */ dk3 L;
    public zj3 a;
    public kp b;
    public di3 c;
    public hi3 d;
    public mv5 e;
    public bk3 f;
    public int h;
    public gi3 n;
    public lx6 r;
    public int s;
    public byte w;
    public pl4 x;
    public bi3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(dk3 dk3Var, Context context) {
        super(context);
        this.L = dk3Var;
        this.J = new ci3(this, (byte) 1);
        this.K = new ci3(this, (byte) 2);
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
        ci3 ci3Var = this.K;
        if (z) {
            gl.r(ci3Var);
            this.a.setItemAnimator(this.y);
            ci3Var.run();
        } else {
            if (this.I) {
                return;
            }
            this.I = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            gl.e3(ci3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        sz4 sz4Var;
        ck3 ck3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            dk3 dk3Var = this.L;
            if (dk3Var.j3 && (ck3Var = dk3Var.f0[0]) == this) {
                dk3Var.A0.j(Math.abs(ck3Var.getTranslationX()) / dk3Var.f0[0].getMeasuredWidth(), dk3Var.f0[1].h);
            }
            sz4Var = ((e) dk3Var).glassEngine;
            sz4Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        sz4 sz4Var;
        if (getTranslationY() != f) {
            sz4Var = ((e) this.L).glassEngine;
            sz4Var.g();
        }
        super.setTranslationY(f);
    }
}
