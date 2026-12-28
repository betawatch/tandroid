// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class f87 extends FrameLayout implements uv7 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final av6 O;
    public xxa P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final c87 V;
    public in0 W;
    public final wie a;
    private final Path a0;
    public final e87 b;
    public final RectF b0;
    public final ih2 c;
    public final a87 d;
    public final o38 e;
    public final x77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public d87 y;

    public f87(Context context, long j, long j2, e eVar, wie wieVar) {
        super(context);
        this.H = new Rect();
        boolean z = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new av6(this, (byte) 6);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new c87(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = wieVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(nm.M(126.0f), nm.q.y * 0.22f);
        e87 e87Var = new e87(this, context, wieVar);
        this.b = e87Var;
        ih2 ih2Var = new ih2(this, (byte) 3, z);
        this.c = ih2Var;
        ih2Var.i1(1);
        a87 a87Var = new a87(this);
        this.d = a87Var;
        a87Var.O = new b87(this);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 150;
        qe3Var.f = (short) 150;
        qe3Var.g = (short) 150;
        qe3Var.d = (short) 150;
        qe3Var.o = h63.f;
        qe3Var.C = false;
        e87Var.setItemAnimator(qe3Var);
        e87Var.setClipToPadding(false);
        e87Var.setLayoutManager(ih2Var);
        x77 x77Var = new x77(context, j, j2, new jf4(this, eVar, z, (byte) 15), wieVar, h());
        this.f = x77Var;
        o38 o38Var = new o38();
        o38Var.d = null;
        o38Var.f = false;
        rd5 rd5Var = new rd5(o38Var, (byte) 1);
        o38Var.c = x77Var;
        x77Var.B(rd5Var);
        this.e = o38Var;
        e87Var.setAdapter(o38Var);
        e87Var.setTranslationY(nm.M(6.0f));
        addView(e87Var, nqh.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        a87 a87Var;
        x77 x77Var;
        e87 e87Var = this.b;
        if (e87Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        o38 o38Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, e87Var.getTranslationY() + (o38Var.f ? o38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, e87Var.getTranslationY() + (o38Var.f ? o38Var.e.getBottom() : 0)) - this.s, this.R * getHeight());
            this.r = getMeasuredHeight();
        }
        in0 in0Var = this.W;
        if (in0Var != null) {
            in0Var.setBounds(0, ((int) this.n) - nm.M(5.0f), getMeasuredWidth(), nm.M(5.0f) + ((int) this.r));
            this.a0.rewind();
            Rect rect = this.W.V.m;
            RectF rectF = this.b0;
            rectF.set(rect);
            if (e87Var == null || (a87Var = this.d) == null || e87Var.getLayoutManager() != a87Var || (x77Var = this.f) == null || x77Var.V == null) {
                this.a0.addRoundRect(rectF, nm.M(22.0f), nm.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(nm.M(2.0f), nm.M(2.0f));
                this.a0.addRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), Path.Direction.CW);
            }
            this.a0.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        a87 a87Var;
        x77 x77Var;
        e87 e87Var = this.b;
        if (e87Var == null || this.c == null) {
            return;
        }
        boolean z = (e87Var == null || (a87Var = this.d) == null || e87Var.getLayoutManager() != a87Var || (x77Var = this.f) == null || x77Var.V == null) ? false : true;
        if (this.W == null) {
            e87Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = nm.M(z ? 7.0f : 5.0f);
        if (z) {
            i = nm.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        e87Var.setPadding(M, i, nm.M(f), z ? nm.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            nm.e0(this.b, new ao0((byte) 17));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        in0 in0Var = this.W;
        if (in0Var != null) {
            in0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        x77 x77Var = this.f;
        this.s = nm.M((((x77Var.N() || x77Var.V != null) && (x77Var.B0 || x77Var.E0 != null) && x77Var.I() == null && x77Var.Y == null) ? 2 : 0) + 2);
        canvas.save();
        float M = nm.M(6.0f);
        float f = this.n;
        o38 o38Var = this.e;
        e87 e87Var = this.b;
        Rect rect = this.H;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, e87Var.getTranslationY() + (o38Var.f ? o38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(M, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (e87Var.getLayoutManager() == this.d) {
                this.s += nm.M(2.0f);
                M += nm.M(2.0f);
            }
            float max = Math.max(0.0f, e87Var.getTranslationY() + (o38Var.f ? o38Var.e.getBottom() : 0)) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.R * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(M, Math.abs(this.n));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.bottom += (int) min;
            }
        }
        if (Math.abs(f - this.n) > 0.1f) {
            i();
        }
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setShadowLayer(nm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        paint2.setColor(num != null ? num.intValue() : aje.u0(aje.De, this.a));
        f(canvas, rect, min);
        canvas.clipRect(rect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final float e() {
        if (getVisibility() == 0 && g()) {
            return this.r;
        }
        return 0.0f;
    }

    public void f(Canvas canvas, Rect rect, float f) {
        RectF rectF = nm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        vf9 layoutManager = this.b.getLayoutManager();
        ih2 ih2Var = this.c;
        return layoutManager == ih2Var && ih2Var.t;
    }

    public x77 getAdapter() {
        return this.f;
    }

    public tb6 getCurrentLayoutManager() {
        vf9 layoutManager = this.b.getLayoutManager();
        ih2 ih2Var = this.c;
        return layoutManager == ih2Var ? ih2Var : this.d;
    }

    public e87 getListView() {
        return this.b;
    }

    public tb6 getNeededLayoutManager() {
        x77 x77Var = this.f;
        return ((x77Var.N() || x77Var.V != null) && (x77Var.B0 || x77Var.E0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof xd8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                e87 e87Var = this.b;
                vf9 layoutManager = e87Var.getLayoutManager();
                ih2 ih2Var = this.c;
                if (layoutManager == ih2Var) {
                    ih2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    e87Var.setTranslationY(g ? -(this.w + nm.M(12.0f)) : e87Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        av6 av6Var = this.O;
        nm.r(av6Var);
        xxa xxaVar = this.P;
        if (xxaVar != null) {
            xxaVar.d();
        }
        e eVar = this.h;
        nm.i3(av6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    public final void p(d87 d87Var) {
        this.y = d87Var;
        e87 listView = getListView();
        k0 k0Var = new k0(this, d87Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new b7(this, (byte) 9));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(in0 in0Var) {
        this.W = in0Var;
        in0Var.s(nm.M(22.0f));
        this.W.r(nm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        x77 x77Var = this.f;
        if (x77Var.n != j) {
            x77Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.L = z;
    }

    public void setOverrideColor(int i) {
        this.K = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.M = true;
            this.c.j1(z);
            x77 x77Var = this.f;
            if (x77Var.P0 != z) {
                x77Var.P0 = z;
                int i = x77Var.Q0;
                if (i > 0) {
                    x77Var.g(0);
                }
                if (i > 1) {
                    x77Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void m() {
    }

    public void k(frb frbVar) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
