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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qu4 extends FrameLayout implements kc4, tie {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fo0 a;
    public final fo0 b;
    public final sa9 c;
    public final RadialProgressView d;
    public final wie e;
    public ArrayList f;
    public final boolean h;
    public final z65 n;
    public final in0 r;
    public final yc1 s;
    public wu9 w;
    public int x;
    public boolean y;

    public qu4(wie wieVar, Context context, boolean z) {
        super(context);
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, true);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.e = wieVar;
        this.h = z;
        sa9 sa9Var = new sa9(context);
        this.c = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(sa9Var, nqh.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, nqh.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        cxh.a(this);
        if (z) {
            yc1 yc1Var = new yc1(aje.b5, null);
            this.s = yc1Var;
            z65 z65Var = new z65();
            this.n = z65Var;
            in0 in0Var = new in0(z65Var, z65Var, z65Var);
            this.r = in0Var;
            in0Var.q(yc1Var);
            float O = nm.O(0.4f);
            float O2 = nm.O(0.4f);
            hn0 hn0Var = in0Var.V;
            hn0Var.i = O;
            hn0Var.j = O2;
            in0Var.T = null;
            vs8.s(in0Var, nm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(xef.a);
            setTranslationZ(nm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return nqh.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return nqh.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(nm.V1(0.4f, 1.0f, f));
        view.setScaleY(nm.V1(0.4f, 1.0f, f));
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

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * nm.M(this.h ? 64.0f : 40.0f));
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.draw(canvas);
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setBounds(0, 0, i, i2);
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

    @Override // tie
    public final void updateColors() {
        RadialProgressView radialProgressView;
        sa9 sa9Var = this.c;
        if (sa9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        wie wieVar = this.e;
        if (!z2) {
            int i = aje.I9;
            int u0 = aje.u0(i, wieVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                sa9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(aje.u0(i, wieVar));
            int u02 = aje.u0(aje.xi, wieVar);
            int u03 = aje.u0(aje.zi, wieVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                wu9 g0 = aje.g0(nm.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            aje.G1(this.w, u02, false);
            aje.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = aje.p8;
        int u04 = aje.u0(i2, wieVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            sa9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(aje.u0(i2, wieVar));
        z65 z65Var = this.n;
        if (z65Var != null) {
            z65Var.a(aje.v0(null, aje.X5, false));
        }
        yc1 yc1Var = this.s;
        if (yc1Var != null) {
            yc1Var.d();
        }
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        invalidate();
        int M = nm.M(18.0f);
        int u05 = aje.u0(aje.c6, wieVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                aje.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = nm.M(6.0f);
        wu9 U = aje.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    public qu4(Context context, wie wieVar) {
        this(wieVar, context, false);
    }
}
