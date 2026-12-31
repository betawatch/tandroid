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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ds4 extends FrameLayout implements ka4, tue {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final zn0 a;
    public final zn0 b;
    public final d79 c;
    public final RadialProgressView d;
    public final wue e;
    public ArrayList f;
    public final boolean h;
    public final g45 n;
    public final cn0 r;
    public final kc1 s;
    public rq9 w;
    public int x;
    public boolean y;

    public ds4(wue wueVar, Context context, boolean z) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, true);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.e = wueVar;
        this.h = z;
        d79 d79Var = new d79(context);
        this.c = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(d79Var, g2i.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, g2i.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        u8i.a(this);
        if (z) {
            kc1 kc1Var = new kc1(ave.b5, null);
            this.s = kc1Var;
            g45 g45Var = new g45();
            this.n = g45Var;
            cn0 cn0Var = new cn0(g45Var, g45Var, g45Var);
            this.r = cn0Var;
            cn0Var.q(kc1Var);
            float O = pm.O(0.4f);
            float O2 = pm.O(0.4f);
            bn0 bn0Var = cn0Var.V;
            bn0Var.i = O;
            bn0Var.j = O2;
            cn0Var.T = null;
            qp8.s(cn0Var, pm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(yqf.a);
            setTranslationZ(pm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return g2i.d(48, 48.0f, (rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return g2i.d(48, 48.0f, (rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(pm.V1(0.4f, 1.0f, f));
        view.setScaleY(pm.V1(0.4f, 1.0f, f));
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

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * pm.M(this.h ? 64.0f : 40.0f));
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
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.draw(canvas);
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
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setBounds(0, 0, i, i2);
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

    @Override // tue
    public final void updateColors() {
        RadialProgressView radialProgressView;
        d79 d79Var = this.c;
        if (d79Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        wue wueVar = this.e;
        if (!z2) {
            int i = ave.I9;
            int u0 = ave.u0(i, wueVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                d79Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(ave.u0(i, wueVar));
            int u02 = ave.u0(ave.xi, wueVar);
            int u03 = ave.u0(ave.zi, wueVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                rq9 g0 = ave.g0(pm.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            ave.G1(this.w, u02, false);
            ave.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = ave.p8;
        int u04 = ave.u0(i2, wueVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            d79Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(ave.u0(i2, wueVar));
        g45 g45Var = this.n;
        if (g45Var != null) {
            g45Var.a(ave.v0(null, ave.X5, false));
        }
        kc1 kc1Var = this.s;
        if (kc1Var != null) {
            kc1Var.d();
        }
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        invalidate();
        int M = pm.M(18.0f);
        int u05 = ave.u0(ave.c6, wueVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                ave.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = pm.M(6.0f);
        rq9 U = ave.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    public ds4(Context context, wue wueVar) {
        this(wueVar, context, false);
    }
}
