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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h1a extends o0a implements d2c {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final vj7 F0;
    public final TL_iv.pageBlockTable c0;
    public final e2c d0;
    public final ArrayList e0;
    public final p5c[] f0;
    public final r1a g0;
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
    public r1a w0;
    public float x0;
    public float y0;
    public boolean z0;

    public h1a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(s1aVar, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new vj7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = cn.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        r1a r1aVar = null;
        e2c e2cVar = new e2c(a.b, this, null);
        this.d0 = e2cVar;
        e2cVar.setOrientation(0);
        e2cVar.setRowOrderPreserved(true);
        e2cVar.setDrawLines(pageblocktable.bordered);
        e2cVar.setStriped(pageblocktable.striped);
        e2cVar.setRtl(s1aVar.H());
        e2cVar.setFillWidth(false);
        e2cVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = cn.M(5.0f);
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            if (e2cVar.w != M || e2cVar.r != M2 || e2cVar.s != M3) {
                e2cVar.w = M;
                e2cVar.r = M2;
                e2cVar.s = M3;
                e2cVar.requestLayout();
            }
        }
        e2cVar.setMinimumCellHeight(cn.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                e2c e2cVar2 = this.d0;
                if (richText != null) {
                    e2cVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    e2cVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(s1a.w(richText2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            r1a r1aVar2 = new r1a(s1aVar, s1aVar.l(pageblocktable.title, s1a.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = r1aVar2;
            r1aVar2.r = true;
            this.h0 = cn.M(9.0f) + r1aVar2.b.getHeight();
            r1aVar = r1aVar2;
        }
        int r = r1aVar != null ? r1aVar.r() : 0;
        boolean C = s1aVar.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            x1c e = this.d0.e(i11);
            w1c w1cVar = e.b;
            if (w1cVar instanceof r1a) {
                this.e0.add((r1a) w1cVar);
                this.i0.add(new g1a(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        r1a r1aVar3 = this.g0;
        if (r1aVar3 != null) {
            arrayList.add(r1aVar3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (p5c[]) arrayList.toArray(new p5c[0]);
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        return cn.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // o0a
    public final int K() {
        return L();
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // o0a
    public final p5c[] M() {
        return this.f0;
    }

    @Override // o0a
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // o0a
    public final void U() {
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r1a) obj).k(this.b0);
        }
    }

    @Override // o0a
    public final void W() {
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r1a) obj).h(this.b0);
        }
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            r1aVar.d(canvas, r1aVar.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        s1a s1aVar = this.a;
        int i = s1aVar.S;
        z63 z63Var = s1aVar.z;
        float f = -i;
        int i2 = s1aVar.C + s1aVar.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, v28.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            e2cVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set(-s1aVar.S, 0.0f, cn.M(12.0f) + r2, this.m0);
        z63Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
        z63Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        x1c x1cVar = null;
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
        r1a r1aVar = this.g0;
        if (r1aVar != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = r1aVar.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = r1aVar;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            e2c e2cVar = this.d0;
            int childCount = e2cVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                x1c e = e2cVar.e(i5);
                if (e.b instanceof r1a) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            x1cVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (x1cVar != null) {
                this.w0 = (r1a) x1cVar.b;
                this.x0 = x1cVar.b() - this.o0;
                this.y0 = x1cVar.c() + i4;
                this.w0.V.set(x1cVar.p - x1cVar.b(), x1cVar.q - x1cVar.c(), (x1cVar.p + x1cVar.k) - x1cVar.b(), (x1cVar.q + x1cVar.l) - x1cVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // o0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        r1a r1aVar = this.g0;
        if (r1aVar != null) {
            r1aVar.c = (l0() + i) - r1aVar.n();
            r1aVar.d = i2;
            r1aVar.e = i3;
        }
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            x1c e = e2cVar.e(i4);
            w1c w1cVar = e.b;
            if (w1cVar instanceof r1a) {
                r1a r1aVar2 = (r1a) w1cVar;
                r1aVar2.c = ((e.b() + i) - this.o0) - r1aVar2.n();
                r1aVar2.d = e.c() + this.h0 + i2;
                r1aVar2.e = i3;
            }
        }
    }

    @Override // d2c
    public final w1c c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = s1a.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        s1a s1aVar = this.a;
        r1a r1aVar = new r1a(s1aVar, s1aVar.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        r1aVar.r = true;
        return r1aVar;
    }

    @Override // d2c
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // d2c
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // d2c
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
        s1a s1aVar = this.a;
        int u0 = d7c.u0(s1aVar.D() ? d7c.dl : d7c.cl, s1aVar.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(d7c.u0(s1aVar.D() ? d7c.bl : d7c.al, s1aVar.D));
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

    @Override // o0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        o0a.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            r1a r1aVar = (r1a) arrayList.get(i);
            if (r1aVar != null && (staticLayout = r1aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        r1a r1aVar = this.g0;
        if (r1aVar == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = r1aVar.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - r1aVar.f);
    }

    @Override // o0a
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // o0a
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        e2c e2cVar;
        int i2;
        int i3;
        z63 z63Var;
        r1a r1aVar;
        yn ynVar;
        yn ynVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        r1a r1aVar2 = this.g0;
        if (r1aVar2 == null || (ynVar2 = r1aVar2.I) == null || ynVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            co.drawAnimatedEmojis(canvas, r1aVar2.b, r1aVar2.I, 0.0f, r1aVar2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            yn ynVar3 = ((r1a) arrayList.get(i4)).I;
            if (ynVar3 == null || ynVar3.a.isEmpty()) {
                i4++;
            } else {
                s1a s1aVar = this.a;
                int i5 = s1aVar.S;
                z63 z63Var2 = s1aVar.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0, v28.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                e2c e2cVar2 = this.d0;
                int childCount = e2cVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    w1c w1cVar = e2cVar2.e(i6).b;
                    if (!(w1cVar instanceof r1a) || (ynVar = (r1aVar = (r1a) w1cVar).I) == null || ynVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        e2cVar = e2cVar2;
                        i2 = childCount;
                        i3 = i6;
                        z63Var = z63Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        e2cVar = e2cVar2;
                        i2 = childCount;
                        i3 = i6;
                        z63Var = z63Var2;
                        i = saveLayerAlpha;
                        co.drawAnimatedEmojis(canvas, r1aVar.b, r1aVar.I, 0.0f, r1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    z63Var2 = z63Var;
                    e2cVar2 = e2cVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                z63 z63Var3 = z63Var2;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-s1aVar.S, 0.0f, cn.M(12.0f) + r3, this.m0);
                z63Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
                z63Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // o0a
    public final void u(Canvas canvas) {
        g1a g1aVar;
        float f;
        int i;
        e2c e2cVar;
        int i2;
        int i3;
        bw7 bw7Var = this.O;
        if (bw7Var != null && bw7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && bw7Var.d((zv7) arrayList.get(0)) >= 0) {
                float c = bw7Var.c((zv7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                r1a r1aVar = this.g0;
                if (r1aVar != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    r1aVar.d(canvas, r1aVar.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                s1a s1aVar = this.a;
                int i4 = s1aVar.S;
                z63 z63Var = s1aVar.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                e2c e2cVar2 = this.d0;
                int childCount = e2cVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    x1c e = e2cVar2.e(i5);
                    if (i6 >= arrayList.size() || ((g1a) arrayList.get(i6)).b != e) {
                        g1aVar = null;
                    } else {
                        g1aVar = (g1a) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (g1aVar == null) {
                        e.a(canvas, this.b0, true);
                    } else if (bw7Var.i(g1aVar)) {
                        if (bw7Var.g(g1aVar)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof r1a) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((r1a) e.b).m(canvas, bw7Var.g(g1aVar) ? bw7Var.e : -1, bw7Var.g(g1aVar) ? bw7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = bw7Var.c(g1aVar);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    e2cVar = e2cVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    e2cVar = e2cVar2;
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
                                e2cVar2 = e2cVar;
                            }
                        }
                        i = saveLayerAlpha;
                        e2cVar = e2cVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        e2cVar2 = e2cVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    e2cVar = e2cVar2;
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
                    e2cVar2 = e2cVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = cn.P;
                rectF.set(-s1aVar.S, f5, cn.M(12.0f) + r3, this.m0);
                z63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - cn.M(12.0f), 0.0f, ((s1aVar.C + s1aVar.T) - rect.left) - rect.right, this.m0);
                z63Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // o0a
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        Rect rect = this.b;
        r1a r1aVar = this.g0;
        if (r1aVar != null && r1aVar.o(characterStyle, g0aVar)) {
            g0aVar.e = (l0() + rect.left) - r1aVar.n();
            g0aVar.f = i + rect.top;
            return true;
        }
        e2c e2cVar = this.d0;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            w1c w1cVar = e2cVar.e(i2).b;
            if (w1cVar instanceof r1a) {
                if (((r1a) w1cVar).o(characterStyle, g0aVar)) {
                    g0aVar.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    g0aVar.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d2c
    public final void j(w1c w1cVar, int i) {
    }
}
