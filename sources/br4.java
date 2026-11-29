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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class br4 extends FrameLayout implements v94, tqb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final fn0 a;
    public final fn0 b;
    public final t49 c;
    public final RadialProgressView d;
    public final wqb e;
    public ArrayList f;
    public final boolean h;
    public final h15 n;
    public final jm0 r;
    public final kc1 s;
    public hg0 w;
    public int x;
    public boolean y;

    public br4(wqb wqbVar, Context context, boolean z) {
        super(context);
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, true);
        this.b = new fn0(1, this, r53Var, 380L, false);
        this.e = wqbVar;
        this.h = z;
        t49 t49Var = new t49(context);
        this.c = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(t49Var, dve.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(hm.L(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, dve.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        s1f.a(this);
        if (z) {
            kc1 kc1Var = new kc1(brb.h5, null);
            this.s = kc1Var;
            h15 h15Var = new h15();
            this.n = h15Var;
            jm0 jm0Var = new jm0(h15Var, h15Var, h15Var);
            this.r = jm0Var;
            jm0Var.q(kc1Var);
            float N = hm.N(0.4f);
            float N2 = hm.N(0.4f);
            im0 im0Var = jm0Var.S;
            im0Var.i = N;
            im0Var.j = N2;
            jm0Var.Q = null;
            um8.r(jm0Var, hm.L(18.0f), 5.66f);
        } else {
            setOutlineProvider(blc.a);
            setTranslationZ(hm.N(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return dve.d(48, 48.0f, (nd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return dve.d(48, 48.0f, (nd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(hm.R1(0.4f, 1.0f, f));
        view.setScaleY(hm.R1(0.4f, 1.0f, f));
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

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * hm.L(this.h ? 64.0f : 40.0f));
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
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.draw(canvas);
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
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.setBounds(0, 0, i, i2);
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

    @Override // tqb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        t49 t49Var = this.c;
        if (t49Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        wqb wqbVar = this.e;
        if (!z2) {
            int i = brb.O9;
            int v0 = brb.v0(i, wqbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                t49Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(brb.v0(i, wqbVar));
            int v02 = brb.v0(brb.Fi, wqbVar);
            int v03 = brb.v0(brb.Hi, wqbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                hg0 h0 = brb.h0(hm.L(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            brb.F1(this.w, v02, false);
            brb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = brb.v8;
        int v04 = brb.v0(i2, wqbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            t49Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(brb.v0(i2, wqbVar));
        h15 h15Var = this.n;
        if (h15Var != null) {
            h15Var.a(brb.w0(null, brb.d6, false));
        }
        kc1 kc1Var = this.s;
        if (kc1Var != null) {
            kc1Var.d();
        }
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        invalidate();
        int L = hm.L(18.0f);
        int v05 = brb.v0(brb.i6, wqbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                brb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int L2 = hm.L(6.0f);
        hg0 W = brb.W(L, v05, L2, L2, L2, L2);
        this.w = W;
        setBackground(W);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }

    public br4(Context context, wqb wqbVar) {
        this(wqbVar, context, false);
    }
}
