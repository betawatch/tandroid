// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i2a extends p1a implements j3c {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final kk7 F0;
    public final TL_iv.pageBlockTable c0;
    public final k3c d0;
    public final ArrayList e0;
    public final w6c[] f0;
    public final s2a g0;
    public final int h0;
    public final ArrayList i0;
    public final int j0;
    public final int k0;
    public int l0;
    public int m0;
    public final int n0;
    public int o0;
    public Paint p0;
    public Paint q0;
    public Paint r0;
    public Paint s0;
    public float t0;
    public int u0;
    public boolean v0;
    public s2a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public i2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(t2aVar, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new kk7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = cn.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        s2a s2aVar = null;
        k3c k3cVar = new k3c(a.b, this, null);
        this.d0 = k3cVar;
        k3cVar.setOrientation(0);
        k3cVar.setRowOrderPreserved(true);
        k3cVar.setDrawLines(pageblocktable.bordered);
        k3cVar.setStriped(pageblocktable.striped);
        k3cVar.setRtl(t2aVar.H());
        k3cVar.setFillWidth(false);
        k3cVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = cn.M(5.0f);
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            if (k3cVar.w != M || k3cVar.r != M2 || k3cVar.s != M3) {
                k3cVar.w = M;
                k3cVar.r = M2;
                k3cVar.s = M3;
                k3cVar.requestLayout();
            }
        }
        k3cVar.setMinimumCellHeight(cn.M(pageblocktable.compact ? 18.0f : 36.0f));
        if (pageblocktable.rows.isEmpty()) {
            i2 = 0;
        } else {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i3 = 0; i3 < pagetablerow.cells.size(); i3++) {
                int i4 = pagetablerow.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
        for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
            TL_iv.pageTableRow pagetablerow2 = pageblocktable.rows.get(i5);
            int i6 = 0;
            for (int i7 = 0; i7 < pagetablerow2.cells.size(); i7++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                i8 = i8 == 0 ? 1 : i8;
                int i9 = pagetablecell.rowspan;
                i9 = i9 == 0 ? 1 : i9;
                TL_iv.RichText richText = pagetablecell.text;
                k3c k3cVar2 = this.d0;
                if (richText != null) {
                    k3cVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    k3cVar2.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        this.d0.setColumnCount(i2);
        this.d0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.d0.getMeasuredWidth();
        this.m0 = this.d0.getMeasuredHeight();
        this.n0 = Math.max(0, measuredWidth - this.j0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(t2a.w(richText2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            s2a s2aVar2 = new s2a(t2aVar, t2aVar.l(pageblocktable.title, t2a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = s2aVar2;
            s2aVar2.r = true;
            this.h0 = cn.M(9.0f) + s2aVar2.b.getHeight();
            s2aVar = s2aVar2;
        }
        int r = s2aVar != null ? s2aVar.r() : 0;
        boolean C = t2aVar.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            d3c e = this.d0.e(i11);
            c3c c3cVar = e.b;
            if (c3cVar instanceof s2a) {
                this.e0.add((s2a) c3cVar);
                this.i0.add(new h2a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        s2a s2aVar3 = this.g0;
        if (s2aVar3 != null) {
            arrayList.add(s2aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (w6c[]) arrayList.toArray(new w6c[0]);
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        return cn.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // p1a
    public final int K() {
        return L();
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.f0;
    }

    @Override // p1a
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // p1a
    public final void U() {
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s2a) obj).k(this.b0);
        }
    }

    @Override // p1a
    public final void W() {
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s2a) obj).h(this.b0);
        }
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            s2aVar.d(canvas, s2aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        t2a t2aVar = this.a;
        int i = t2aVar.S;
        b73 b73Var = t2aVar.z;
        float f = -i;
        int i2 = t2aVar.C + t2aVar.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, j38.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            k3cVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set(-t2aVar.S, 0.0f, cn.M(12.0f) + r2, this.m0);
        b73Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
        b73Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        d3c d3cVar = null;
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked == 1 || actionMasked == 3) {
                    boolean z = this.v0;
                    this.v0 = false;
                    if (z) {
                        b0(false);
                        if (actionMasked == 1 && (velocityTracker = this.D0) != null && this.E0 != null && this.b0 != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.D0.computeCurrentVelocity(1000, this.C0);
                            float f = -this.D0.getXVelocity();
                            if (Math.abs(f) > this.B0) {
                                this.E0.fling(this.o0, 0, (int) f, 0, 0, this.n0, 0, 0);
                                this.b0.postOnAnimation(this.F0);
                            }
                        }
                    }
                    if (!z && this.z0 && this.w0 != null) {
                        motionEvent.offsetLocation(-this.x0, -this.y0);
                        this.w0.t(motionEvent);
                        motionEvent.offsetLocation(this.x0, this.y0);
                    }
                    boolean z2 = this.z0;
                    this.z0 = false;
                    this.w0 = null;
                    VelocityTracker velocityTracker2 = this.D0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.D0 = null;
                    }
                    if (z || z2) {
                    }
                }
            }
            VelocityTracker velocityTracker3 = this.D0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.t0;
            if (!this.v0 && i > 0 && Math.abs(x) > this.A0) {
                this.v0 = true;
                b0(true);
                if (this.z0 && this.w0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.x0, -this.y0);
                    this.w0.t(obtain);
                    obtain.recycle();
                    this.z0 = false;
                }
            }
            if (!this.v0) {
                return this.z0;
            }
            int i2 = (int) (this.u0 - x);
            int i3 = i2 >= 0 ? i2 : 0;
            if (i3 <= i) {
                i = i3;
            }
            if (i != this.o0) {
                this.o0 = i;
                a0(this.Y, this.Z, this.a0);
                k0();
                return true;
            }
        }
        if (this.A0 == 0 && (view = this.b0) != null) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
            this.A0 = viewConfiguration.getScaledTouchSlop();
            this.B0 = viewConfiguration.getScaledMinimumFlingVelocity();
            this.C0 = viewConfiguration.getScaledMaximumFlingVelocity();
        }
        OverScroller overScroller = this.E0;
        if (overScroller == null && this.b0 != null) {
            overScroller = new OverScroller(this.b0.getContext());
            this.E0 = overScroller;
        }
        if (overScroller != null && !overScroller.isFinished()) {
            this.E0.forceFinished(true);
        }
        this.t0 = motionEvent.getX();
        motionEvent.getY();
        this.u0 = this.o0;
        this.v0 = false;
        VelocityTracker velocityTracker4 = this.D0;
        if (velocityTracker4 == null) {
            this.D0 = VelocityTracker.obtain();
        } else {
            velocityTracker4.clear();
        }
        this.D0.addMovement(motionEvent);
        this.w0 = null;
        this.z0 = false;
        int i4 = this.h0;
        s2a s2aVar = this.g0;
        if (s2aVar != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = s2aVar.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = s2aVar;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            k3c k3cVar = this.d0;
            int childCount = k3cVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                d3c e = k3cVar.e(i5);
                if (e.b instanceof s2a) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            d3cVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (d3cVar != null) {
                this.w0 = (s2a) d3cVar.b;
                this.x0 = d3cVar.b() - this.o0;
                this.y0 = d3cVar.c() + i4;
                this.w0.V.set(d3cVar.p - d3cVar.b(), d3cVar.q - d3cVar.c(), (d3cVar.p + d3cVar.k) - d3cVar.b(), (d3cVar.q + d3cVar.l) - d3cVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // p1a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        s2a s2aVar = this.g0;
        if (s2aVar != null) {
            s2aVar.c = (l0() + i) - s2aVar.n();
            s2aVar.d = i2;
            s2aVar.e = i3;
        }
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            d3c e = k3cVar.e(i4);
            c3c c3cVar = e.b;
            if (c3cVar instanceof s2a) {
                s2a s2aVar2 = (s2a) c3cVar;
                s2aVar2.c = ((e.b() + i) - this.o0) - s2aVar2.n();
                s2aVar2.d = e.c() + this.h0 + i2;
                s2aVar2.e = i3;
            }
        }
    }

    @Override // j3c
    public final c3c c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = t2a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        t2a t2aVar = this.a;
        s2a s2aVar = new s2a(t2aVar, t2aVar.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        s2aVar.r = true;
        return s2aVar;
    }

    @Override // j3c
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // j3c
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // j3c
    public final Paint getStripPaint() {
        j0();
        return this.s0;
    }

    public final void j0() {
        if (this.p0 == null) {
            Paint paint = new Paint(1);
            this.p0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.p0.setStrokeWidth(cn.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(cn.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        t2a t2aVar = this.a;
        int u0 = l8c.u0(t2aVar.D() ? l8c.dl : l8c.cl, t2aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(l8c.u0(t2aVar.D() ? l8c.bl : l8c.al, t2aVar.D));
        this.s0.setColor(167772160);
    }

    public final void k0() {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
            if (this.a.v && (this.b0.getParent() instanceof View)) {
                ((View) this.b0.getParent()).invalidate();
            }
        }
    }

    @Override // p1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        p1a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            s2a s2aVar = (s2a) arrayList.get(i);
            if (s2aVar != null && (staticLayout = s2aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        s2a s2aVar = this.g0;
        if (s2aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = s2aVar.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - s2aVar.f);
    }

    @Override // p1a
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // p1a
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        k3c k3cVar;
        int i2;
        int i3;
        b73 b73Var;
        s2a s2aVar;
        yn ynVar;
        yn ynVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        s2a s2aVar2 = this.g0;
        if (s2aVar2 == null || (ynVar2 = s2aVar2.I) == null || ynVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            co.drawAnimatedEmojis(canvas, s2aVar2.b, s2aVar2.I, 0.0f, s2aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        }
        canvas.translate(0.0f, this.h0);
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = z;
                break;
            }
            yn ynVar3 = ((s2a) arrayList.get(i4)).I;
            if (ynVar3 == null || ynVar3.a.isEmpty()) {
                i4++;
            } else {
                t2a t2aVar = this.a;
                int i5 = t2aVar.S;
                b73 b73Var2 = t2aVar.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0, j38.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                k3c k3cVar2 = this.d0;
                int childCount = k3cVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    c3c c3cVar = k3cVar2.e(i6).b;
                    if (!(c3cVar instanceof s2a) || (ynVar = (s2aVar = (s2a) c3cVar).I) == null || ynVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        k3cVar = k3cVar2;
                        i2 = childCount;
                        i3 = i6;
                        b73Var = b73Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        k3cVar = k3cVar2;
                        i2 = childCount;
                        i3 = i6;
                        b73Var = b73Var2;
                        i = saveLayerAlpha;
                        co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, s2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    b73Var2 = b73Var;
                    k3cVar2 = k3cVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                b73 b73Var3 = b73Var2;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-t2aVar.S, 0.0f, cn.M(12.0f) + r3, this.m0);
                b73Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
                b73Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // p1a
    public final void u(Canvas canvas) {
        h2a h2aVar;
        float f;
        int i;
        k3c k3cVar;
        int i2;
        int i3;
        pw7 pw7Var = this.O;
        if (pw7Var != null && pw7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && pw7Var.d((nw7) arrayList.get(0)) >= 0) {
                float c = pw7Var.c((nw7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                s2a s2aVar = this.g0;
                if (s2aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    s2aVar.d(canvas, s2aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                t2a t2aVar = this.a;
                int i4 = t2aVar.S;
                b73 b73Var = t2aVar.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                k3c k3cVar2 = this.d0;
                int childCount = k3cVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    d3c e = k3cVar2.e(i5);
                    if (i6 >= arrayList.size() || ((h2a) arrayList.get(i6)).b != e) {
                        h2aVar = null;
                    } else {
                        h2aVar = (h2a) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (h2aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (pw7Var.i(h2aVar)) {
                        if (pw7Var.g(h2aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof s2a) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((s2a) e.b).m(canvas, pw7Var.g(h2aVar) ? pw7Var.e : -1, pw7Var.g(h2aVar) ? pw7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = pw7Var.c(h2aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    k3cVar = k3cVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    k3cVar = k3cVar2;
                                    i3 = i5;
                                    i = saveLayerAlpha;
                                    i2 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f4), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                }
                                i5 = i3 + 1;
                                saveLayerAlpha = i;
                                f3 = f4;
                                i6 = i7;
                                f2 = f;
                                childCount = i2;
                                k3cVar2 = k3cVar;
                            }
                        }
                        i = saveLayerAlpha;
                        k3cVar = k3cVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        k3cVar2 = k3cVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    k3cVar = k3cVar2;
                    i2 = childCount;
                    i3 = i5;
                    f = f2;
                    i = saveLayerAlpha;
                    i5 = i3 + 1;
                    saveLayerAlpha = i;
                    f3 = f4;
                    i6 = i7;
                    f2 = f;
                    childCount = i2;
                    k3cVar2 = k3cVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-t2aVar.S, f5, cn.M(12.0f) + r3, this.m0);
                b73Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - cn.M(12.0f), 0.0f, ((t2aVar.C + t2aVar.T) - rect.left) - rect.right, this.m0);
                b73Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // p1a
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        Rect rect = this.b;
        s2a s2aVar = this.g0;
        if (s2aVar != null && s2aVar.o(characterStyle, h1aVar)) {
            h1aVar.e = (l0() + rect.left) - s2aVar.n();
            h1aVar.f = i + rect.top;
            return true;
        }
        k3c k3cVar = this.d0;
        int childCount = k3cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c3c c3cVar = k3cVar.e(i2).b;
            if (c3cVar instanceof s2a) {
                if (((s2a) c3cVar).o(characterStyle, h1aVar)) {
                    h1aVar.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    h1aVar.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // j3c
    public final void j(c3c c3cVar, int i) {
    }
}
