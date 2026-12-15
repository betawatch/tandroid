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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class d87 extends FrameLayout implements kv7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final d86 L;
    public jza M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final z77 S;
    public rm0 T;
    private final Path U;
    public final RectF V;
    public final rxb a;
    public final c87 b;
    public final wh2 c;
    public final w77 d;
    public final b38 e;
    public final t77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public a87 y;

    public d87(Context context, long j, long j2, e eVar, rxb rxbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new d86(this, (byte) 28);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new z77(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = rxbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        c87 c87Var = new c87(this, context, rxbVar);
        this.b = c87Var;
        wh2 wh2Var = new wh2((byte) 3, this, false);
        this.c = wh2Var;
        wh2Var.i1(1);
        w77 w77Var = new w77(this);
        this.d = w77Var;
        w77Var.O = new x77(this);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 150;
        ve3Var.f = (short) 150;
        ve3Var.g = (short) 150;
        ve3Var.d = (short) 150;
        ve3Var.o = f73.f;
        ve3Var.C = false;
        c87Var.setItemAnimator(ve3Var);
        c87Var.setClipToPadding(false);
        c87Var.setLayoutManager(wh2Var);
        t77 t77Var = new t77(context, j, j2, new y77(this, eVar), rxbVar, h());
        this.f = t77Var;
        b38 b38Var = new b38();
        b38Var.d = null;
        b38Var.f = false;
        cc5 cc5Var = new cc5(b38Var, (byte) 1);
        b38Var.c = t77Var;
        t77Var.B(cc5Var);
        this.e = b38Var;
        c87Var.setAdapter(b38Var);
        c87Var.setTranslationY(bm.M(6.0f));
        addView(c87Var, x2f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        w77 w77Var;
        t77 t77Var;
        c87 c87Var = this.b;
        if (c87Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        b38 b38Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, c87Var.getTranslationY() + (b38Var.f ? b38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, c87Var.getTranslationY() + (b38Var.f ? b38Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        rm0 rm0Var = this.T;
        if (rm0Var != null) {
            rm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.T.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (c87Var == null || (w77Var = this.d) == null || c87Var.getLayoutManager() != w77Var || (t77Var = this.f) == null || t77Var.S == null) {
                this.U.addRoundRect(rectF, bm.M(22.0f), bm.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(bm.M(2.0f), bm.M(2.0f));
                this.U.addRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), Path.Direction.CW);
            }
            this.U.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        w77 w77Var;
        t77 t77Var;
        c87 c87Var = this.b;
        if (c87Var == null || this.c == null) {
            return;
        }
        boolean z = (c87Var == null || (w77Var = this.d) == null || c87Var.getLayoutManager() != w77Var || (t77Var = this.f) == null || t77Var.S == null) ? false : true;
        if (this.T == null) {
            c87Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = bm.M(z ? 7.0f : 5.0f);
        if (z) {
            i = bm.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        c87Var.setPadding(M, i, bm.M(f), z ? bm.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.n4) {
            bm.e0(this.b, new jn0((byte) 17));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        rm0 rm0Var = this.T;
        if (rm0Var != null) {
            rm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        t77 t77Var = this.f;
        this.s = bm.M((((t77Var.N() || t77Var.S != null) && (t77Var.y0 || t77Var.B0 != null) && t77Var.I() == null && t77Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        b38 b38Var = this.e;
        c87 c87Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, c87Var.getTranslationY() + (b38Var.f ? b38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (c87Var.getLayoutManager() == this.d) {
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            float max = Math.max(0.0f, c87Var.getTranslationY() + (b38Var.f ? b38Var.e.getBottom() : 0)) - this.s;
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
            paint.setShadowLayer(bm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        paint2.setColor(num != null ? num.intValue() : vxb.u0(vxb.De, this.a));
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
        RectF rectF = bm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        mg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        return layoutManager == wh2Var && wh2Var.t;
    }

    public t77 getAdapter() {
        return this.f;
    }

    public lb6 getCurrentLayoutManager() {
        mg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        return layoutManager == wh2Var ? wh2Var : this.d;
    }

    public c87 getListView() {
        return this.b;
    }

    public lb6 getNeededLayoutManager() {
        t77 t77Var = this.f;
        return ((t77Var.N() || t77Var.S != null) && (t77Var.y0 || t77Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof wd8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                c87 c87Var = this.b;
                mg9 layoutManager = c87Var.getLayoutManager();
                wh2 wh2Var = this.c;
                if (layoutManager == wh2Var) {
                    wh2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    c87Var.setTranslationY(g ? -(this.w + bm.M(12.0f)) : c87Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        d86 d86Var = this.L;
        bm.r(d86Var);
        jza jzaVar = this.M;
        if (jzaVar != null) {
            jzaVar.d();
        }
        e eVar = this.h;
        bm.g3(d86Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.e().n(this, ov7.n4);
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

    public final void p(a87 a87Var) {
        this.y = a87Var;
        c87 listView = getListView();
        l0 l0Var = new l0(this, a87Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 10));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(rm0 rm0Var) {
        this.T = rm0Var;
        rm0Var.s(bm.M(22.0f));
        this.T.r(bm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        t77 t77Var = this.f;
        if (t77Var.n != j) {
            t77Var.n = j;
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
            t77 t77Var = this.f;
            if (t77Var.M0 != z) {
                t77Var.M0 = z;
                int i = t77Var.N0;
                if (i > 0) {
                    t77Var.g(0);
                }
                if (i > 1) {
                    t77Var.g(i - 1);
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
