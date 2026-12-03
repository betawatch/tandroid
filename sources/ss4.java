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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ss4 extends FrameLayout implements ta4, ptb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final dn0 a;
    public final dn0 b;
    public final o79 c;
    public final RadialProgressView d;
    public final stb e;
    public ArrayList f;
    public final boolean h;
    public final z25 n;
    public final hm0 r;
    public final jc1 s;
    public fg0 w;
    public int x;
    public boolean y;

    public ss4(stb stbVar, Context context, boolean z) {
        super(context);
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, true);
        this.b = new dn0(1, this, k63Var, 380L, false);
        this.e = stbVar;
        this.h = z;
        o79 o79Var = new o79(context);
        this.c = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(o79Var, sye.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, sye.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        d5f.a(this);
        if (z) {
            jc1 jc1Var = new jc1(wtb.h5, null);
            this.s = jc1Var;
            z25 z25Var = new z25();
            this.n = z25Var;
            hm0 hm0Var = new hm0(z25Var, z25Var, z25Var);
            this.r = hm0Var;
            hm0Var.q(jc1Var);
            float O = pl.O(0.4f);
            float O2 = pl.O(0.4f);
            gm0 gm0Var = hm0Var.S;
            gm0Var.i = O;
            gm0Var.j = O2;
            hm0Var.Q = null;
            op8.r(hm0Var, pl.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(aoc.a);
            setTranslationZ(pl.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return sye.d(48, 48.0f, (qf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return sye.d(48, 48.0f, (qf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(pl.T1(0.4f, 1.0f, f));
        view.setScaleY(pl.T1(0.4f, 1.0f, f));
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
            setAdditionalTranslationY((1.0f - f) * pl.M(this.h ? 64.0f : 40.0f));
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
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.draw(canvas);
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
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setBounds(0, 0, i, i2);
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
            int i = wtb.O9;
            int v0 = wtb.v0(i, stbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                o79Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(wtb.v0(i, stbVar));
            int v02 = wtb.v0(wtb.Fi, stbVar);
            int v03 = wtb.v0(wtb.Hi, stbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                fg0 h0 = wtb.h0(pl.M(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            wtb.F1(this.w, v02, false);
            wtb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = wtb.v8;
        int v04 = wtb.v0(i2, stbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            o79Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(wtb.v0(i2, stbVar));
        z25 z25Var = this.n;
        if (z25Var != null) {
            z25Var.a(wtb.w0(null, wtb.d6, false));
        }
        jc1 jc1Var = this.s;
        if (jc1Var != null) {
            jc1Var.d();
        }
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        invalidate();
        int M = pl.M(18.0f);
        int v05 = wtb.v0(wtb.i6, stbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                wtb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = pl.M(6.0f);
        fg0 W = wtb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public ss4(Context context, stb stbVar) {
        this(stbVar, context, false);
    }
}
