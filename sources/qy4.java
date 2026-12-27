// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qy4 extends FrameLayout implements ag4, hrd {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final bp0 a;
    public final bp0 b;
    public final tj9 c;
    public final RadialProgressView d;
    public final krd e;
    public ArrayList f;
    public final boolean h;
    public final bb5 n;
    public final eo0 r;
    public final ge1 s;
    public e4a w;
    public int x;
    public boolean y;

    public qy4(krd krdVar, Context context, boolean z) {
        super(context);
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, true);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.e = krdVar;
        this.h = z;
        tj9 tj9Var = new tj9(context);
        this.c = tj9Var;
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(tj9Var, tzg.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, tzg.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        m6h.a(this);
        if (z) {
            ge1 ge1Var = new ge1(ord.b5, null);
            this.s = ge1Var;
            bb5 bb5Var = new bb5();
            this.n = bb5Var;
            eo0 eo0Var = new eo0(bb5Var, bb5Var, bb5Var);
            this.r = eo0Var;
            eo0Var.q(ge1Var);
            float O = an.O(0.4f);
            float O2 = an.O(0.4f);
            do0 do0Var = eo0Var.V;
            do0Var.i = O;
            do0Var.j = O2;
            eo0Var.T = null;
            g19.s(eo0Var, an.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(joe.a);
            setTranslationZ(an.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(an.V1(0.4f, 1.0f, f));
        view.setScaleY(an.V1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.J != f) {
            this.L = true;
            super.setTranslationY(this.K + f);
            this.L = false;
            this.J = f;
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * an.M(this.h ? 64.0f : 40.0f));
        } else if (i == 1) {
            d(this.d, f);
            float f3 = 1.0f - f;
            d(this.c, f3);
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d((View) obj, f3);
                }
            }
        }
    }

    public final void a(View view) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(view);
        d(view, 1.0f - this.b.e);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this.L ? super.getTranslationY() : this.K;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.K != f) {
            this.L = true;
            super.setTranslationY(this.J + f);
            this.L = false;
            this.K = f;
        }
    }

    @Override // hrd
    public final void updateColors() {
        RadialProgressView radialProgressView;
        tj9 tj9Var = this.c;
        if (tj9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        krd krdVar = this.e;
        if (!z2) {
            int i = ord.I9;
            int u0 = ord.u0(i, krdVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                tj9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(ord.u0(i, krdVar));
            int u02 = ord.u0(ord.xi, krdVar);
            int u03 = ord.u0(ord.zi, krdVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                e4a g0 = ord.g0(an.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            ord.G1(this.w, u02, false);
            ord.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = ord.p8;
        int u04 = ord.u0(i2, krdVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            tj9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(ord.u0(i2, krdVar));
        bb5 bb5Var = this.n;
        if (bb5Var != null) {
            bb5Var.a(ord.v0(null, ord.X5, false));
        }
        ge1 ge1Var = this.s;
        if (ge1Var != null) {
            ge1Var.d();
        }
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        invalidate();
        int M = an.M(18.0f);
        int u05 = ord.u0(ord.c6, krdVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                ord.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = an.M(6.0f);
        e4a U = ord.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }

    public qy4(Context context, krd krdVar) {
        this(krdVar, context, false);
    }
}
