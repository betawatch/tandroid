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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rs4 extends FrameLayout implements ta4, ptb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final cn0 a;
    public final cn0 b;
    public final o79 c;
    public final RadialProgressView d;
    public final stb e;
    public ArrayList f;
    public final boolean h;
    public final y25 n;
    public final gm0 r;
    public final ic1 s;
    public eg0 w;
    public int x;
    public boolean y;

    public rs4(stb stbVar, Context context, boolean z) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, true);
        this.b = new cn0(1, this, j63Var, 380L, false);
        this.e = stbVar;
        this.h = z;
        o79 o79Var = new o79(context);
        this.c = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(o79Var, tye.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(ol.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, tye.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        e5f.a(this);
        if (z) {
            ic1 ic1Var = new ic1(xtb.h5, null);
            this.s = ic1Var;
            y25 y25Var = new y25();
            this.n = y25Var;
            gm0 gm0Var = new gm0(y25Var, y25Var, y25Var);
            this.r = gm0Var;
            gm0Var.q(ic1Var);
            float O = ol.O(0.4f);
            float O2 = ol.O(0.4f);
            fm0 fm0Var = gm0Var.S;
            fm0Var.i = O;
            fm0Var.j = O2;
            gm0Var.Q = null;
            op8.r(gm0Var, ol.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(aoc.a);
            setTranslationZ(ol.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return tye.d(48, 48.0f, (pf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return tye.d(48, 48.0f, (pf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(ol.S1(0.4f, 1.0f, f));
        view.setScaleY(ol.S1(0.4f, 1.0f, f));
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

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * ol.M(this.h ? 64.0f : 40.0f));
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
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.draw(canvas);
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
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.setBounds(0, 0, i, i2);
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

    @Override // ptb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        o79 o79Var = this.c;
        if (o79Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        stb stbVar = this.e;
        if (!z2) {
            int i = xtb.O9;
            int v0 = xtb.v0(i, stbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                o79Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(xtb.v0(i, stbVar));
            int v02 = xtb.v0(xtb.Fi, stbVar);
            int v03 = xtb.v0(xtb.Hi, stbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                eg0 h0 = xtb.h0(ol.M(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            xtb.F1(this.w, v02, false);
            xtb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = xtb.v8;
        int v04 = xtb.v0(i2, stbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            o79Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(xtb.v0(i2, stbVar));
        y25 y25Var = this.n;
        if (y25Var != null) {
            y25Var.a(xtb.w0(null, xtb.d6, false));
        }
        ic1 ic1Var = this.s;
        if (ic1Var != null) {
            ic1Var.d();
        }
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        invalidate();
        int M = ol.M(18.0f);
        int v05 = xtb.v0(xtb.i6, stbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                xtb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = ol.M(6.0f);
        eg0 W = xtb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public rs4(Context context, stb stbVar) {
        this(stbVar, context, false);
    }
}
