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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ct4 extends FrameLayout implements wa4, kvb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final in0 a;
    public final in0 b;
    public final g99 c;
    public final RadialProgressView d;
    public final nvb e;
    public ArrayList f;
    public final boolean h;
    public final n35 n;
    public final lm0 r;
    public final oc1 s;
    public kg0 w;
    public int x;
    public boolean y;

    public ct4(nvb nvbVar, Context context, boolean z) {
        super(context);
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, true);
        this.b = new in0(1, this, n63Var, 380L, false);
        this.e = nvbVar;
        this.h = z;
        g99 g99Var = new g99(context);
        this.c = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(g99Var, n0f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(ul.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, n0f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        b7f.a(this);
        if (z) {
            oc1 oc1Var = new oc1(svb.h5, null);
            this.s = oc1Var;
            n35 n35Var = new n35();
            this.n = n35Var;
            lm0 lm0Var = new lm0(n35Var, n35Var, n35Var);
            this.r = lm0Var;
            lm0Var.q(oc1Var);
            float O = ul.O(0.4f);
            float O2 = ul.O(0.4f);
            km0 km0Var = lm0Var.T;
            km0Var.i = O;
            km0Var.j = O2;
            lm0Var.R = null;
            er8.r(lm0Var, ul.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(wpc.a);
            setTranslationZ(ul.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return n0f.d(48, 48.0f, (fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return n0f.d(48, 48.0f, (fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(ul.T1(0.4f, 1.0f, f));
        view.setScaleY(ul.T1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.G != f) {
            this.I = true;
            super.setTranslationY(this.H + f);
            this.I = false;
            this.G = f;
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
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.b.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this.I ? super.getTranslationY() : this.H;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.setBounds(0, 0, i, i2);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * ul.M(this.h ? 64.0f : 40.0f));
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

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.H != f) {
            this.I = true;
            super.setTranslationY(this.G + f);
            this.I = false;
            this.H = f;
        }
    }

    @Override // kvb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        g99 g99Var = this.c;
        if (g99Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        nvb nvbVar = this.e;
        if (!z2) {
            int i = svb.O9;
            int w0 = svb.w0(i, nvbVar);
            if (w0 != this.x || !this.y) {
                this.x = w0;
                this.y = true;
                g99Var.setColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(svb.w0(i, nvbVar));
            int w02 = svb.w0(svb.Di, nvbVar);
            int w03 = svb.w0(svb.Fi, nvbVar);
            if (!z) {
                this.E = w02;
                this.F = w03;
                kg0 h0 = svb.h0(ul.M(48.0f), w02, w03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (w02 == this.E && w03 == this.F) {
                return;
            }
            this.E = w02;
            this.F = w03;
            svb.H1(this.w, w02, false);
            svb.H1(this.w, w03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = svb.v8;
        int w04 = svb.w0(i2, nvbVar);
        if (w04 != this.x || !this.y) {
            this.x = w04;
            this.y = true;
            g99Var.setColorFilter(w04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(svb.w0(i2, nvbVar));
        n35 n35Var = this.n;
        if (n35Var != null) {
            n35Var.a(svb.x0(null, svb.d6, false));
        }
        oc1 oc1Var = this.s;
        if (oc1Var != null) {
            oc1Var.d();
        }
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        invalidate();
        int M = ul.M(18.0f);
        int w05 = svb.w0(svb.i6, nvbVar);
        if (z) {
            if (w05 != this.F) {
                this.F = w05;
                svb.H1(this.w, w05, true);
                return;
            }
            return;
        }
        this.F = w05;
        int M2 = ul.M(6.0f);
        kg0 W = svb.W(M, w05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public ct4(Context context, nvb nvbVar) {
        this(nvbVar, context, false);
    }
}
