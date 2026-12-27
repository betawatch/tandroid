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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c1a extends j0a implements fld {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final mj7 F0;
    public final TL_iv.pageBlockTable c0;
    public final gld d0;
    public final ArrayList e0;
    public final rod[] f0;
    public final m1a g0;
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
    public m1a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public c1a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(n1aVar, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new mj7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = an.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        m1a m1aVar = null;
        gld gldVar = new gld(a.b, this, null);
        this.d0 = gldVar;
        gldVar.setOrientation(0);
        gldVar.setRowOrderPreserved(true);
        gldVar.setDrawLines(pageblocktable.bordered);
        gldVar.setStriped(pageblocktable.striped);
        gldVar.setRtl(n1aVar.H());
        gldVar.setFillWidth(false);
        gldVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = an.M(5.0f);
            int M2 = an.M(5.0f);
            int M3 = an.M(5.0f);
            if (gldVar.w != M || gldVar.r != M2 || gldVar.s != M3) {
                gldVar.w = M;
                gldVar.r = M2;
                gldVar.s = M3;
                gldVar.requestLayout();
            }
        }
        gldVar.setMinimumCellHeight(an.M(pageblocktable.compact ? 18.0f : 36.0f));
        if (pageblocktable.rows.isEmpty()) {
            i2 = 0;
        } else {
            d5c d5cVar = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i3 = 0; i3 < d5cVar.cells.size(); i3++) {
                int i4 = d5cVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
        for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
            d5c d5cVar2 = pageblocktable.rows.get(i5);
            int i6 = 0;
            for (int i7 = 0; i7 < d5cVar2.cells.size(); i7++) {
                TL_iv.pageTableCell pagetablecell = d5cVar2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                i8 = i8 == 0 ? 1 : i8;
                int i9 = pagetablecell.rowspan;
                i9 = i9 == 0 ? 1 : i9;
                TL_iv.RichText richText = pagetablecell.text;
                gld gldVar2 = this.d0;
                if (richText != null) {
                    gldVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    gldVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(n1a.w(richText2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            m1a m1aVar2 = new m1a(n1aVar, n1aVar.l(pageblocktable.title, n1a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = m1aVar2;
            m1aVar2.r = true;
            this.h0 = an.M(9.0f) + m1aVar2.b.getHeight();
            m1aVar = m1aVar2;
        }
        int r = m1aVar != null ? m1aVar.r() : 0;
        boolean C = n1aVar.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            zkd e = this.d0.e(i11);
            ykd ykdVar = e.b;
            if (ykdVar instanceof m1a) {
                this.e0.add((m1a) ykdVar);
                this.i0.add(new b1a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        m1a m1aVar3 = this.g0;
        if (m1aVar3 != null) {
            arrayList.add(m1aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (rod[]) arrayList.toArray(new rod[0]);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return an.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        return L();
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.f0;
    }

    @Override // j0a
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // j0a
    public final void U() {
        m1a m1aVar = this.g0;
        if (m1aVar != null) {
            m1aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((m1a) obj).k(this.b0);
        }
    }

    @Override // j0a
    public final void W() {
        m1a m1aVar = this.g0;
        if (m1aVar != null) {
            m1aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((m1a) obj).h(this.b0);
        }
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        m1a m1aVar = this.g0;
        if (m1aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            m1aVar.d(canvas, m1aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        n1a n1aVar = this.a;
        int i = n1aVar.S;
        s63 s63Var = n1aVar.z;
        float f = -i;
        int i2 = n1aVar.C + n1aVar.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, q28.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        gld gldVar = this.d0;
        int childCount = gldVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            gldVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = an.P;
        rectF.set(-n1aVar.S, 0.0f, an.M(12.0f) + r2, this.m0);
        s63Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - an.M(12.0f), 0.0f, ((n1aVar.C + n1aVar.T) - rect.left) - rect.right, this.m0);
        s63Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        zkd zkdVar = null;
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
        m1a m1aVar = this.g0;
        if (m1aVar != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = m1aVar.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = m1aVar;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            gld gldVar = this.d0;
            int childCount = gldVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                zkd e = gldVar.e(i5);
                if (e.b instanceof m1a) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            zkdVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (zkdVar != null) {
                this.w0 = (m1a) zkdVar.b;
                this.x0 = zkdVar.b() - this.o0;
                this.y0 = zkdVar.c() + i4;
                this.w0.V.set(zkdVar.p - zkdVar.b(), zkdVar.q - zkdVar.c(), (zkdVar.p + zkdVar.k) - zkdVar.b(), (zkdVar.q + zkdVar.l) - zkdVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        m1a m1aVar = this.g0;
        if (m1aVar != null) {
            m1aVar.c = (l0() + i) - m1aVar.n();
            m1aVar.d = i2;
            m1aVar.e = i3;
        }
        gld gldVar = this.d0;
        int childCount = gldVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            zkd e = gldVar.e(i4);
            ykd ykdVar = e.b;
            if (ykdVar instanceof m1a) {
                m1a m1aVar2 = (m1a) ykdVar;
                m1aVar2.c = ((e.b() + i) - this.o0) - m1aVar2.n();
                m1aVar2.d = e.c() + this.h0 + i2;
                m1aVar2.e = i3;
            }
        }
    }

    @Override // fld
    public final ykd c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = n1a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        n1a n1aVar = this.a;
        m1a m1aVar = new m1a(n1aVar, n1aVar.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        m1aVar.r = true;
        return m1aVar;
    }

    @Override // fld
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // fld
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // fld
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
            this.p0.setStrokeWidth(an.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(an.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        n1a n1aVar = this.a;
        int u0 = fqd.u0(n1aVar.D() ? fqd.dl : fqd.cl, n1aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(fqd.u0(n1aVar.D() ? fqd.bl : fqd.al, n1aVar.D));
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

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        j0a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            m1a m1aVar = (m1a) arrayList.get(i);
            if (m1aVar != null && (staticLayout = m1aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        m1a m1aVar = this.g0;
        if (m1aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = m1aVar.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - m1aVar.f);
    }

    @Override // j0a
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // j0a
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        gld gldVar;
        int i2;
        int i3;
        s63 s63Var;
        m1a m1aVar;
        wn wnVar;
        wn wnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        m1a m1aVar2 = this.g0;
        if (m1aVar2 == null || (wnVar2 = m1aVar2.I) == null || wnVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            ao.drawAnimatedEmojis(canvas, m1aVar2.b, m1aVar2.I, 0.0f, m1aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            wn wnVar3 = ((m1a) arrayList.get(i4)).I;
            if (wnVar3 == null || wnVar3.a.isEmpty()) {
                i4++;
            } else {
                n1a n1aVar = this.a;
                int i5 = n1aVar.S;
                s63 s63Var2 = n1aVar.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((n1aVar.C + n1aVar.T) - rect.left) - rect.right, this.m0, q28.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                gld gldVar2 = this.d0;
                int childCount = gldVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    ykd ykdVar = gldVar2.e(i6).b;
                    if (!(ykdVar instanceof m1a) || (wnVar = (m1aVar = (m1a) ykdVar).I) == null || wnVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        gldVar = gldVar2;
                        i2 = childCount;
                        i3 = i6;
                        s63Var = s63Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        gldVar = gldVar2;
                        i2 = childCount;
                        i3 = i6;
                        s63Var = s63Var2;
                        i = saveLayerAlpha;
                        ao.drawAnimatedEmojis(canvas, m1aVar.b, m1aVar.I, 0.0f, m1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    s63Var2 = s63Var;
                    gldVar2 = gldVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                s63 s63Var3 = s63Var2;
                canvas.restore();
                RectF rectF = an.P;
                rectF.set(-n1aVar.S, 0.0f, an.M(12.0f) + r3, this.m0);
                s63Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - an.M(12.0f), 0.0f, ((n1aVar.C + n1aVar.T) - rect.left) - rect.right, this.m0);
                s63Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // j0a
    public final void u(Canvas canvas) {
        b1a b1aVar;
        float f;
        int i;
        gld gldVar;
        int i2;
        int i3;
        xv7 xv7Var = this.O;
        if (xv7Var != null && xv7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && xv7Var.d((vv7) arrayList.get(0)) >= 0) {
                float c = xv7Var.c((vv7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                m1a m1aVar = this.g0;
                if (m1aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    m1aVar.d(canvas, m1aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                n1a n1aVar = this.a;
                int i4 = n1aVar.S;
                s63 s63Var = n1aVar.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((n1aVar.C + n1aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                gld gldVar2 = this.d0;
                int childCount = gldVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    zkd e = gldVar2.e(i5);
                    if (i6 >= arrayList.size() || ((b1a) arrayList.get(i6)).b != e) {
                        b1aVar = null;
                    } else {
                        b1aVar = (b1a) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (b1aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (xv7Var.i(b1aVar)) {
                        if (xv7Var.g(b1aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof m1a) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((m1a) e.b).m(canvas, xv7Var.g(b1aVar) ? xv7Var.e : -1, xv7Var.g(b1aVar) ? xv7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = xv7Var.c(b1aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    gldVar = gldVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    gldVar = gldVar2;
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
                                gldVar2 = gldVar;
                            }
                        }
                        i = saveLayerAlpha;
                        gldVar = gldVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        gldVar2 = gldVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    gldVar = gldVar2;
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
                    gldVar2 = gldVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = an.P;
                rectF.set(-n1aVar.S, f5, an.M(12.0f) + r3, this.m0);
                s63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - an.M(12.0f), 0.0f, ((n1aVar.C + n1aVar.T) - rect.left) - rect.right, this.m0);
                s63Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // j0a
    public final boolean v(CharacterStyle characterStyle, int i, b0a b0aVar) {
        Rect rect = this.b;
        m1a m1aVar = this.g0;
        if (m1aVar != null && m1aVar.o(characterStyle, b0aVar)) {
            b0aVar.e = (l0() + rect.left) - m1aVar.n();
            b0aVar.f = i + rect.top;
            return true;
        }
        gld gldVar = this.d0;
        int childCount = gldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ykd ykdVar = gldVar.e(i2).b;
            if (ykdVar instanceof m1a) {
                if (((m1a) ykdVar).o(characterStyle, b0aVar)) {
                    b0aVar.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    b0aVar.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fld
    public final void j(ykd ykdVar, int i) {
    }
}
