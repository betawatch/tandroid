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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class pe7 extends FrameLayout implements m28 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final o47 O;
    public a8b P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final me7 V;
    public eo0 W;
    public final bqd a;
    private final Path a0;
    public final oe7 b;
    public final RectF b0;
    public final tj2 c;
    public final je7 d;
    public final ha8 e;
    public final ge7 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public ne7 y;

    public pe7(Context context, long j, long j2, e eVar, bqd bqdVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new o47(this, (byte) 4);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new me7(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = bqdVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(an.M(126.0f), an.q.y * 0.22f);
        oe7 oe7Var = new oe7(this, context, bqdVar);
        this.b = oe7Var;
        tj2 tj2Var = new tj2((byte) 3, this, false);
        this.c = tj2Var;
        tj2Var.i1(1);
        je7 je7Var = new je7(this);
        this.d = je7Var;
        je7Var.O = new ke7(this);
        kh3 kh3Var = new kh3();
        kh3Var.c = (short) 150;
        kh3Var.e = (short) 150;
        kh3Var.f = (short) 150;
        kh3Var.g = (short) 150;
        kh3Var.d = (short) 150;
        kh3Var.o = c93.f;
        kh3Var.C = false;
        oe7Var.setItemAnimator(kh3Var);
        oe7Var.setClipToPadding(false);
        oe7Var.setLayoutManager(tj2Var);
        ge7 ge7Var = new ge7(context, j, j2, new le7(this, eVar), bqdVar, h());
        this.f = ge7Var;
        ha8 ha8Var = new ha8();
        ha8Var.d = null;
        ha8Var.f = false;
        th5 th5Var = new th5(ha8Var, (byte) 1);
        ha8Var.c = ge7Var;
        ge7Var.B(th5Var);
        this.e = ha8Var;
        oe7Var.setAdapter(ha8Var);
        oe7Var.setTranslationY(an.M(6.0f));
        addView(oe7Var, hyg.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        je7 je7Var;
        ge7 ge7Var;
        oe7 oe7Var = this.b;
        if (oe7Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        ha8 ha8Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, oe7Var.getTranslationY() + (ha8Var.f ? ha8Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, oe7Var.getTranslationY() + (ha8Var.f ? ha8Var.e.getBottom() : 0)) - this.s, this.R * getHeight());
            this.r = getMeasuredHeight();
        }
        eo0 eo0Var = this.W;
        if (eo0Var != null) {
            eo0Var.setBounds(0, ((int) this.n) - an.M(5.0f), getMeasuredWidth(), an.M(5.0f) + ((int) this.r));
            this.a0.rewind();
            Rect rect = this.W.V.m;
            RectF rectF = this.b0;
            rectF.set(rect);
            if (oe7Var == null || (je7Var = this.d) == null || oe7Var.getLayoutManager() != je7Var || (ge7Var = this.f) == null || ge7Var.V == null) {
                this.a0.addRoundRect(rectF, an.M(22.0f), an.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(an.M(2.0f), an.M(2.0f));
                this.a0.addRoundRect(rectF, an.M(20.0f), an.M(20.0f), Path.Direction.CW);
            }
            this.a0.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        je7 je7Var;
        ge7 ge7Var;
        oe7 oe7Var = this.b;
        if (oe7Var == null || this.c == null) {
            return;
        }
        boolean z = (oe7Var == null || (je7Var = this.d) == null || oe7Var.getLayoutManager() != je7Var || (ge7Var = this.f) == null || ge7Var.V == null) ? false : true;
        if (this.W == null) {
            oe7Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = an.M(z ? 7.0f : 5.0f);
        if (z) {
            i = an.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        oe7Var.setPadding(M, i, an.M(f), z ? an.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            an.e0(this.b, new wo0((byte) 17));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        eo0 eo0Var = this.W;
        if (eo0Var != null) {
            eo0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        ge7 ge7Var = this.f;
        this.s = an.M((((ge7Var.N() || ge7Var.V != null) && (ge7Var.B0 || ge7Var.E0 != null) && ge7Var.I() == null && ge7Var.Y == null) ? 2 : 0) + 2);
        canvas.save();
        float M = an.M(6.0f);
        float f = this.n;
        ha8 ha8Var = this.e;
        oe7 oe7Var = this.b;
        Rect rect = this.H;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, oe7Var.getTranslationY() + (ha8Var.f ? ha8Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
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
            if (oe7Var.getLayoutManager() == this.d) {
                this.s += an.M(2.0f);
                M += an.M(2.0f);
            }
            float max = Math.max(0.0f, oe7Var.getTranslationY() + (ha8Var.f ? ha8Var.e.getBottom() : 0)) - this.s;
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
            paint.setShadowLayer(an.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        paint2.setColor(num != null ? num.intValue() : fqd.u0(fqd.De, this.a));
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
        RectF rectF = an.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        bo9 layoutManager = this.b.getLayoutManager();
        tj2 tj2Var = this.c;
        return layoutManager == tj2Var && tj2Var.t;
    }

    public ge7 getAdapter() {
        return this.f;
    }

    public vh6 getCurrentLayoutManager() {
        bo9 layoutManager = this.b.getLayoutManager();
        tj2 tj2Var = this.c;
        return layoutManager == tj2Var ? tj2Var : this.d;
    }

    public oe7 getListView() {
        return this.b;
    }

    public vh6 getNeededLayoutManager() {
        ge7 ge7Var = this.f;
        return ((ge7Var.N() || ge7Var.V != null) && (ge7Var.B0 || ge7Var.E0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof bl8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                oe7 oe7Var = this.b;
                bo9 layoutManager = oe7Var.getLayoutManager();
                tj2 tj2Var = this.c;
                if (layoutManager == tj2Var) {
                    tj2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    oe7Var.setTranslationY(g ? -(this.w + an.M(12.0f)) : oe7Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        o47 o47Var = this.O;
        an.r(o47Var);
        a8b a8bVar = this.P;
        if (a8bVar != null) {
            a8bVar.d();
        }
        e eVar = this.h;
        an.i3(o47Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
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

    public final void p(ne7 ne7Var) {
        this.y = ne7Var;
        oe7 listView = getListView();
        k0 k0Var = new k0(this, ne7Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 9));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(eo0 eo0Var) {
        this.W = eo0Var;
        eo0Var.s(an.M(22.0f));
        this.W.r(an.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        ge7 ge7Var = this.f;
        if (ge7Var.n != j) {
            ge7Var.n = j;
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
            ge7 ge7Var = this.f;
            if (ge7Var.P0 != z) {
                ge7Var.P0 = z;
                int i = ge7Var.Q0;
                if (i > 0) {
                    ge7Var.g(0);
                }
                if (i > 1) {
                    ge7Var.g(i - 1);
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

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
