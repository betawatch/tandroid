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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class g87 extends FrameLayout implements nv7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final f86 L;
    public mza M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final c87 S;
    public rm0 T;
    private final Path U;
    public final RectF V;
    public final yxb a;
    public final f87 b;
    public final wh2 c;
    public final z77 d;
    public final f38 e;
    public final w77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public d87 y;

    public g87(Context context, long j, long j2, e eVar, yxb yxbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new f86(this, (byte) 28);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new c87(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = yxbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        f87 f87Var = new f87(this, context, yxbVar);
        this.b = f87Var;
        wh2 wh2Var = new wh2((byte) 3, this, false);
        this.c = wh2Var;
        wh2Var.i1(1);
        z77 z77Var = new z77(this);
        this.d = z77Var;
        z77Var.O = new a87(this);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 150;
        ve3Var.f = (short) 150;
        ve3Var.g = (short) 150;
        ve3Var.d = (short) 150;
        ve3Var.o = f73.f;
        ve3Var.C = false;
        f87Var.setItemAnimator(ve3Var);
        f87Var.setClipToPadding(false);
        f87Var.setLayoutManager(wh2Var);
        w77 w77Var = new w77(context, j, j2, new b87(this, eVar), yxbVar, h());
        this.f = w77Var;
        f38 f38Var = new f38();
        f38Var.d = null;
        f38Var.f = false;
        ec5 ec5Var = new ec5(f38Var, (byte) 1);
        f38Var.c = w77Var;
        w77Var.B(ec5Var);
        this.e = f38Var;
        f87Var.setAdapter(f38Var);
        f87Var.setTranslationY(bm.M(6.0f));
        addView(f87Var, h3f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        z77 z77Var;
        w77 w77Var;
        f87 f87Var = this.b;
        if (f87Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        f38 f38Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, f87Var.getTranslationY() + (f38Var.f ? f38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, f87Var.getTranslationY() + (f38Var.f ? f38Var.e.getBottom() : 0)) - this.s, this.O * getHeight());
            this.r = getMeasuredHeight();
        }
        rm0 rm0Var = this.T;
        if (rm0Var != null) {
            rm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
            this.U.rewind();
            Rect rect = this.T.T.m;
            RectF rectF = this.V;
            rectF.set(rect);
            if (f87Var == null || (z77Var = this.d) == null || f87Var.getLayoutManager() != z77Var || (w77Var = this.f) == null || w77Var.S == null) {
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
        z77 z77Var;
        w77 w77Var;
        f87 f87Var = this.b;
        if (f87Var == null || this.c == null) {
            return;
        }
        boolean z = (f87Var == null || (z77Var = this.d) == null || f87Var.getLayoutManager() != z77Var || (w77Var = this.f) == null || w77Var.S == null) ? false : true;
        if (this.T == null) {
            f87Var.setPadding(0, 0, 0, 0);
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
        f87Var.setPadding(M, i, bm.M(f), z ? bm.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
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
        w77 w77Var = this.f;
        this.s = bm.M((((w77Var.N() || w77Var.S != null) && (w77Var.y0 || w77Var.B0 != null) && w77Var.I() == null && w77Var.V == null) ? 2 : 0) + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        f38 f38Var = this.e;
        f87 f87Var = this.b;
        Rect rect = this.E;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, f87Var.getTranslationY() + (f38Var.f ? f38Var.e.getTop() : getHeight())) + this.s, (1.0f - this.O) * getHeight());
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
            if (f87Var.getLayoutManager() == this.d) {
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            float max = Math.max(0.0f, f87Var.getTranslationY() + (f38Var.f ? f38Var.e.getBottom() : 0)) - this.s;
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
        paint2.setColor(num != null ? num.intValue() : cyb.u0(cyb.De, this.a));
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
        pg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        return layoutManager == wh2Var && wh2Var.t;
    }

    public w77 getAdapter() {
        return this.f;
    }

    public nb6 getCurrentLayoutManager() {
        pg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        return layoutManager == wh2Var ? wh2Var : this.d;
    }

    public f87 getListView() {
        return this.b;
    }

    public nb6 getNeededLayoutManager() {
        w77 w77Var = this.f;
        return ((w77Var.N() || w77Var.S != null) && (w77Var.y0 || w77Var.B0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof zd8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                f87 f87Var = this.b;
                pg9 layoutManager = f87Var.getLayoutManager();
                wh2 wh2Var = this.c;
                if (layoutManager == wh2Var) {
                    wh2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    f87Var.setTranslationY(g ? -(this.w + bm.M(12.0f)) : f87Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        f86 f86Var = this.L;
        bm.r(f86Var);
        mza mzaVar = this.M;
        if (mzaVar != null) {
            mzaVar.d();
        }
        e eVar = this.h;
        bm.g3(f86Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.n4);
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
        f87 listView = getListView();
        l0 l0Var = new l0(this, d87Var, (byte) 16);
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
        w77 w77Var = this.f;
        if (w77Var.n != j) {
            w77Var.n = j;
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
            w77 w77Var = this.f;
            if (w77Var.M0 != z) {
                w77Var.M0 = z;
                int i = w77Var.N0;
                if (i > 0) {
                    w77Var.g(0);
                }
                if (i > 1) {
                    w77Var.g(i - 1);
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
