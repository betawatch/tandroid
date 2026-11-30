// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class h47 extends FrameLayout implements hq7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final hb6 L;
    public pta M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final d47 S;
    public jl0 T;
    private final Path U;
    public final RectF V;
    public final trb a;
    public final g47 b;
    public final yf2 c;
    public final a47 d;
    public final xx7 e;
    public final x37 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public e47 y;

    /* JADX WARN: Multi-variable type inference failed */
    public h47(Context context, long j, long j2, e eVar, trb trbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new hb6(this, (byte) 22);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new d47(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = trbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(hl.M(126.0f), hl.q.y * 0.22f);
        g47 g47Var = new g47(this, context, trbVar);
        this.b = g47Var;
        yf2 yf2Var = new yf2((byte) 3, this, false);
        this.c = yf2Var;
        yf2Var.i1(1);
        a47 a47Var = new a47(this);
        this.d = a47Var;
        a47Var.O = new b47(this);
        lc3 lc3Var = new lc3();
        lc3Var.c = (short) 150;
        lc3Var.e = (short) 150;
        lc3Var.f = (short) 150;
        lc3Var.g = (short) 150;
        lc3Var.d = (short) 150;
        lc3Var.o = v43.f;
        lc3Var.C = false;
        g47Var.setItemAnimator(lc3Var);
        g47Var.setClipToPadding(false);
        g47Var.setLayoutManager(yf2Var);
        x37 x37Var = new x37(context, j, j2, new c47(this, eVar), trbVar, h());
        this.f = x37Var;
        xx7 xx7Var = new xx7();
        xx7Var.d = null;
        xx7Var.f = false;
        wx7 wx7Var = new wx7(xx7Var, 0 == true ? 1 : 0);
        xx7Var.c = x37Var;
        x37Var.B(wx7Var);
        this.e = xx7Var;
        g47Var.setAdapter(xx7Var);
        g47Var.setTranslationY(hl.M(6.0f));
        addView(g47Var, rwe.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        a47 a47Var;
        x37 x37Var;
        g47 g47Var = this.b;
        if (g47Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        xx7 xx7Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, g47Var.getTranslationY() + (xx7Var.f ? xx7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, g47Var.getTranslationY() + (xx7Var.f ? xx7Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        jl0 jl0Var = this.T;
        if (jl0Var != null) {
            jl0Var.setBounds(0, ((int) this.n) - hl.M(5.0f), getMeasuredWidth(), hl.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.S.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (g47Var == null || (a47Var = this.d) == null || g47Var.getLayoutManager() != a47Var || (x37Var = this.f) == null || x37Var.S == null) {
                this.U.addRoundRect(rectF, hl.M(22.0f), hl.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(hl.M(2.0f), hl.M(2.0f));
                this.U.addRoundRect(rectF, hl.M(20.0f), hl.M(20.0f), Path.Direction.CW);
            }
            this.U.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        a47 a47Var;
        x37 x37Var;
        g47 g47Var = this.b;
        if (g47Var == null || this.c == null) {
            return;
        }
        boolean z = (g47Var == null || (a47Var = this.d) == null || g47Var.getLayoutManager() != a47Var || (x37Var = this.f) == null || x37Var.S == null) ? false : true;
        if (this.T == null) {
            g47Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = hl.M(z ? 7.0f : 5.0f);
        if (z) {
            i = hl.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        g47Var.setPadding(M, i, hl.M(f), z ? hl.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            hl.e0(this.b, new bm0((byte) 18));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        jl0 jl0Var = this.T;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        x37 x37Var = this.f;
        this.s = hl.M((((x37Var.N() || x37Var.S != null) && (x37Var.y0 || x37Var.B0 != null) && x37Var.I() == null && x37Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = hl.M(6.0f);
        float f = this.n;
        xx7 xx7Var = this.e;
        g47 g47Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, g47Var.getTranslationY() + (xx7Var.f ? xx7Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (g47Var.getLayoutManager() == this.d) {
                this.s += hl.M(2.0f);
                M += hl.M(2.0f);
            }
            float max = Math.max(0.0f, g47Var.getTranslationY() + (xx7Var.f ? xx7Var.e.getBottom() : 0)) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.O * getHeight());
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
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setShadowLayer(hl.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        paint2.setColor(num != null ? num.intValue() : xrb.v0(xrb.Je, this.a));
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
        RectF rectF = hl.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        fb9 layoutManager = this.b.getLayoutManager();
        yf2 yf2Var = this.c;
        return layoutManager == yf2Var && yf2Var.t;
    }

    public x37 getAdapter() {
        return this.f;
    }

    public e76 getCurrentLayoutManager() {
        fb9 layoutManager = this.b.getLayoutManager();
        yf2 yf2Var = this.c;
        return layoutManager == yf2Var ? yf2Var : this.d;
    }

    public g47 getListView() {
        return this.b;
    }

    public e76 getNeededLayoutManager() {
        x37 x37Var = this.f;
        return ((x37Var.N() || x37Var.S != null) && (x37Var.y0 || x37Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof o88;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                g47 g47Var = this.b;
                fb9 layoutManager = g47Var.getLayoutManager();
                yf2 yf2Var = this.c;
                if (layoutManager == yf2Var) {
                    yf2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    g47Var.setTranslationY(g ? -(this.w + hl.M(12.0f)) : g47Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        hb6 hb6Var = this.L;
        hl.r(hb6Var);
        pta ptaVar = this.M;
        if (ptaVar != null) {
            ptaVar.d();
        }
        e eVar = this.h;
        hl.e3(hb6Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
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

    public final void p(e47 e47Var) {
        this.y = e47Var;
        g47 listView = getListView();
        l0 l0Var = new l0(this, e47Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new a7(this, (byte) 10));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(jl0 jl0Var) {
        this.T = jl0Var;
        jl0Var.s(hl.M(22.0f));
        this.T.r(hl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        x37 x37Var = this.f;
        if (x37Var.n != j) {
            x37Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.I = z;
    }

    public void setOverrideColor(int i) {
        this.H = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.J = true;
            this.c.j1(z);
            x37 x37Var = this.f;
            if (x37Var.M0 != z) {
                x37Var.M0 = z;
                int i = x37Var.N0;
                if (i > 0) {
                    x37Var.g(0);
                }
                if (i > 1) {
                    x37Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void m() {
    }

    public void n(boolean z) {
    }
}
