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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class it4 extends FrameLayout implements ab4, fwb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final nn0 a;
    public final nn0 b;
    public final la9 c;
    public final RadialProgressView d;
    public final iwb e;
    public ArrayList f;
    public final boolean h;
    public final s45 n;
    public final qm0 r;
    public final tc1 s;
    public pg0 w;
    public int x;
    public boolean y;

    public it4(iwb iwbVar, Context context, boolean z) {
        super(context);
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, true);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.e = iwbVar;
        this.h = z;
        la9 la9Var = new la9(context);
        this.c = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(la9Var, k1f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, k1f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        w7f.a(this);
        if (z) {
            tc1 tc1Var = new tc1(nwb.h5, null);
            this.s = tc1Var;
            s45 s45Var = new s45();
            this.n = s45Var;
            qm0 qm0Var = new qm0(s45Var, s45Var, s45Var);
            this.r = qm0Var;
            qm0Var.q(tc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            pm0 pm0Var = qm0Var.T;
            pm0Var.i = O;
            pm0Var.j = O2;
            qm0Var.R = null;
            js8.r(qm0Var, bm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(qqc.a);
            setTranslationZ(bm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return k1f.d(48, 48.0f, (kh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return k1f.d(48, 48.0f, (kh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(bm.U1(0.4f, 1.0f, f));
        view.setScaleY(bm.U1(0.4f, 1.0f, f));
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.draw(canvas);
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setBounds(0, 0, i, i2);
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * bm.M(this.h ? 64.0f : 40.0f));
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

    @Override // fwb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        la9 la9Var = this.c;
        if (la9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        iwb iwbVar = this.e;
        if (!z2) {
            int i = nwb.O9;
            int w0 = nwb.w0(i, iwbVar);
            if (w0 != this.x || !this.y) {
                this.x = w0;
                this.y = true;
                la9Var.setColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(nwb.w0(i, iwbVar));
            int w02 = nwb.w0(nwb.Di, iwbVar);
            int w03 = nwb.w0(nwb.Fi, iwbVar);
            if (!z) {
                this.E = w02;
                this.F = w03;
                pg0 h0 = nwb.h0(bm.M(48.0f), w02, w03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (w02 == this.E && w03 == this.F) {
                return;
            }
            this.E = w02;
            this.F = w03;
            nwb.H1(this.w, w02, false);
            nwb.H1(this.w, w03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = nwb.v8;
        int w04 = nwb.w0(i2, iwbVar);
        if (w04 != this.x || !this.y) {
            this.x = w04;
            this.y = true;
            la9Var.setColorFilter(w04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(nwb.w0(i2, iwbVar));
        s45 s45Var = this.n;
        if (s45Var != null) {
            s45Var.a(nwb.x0(null, nwb.d6, false));
        }
        tc1 tc1Var = this.s;
        if (tc1Var != null) {
            tc1Var.d();
        }
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        invalidate();
        int M = bm.M(18.0f);
        int w05 = nwb.w0(nwb.i6, iwbVar);
        if (z) {
            if (w05 != this.F) {
                this.F = w05;
                nwb.H1(this.w, w05, true);
                return;
            }
            return;
        }
        this.F = w05;
        int M2 = bm.M(6.0f);
        pg0 W = nwb.W(M, w05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }

    public it4(Context context, iwb iwbVar) {
        this(iwbVar, context, false);
    }
}
