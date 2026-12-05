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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class at4 extends FrameLayout implements sa4, evb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final dn0 a;
    public final dn0 b;
    public final x89 c;
    public final RadialProgressView d;
    public final hvb e;
    public ArrayList f;
    public final boolean h;
    public final h35 n;
    public final hm0 r;
    public final jc1 s;
    public fg0 w;
    public int x;
    public boolean y;

    public at4(hvb hvbVar, Context context, boolean z) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 380L, true);
        this.b = new dn0(1, this, j63Var, 380L, false);
        this.e = hvbVar;
        this.h = z;
        x89 x89Var = new x89(context);
        this.c = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(x89Var, j0f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, j0f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        x6f.a(this);
        if (z) {
            jc1 jc1Var = new jc1(lvb.h5, null);
            this.s = jc1Var;
            h35 h35Var = new h35();
            this.n = h35Var;
            hm0 hm0Var = new hm0(h35Var, h35Var, h35Var);
            this.r = hm0Var;
            hm0Var.q(jc1Var);
            float O = pl.O(0.4f);
            float O2 = pl.O(0.4f);
            gm0 gm0Var = hm0Var.S;
            gm0Var.i = O;
            gm0Var.j = O2;
            hm0Var.Q = null;
            xq8.r(hm0Var, pl.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(ppc.a);
            setTranslationZ(pl.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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

    @Override // evb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        x89 x89Var = this.c;
        if (x89Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        hvb hvbVar = this.e;
        if (!z2) {
            int i = lvb.O9;
            int v0 = lvb.v0(i, hvbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                x89Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(lvb.v0(i, hvbVar));
            int v02 = lvb.v0(lvb.Fi, hvbVar);
            int v03 = lvb.v0(lvb.Hi, hvbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                fg0 h0 = lvb.h0(pl.M(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            lvb.F1(this.w, v02, false);
            lvb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = lvb.v8;
        int v04 = lvb.v0(i2, hvbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            x89Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(lvb.v0(i2, hvbVar));
        h35 h35Var = this.n;
        if (h35Var != null) {
            h35Var.a(lvb.w0(null, lvb.d6, false));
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
        int v05 = lvb.v0(lvb.i6, hvbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                lvb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = pl.M(6.0f);
        fg0 W = lvb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }

    public at4(Context context, hvb hvbVar) {
        this(hvbVar, context, false);
    }
}
