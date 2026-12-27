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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class py4 extends FrameLayout implements zf4, ypd {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final bp0 a;
    public final bp0 b;
    public final ti9 c;
    public final RadialProgressView d;
    public final bqd e;
    public ArrayList f;
    public final boolean h;
    public final ab5 n;
    public final eo0 r;
    public final fe1 s;
    public f3a w;
    public int x;
    public boolean y;

    public py4(bqd bqdVar, Context context, boolean z) {
        super(context);
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 380L, true);
        this.b = new bp0(1, this, c93Var, 380L, false);
        this.e = bqdVar;
        this.h = z;
        ti9 ti9Var = new ti9(context);
        this.c = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti9Var, hyg.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, hyg.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        y4h.a(this);
        if (z) {
            fe1 fe1Var = new fe1(fqd.b5, null);
            this.s = fe1Var;
            ab5 ab5Var = new ab5();
            this.n = ab5Var;
            eo0 eo0Var = new eo0(ab5Var, ab5Var, ab5Var);
            this.r = eo0Var;
            eo0Var.q(fe1Var);
            float O = an.O(0.4f);
            float O2 = an.O(0.4f);
            do0 do0Var = eo0Var.V;
            do0Var.i = O;
            do0Var.j = O2;
            eo0Var.T = null;
            g09.s(eo0Var, an.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(ume.a);
            setTranslationZ(an.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return hyg.d(48, 48.0f, (oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return hyg.d(48, 48.0f, (oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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

    @Override // ypd
    public final void updateColors() {
        RadialProgressView radialProgressView;
        ti9 ti9Var = this.c;
        if (ti9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        bqd bqdVar = this.e;
        if (!z2) {
            int i = fqd.I9;
            int u0 = fqd.u0(i, bqdVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                ti9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(fqd.u0(i, bqdVar));
            int u02 = fqd.u0(fqd.xi, bqdVar);
            int u03 = fqd.u0(fqd.zi, bqdVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                f3a g0 = fqd.g0(an.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            fqd.G1(this.w, u02, false);
            fqd.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = fqd.p8;
        int u04 = fqd.u0(i2, bqdVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            ti9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(fqd.u0(i2, bqdVar));
        ab5 ab5Var = this.n;
        if (ab5Var != null) {
            ab5Var.a(fqd.v0(null, fqd.X5, false));
        }
        fe1 fe1Var = this.s;
        if (fe1Var != null) {
            fe1Var.d();
        }
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        invalidate();
        int M = an.M(18.0f);
        int u05 = fqd.u0(fqd.c6, bqdVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                fqd.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = an.M(6.0f);
        f3a U = fqd.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public py4(Context context, bqd bqdVar) {
        this(bqdVar, context, false);
    }
}
