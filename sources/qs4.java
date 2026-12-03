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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qs4 extends FrameLayout implements sa4, otb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final cn0 a;
    public final cn0 b;
    public final n79 c;
    public final RadialProgressView d;
    public final rtb e;
    public ArrayList f;
    public final boolean h;
    public final x25 n;
    public final gm0 r;
    public final ic1 s;
    public eg0 w;
    public int x;
    public boolean y;

    public qs4(rtb rtbVar, Context context, boolean z) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, true);
        this.b = new cn0(1, this, j63Var, 380L, false);
        this.e = rtbVar;
        this.h = z;
        n79 n79Var = new n79(context);
        this.c = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(n79Var, sye.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(ol.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, sye.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        d5f.a(this);
        if (z) {
            ic1 ic1Var = new ic1(wtb.h5, null);
            this.s = ic1Var;
            x25 x25Var = new x25();
            this.n = x25Var;
            gm0 gm0Var = new gm0(x25Var, x25Var, x25Var);
            this.r = gm0Var;
            gm0Var.q(ic1Var);
            float O = ol.O(0.4f);
            float O2 = ol.O(0.4f);
            fm0 fm0Var = gm0Var.S;
            fm0Var.i = O;
            fm0Var.j = O2;
            gm0Var.Q = null;
            np8.r(gm0Var, ol.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(znc.a);
            setTranslationZ(ol.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return sye.d(48, 48.0f, (of6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return sye.d(48, 48.0f, (of6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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

    @Override // otb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        n79 n79Var = this.c;
        if (n79Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        rtb rtbVar = this.e;
        if (!z2) {
            int i = wtb.O9;
            int v0 = wtb.v0(i, rtbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                n79Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(wtb.v0(i, rtbVar));
            int v02 = wtb.v0(wtb.Fi, rtbVar);
            int v03 = wtb.v0(wtb.Hi, rtbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                eg0 h0 = wtb.h0(ol.M(48.0f), v02, v03);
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
        int v04 = wtb.v0(i2, rtbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            n79Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(wtb.v0(i2, rtbVar));
        x25 x25Var = this.n;
        if (x25Var != null) {
            x25Var.a(wtb.w0(null, wtb.d6, false));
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
        int v05 = wtb.v0(wtb.i6, rtbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                wtb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = ol.M(6.0f);
        eg0 W = wtb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }

    public qs4(Context context, rtb rtbVar) {
        this(rtbVar, context, false);
    }
}
