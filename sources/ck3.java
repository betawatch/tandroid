// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ck3 extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public f79 H;
    public boolean I;
    public yi3 J;
    public ok3 K;
    public boolean L;
    public final ii3 M;
    public final ii3 N;
    public final /* synthetic */ dk3 O;
    public zj3 a;
    public yq b;
    public ji3 c;
    public ni3 d;
    public zv5 e;
    public bk3 f;
    public int h;
    public mi3 n;
    public ox6 r;
    public int s;
    public byte w;
    public fl4 x;
    public hi3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(dk3 dk3Var, Context context) {
        super(context);
        this.O = dk3Var;
        this.M = new ii3(this, (byte) 1);
        this.N = new ii3(this, (byte) 2);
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
        ii3 ii3Var = this.N;
        if (z) {
            pm.r(ii3Var);
            this.a.setItemAnimator(this.y);
            ii3Var.run();
        } else {
            if (this.L) {
                return;
            }
            this.L = true;
            if (!this.y.k()) {
                this.a.setItemAnimator(null);
            }
            pm.i3(ii3Var, 36L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        n15 n15Var;
        ck3 ck3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            dk3 dk3Var = this.O;
            if (dk3Var.m3 && (ck3Var = dk3Var.i0[0]) == this) {
                dk3Var.D0.j(Math.abs(ck3Var.getTranslationX()) / dk3Var.i0[0].getMeasuredWidth(), dk3Var.i0[1].h);
            }
            n15Var = ((e) dk3Var).glassEngine;
            n15Var.g();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        n15 n15Var;
        if (getTranslationY() != f) {
            n15Var = ((e) this.O).glassEngine;
            n15Var.g();
        }
        super.setTranslationY(f);
    }
}
