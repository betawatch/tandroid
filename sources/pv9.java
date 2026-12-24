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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pv9 extends wu9 implements nvb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final ke7 C0;
    public final TL_iv.pageBlockTable Z;
    public final ovb a0;
    public final ArrayList b0;
    public final azb[] c0;
    public final zv9 d0;
    public final int e0;
    public final ArrayList f0;
    public final int g0;
    public final int h0;
    public int i0;
    public int j0;
    public final int k0;
    public int l0;
    public Paint m0;
    public Paint n0;
    public Paint o0;
    public Paint p0;
    public float q0;
    public int r0;
    public boolean s0;
    public zv9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public pv9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(aw9Var, rect, i);
        int i2;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new ke7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = bm.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        zv9 zv9Var = null;
        ovb ovbVar = new ovb(a.b, this, null);
        this.a0 = ovbVar;
        ovbVar.setOrientation(0);
        ovbVar.setRowOrderPreserved(true);
        ovbVar.setDrawLines(pageblocktable.bordered);
        ovbVar.setStriped(pageblocktable.striped);
        ovbVar.setRtl(aw9Var.H());
        ovbVar.setFillWidth(false);
        ovbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = bm.M(5.0f);
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            if (ovbVar.w != M || ovbVar.r != M2 || ovbVar.s != M3) {
                ovbVar.w = M;
                ovbVar.r = M2;
                ovbVar.s = M3;
                ovbVar.requestLayout();
            }
        }
        ovbVar.setMinimumCellHeight(bm.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                ovb ovbVar2 = this.a0;
                if (richText != null) {
                    ovbVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    ovbVar2.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        this.a0.setColumnCount(i2);
        this.a0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.a0.getMeasuredWidth();
        this.j0 = this.a0.getMeasuredHeight();
        this.k0 = Math.max(0, measuredWidth - this.g0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(aw9.w(richText2))) {
            this.d0 = null;
            this.e0 = 0;
        } else {
            zv9 zv9Var2 = new zv9(aw9Var, aw9Var.l(pageblocktable.title, aw9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = zv9Var2;
            zv9Var2.r = true;
            this.e0 = bm.M(9.0f) + zv9Var2.b.getHeight();
            zv9Var = zv9Var2;
        }
        int r = zv9Var != null ? zv9Var.r() : 0;
        boolean C = aw9Var.C();
        int i10 = this.g0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.h0 = max;
        this.i0 = max;
        for (int i11 = 0; i11 < this.a0.getChildCount(); i11++) {
            hvb e = this.a0.e(i11);
            gvb gvbVar = e.b;
            if (gvbVar instanceof zv9) {
                this.b0.add((zv9) gvbVar);
                this.f0.add(new ov9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        zv9 zv9Var3 = this.d0;
        if (zv9Var3 != null) {
            arrayList.add(zv9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (azb[]) arrayList.toArray(new azb[0]);
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return bm.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
    }

    @Override // wu9
    public final int K() {
        return L();
    }

    @Override // wu9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override // wu9
    public final azb[] M() {
        return this.c0;
    }

    @Override // wu9
    public final boolean R() {
        if (this.s0) {
            return true;
        }
        OverScroller overScroller = this.B0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // wu9
    public final void U() {
        zv9 zv9Var = this.d0;
        if (zv9Var != null) {
            zv9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zv9) obj).k(this.Y);
        }
    }

    @Override // wu9
    public final void W() {
        zv9 zv9Var = this.d0;
        if (zv9Var != null) {
            zv9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zv9) obj).h(this.Y);
        }
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        zv9 zv9Var = this.d0;
        if (zv9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            zv9Var.d(canvas, zv9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        aw9 aw9Var = this.a;
        int i = aw9Var.S;
        ue3 ue3Var = aw9Var.z;
        float f = -i;
        int i2 = aw9Var.C + aw9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.j0, xw7.d4, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        ovb ovbVar = this.a0;
        int childCount = ovbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ovbVar.e(i3).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set(-aw9Var.S, 0.0f, bm.M(12.0f) + r2, this.j0);
        ue3Var.q(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - bm.M(12.0f), 0.0f, ((aw9Var.C + aw9Var.T) - rect.left) - rect.right, this.j0);
        ue3Var.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.k0;
        hvb hvbVar = null;
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked == 1 || actionMasked == 3) {
                    boolean z = this.s0;
                    this.s0 = false;
                    if (z) {
                        b0(false);
                        if (actionMasked == 1 && (velocityTracker = this.A0) != null && this.B0 != null && this.Y != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.A0.computeCurrentVelocity(1000, this.z0);
                            float f = -this.A0.getXVelocity();
                            if (Math.abs(f) > this.y0) {
                                this.B0.fling(this.l0, 0, (int) f, 0, 0, this.k0, 0, 0);
                                this.Y.postOnAnimation(this.C0);
                            }
                        }
                    }
                    if (!z && this.w0 && this.t0 != null) {
                        motionEvent.offsetLocation(-this.u0, -this.v0);
                        this.t0.t(motionEvent);
                        motionEvent.offsetLocation(this.u0, this.v0);
                    }
                    boolean z2 = this.w0;
                    this.w0 = false;
                    this.t0 = null;
                    VelocityTracker velocityTracker2 = this.A0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.A0 = null;
                    }
                    if (z || z2) {
                    }
                }
            }
            VelocityTracker velocityTracker3 = this.A0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.q0;
            if (!this.s0 && i > 0 && Math.abs(x) > this.x0) {
                this.s0 = true;
                b0(true);
                if (this.w0 && this.t0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.u0, -this.v0);
                    this.t0.t(obtain);
                    obtain.recycle();
                    this.w0 = false;
                }
            }
            if (!this.s0) {
                return this.w0;
            }
            int i2 = (int) (this.r0 - x);
            int i3 = i2 >= 0 ? i2 : 0;
            if (i3 <= i) {
                i = i3;
            }
            if (i != this.l0) {
                this.l0 = i;
                a0(this.V, this.W, this.X);
                k0();
                return true;
            }
        }
        if (this.x0 == 0 && (view = this.Y) != null) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
            this.x0 = viewConfiguration.getScaledTouchSlop();
            this.y0 = viewConfiguration.getScaledMinimumFlingVelocity();
            this.z0 = viewConfiguration.getScaledMaximumFlingVelocity();
        }
        OverScroller overScroller = this.B0;
        if (overScroller == null && this.Y != null) {
            overScroller = new OverScroller(this.Y.getContext());
            this.B0 = overScroller;
        }
        if (overScroller != null && !overScroller.isFinished()) {
            this.B0.forceFinished(true);
        }
        this.q0 = motionEvent.getX();
        motionEvent.getY();
        this.r0 = this.l0;
        this.s0 = false;
        VelocityTracker velocityTracker4 = this.A0;
        if (velocityTracker4 == null) {
            this.A0 = VelocityTracker.obtain();
        } else {
            velocityTracker4.clear();
        }
        this.A0.addMovement(motionEvent);
        this.t0 = null;
        this.w0 = false;
        int i4 = this.e0;
        zv9 zv9Var = this.d0;
        if (zv9Var != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = zv9Var.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.t0 = zv9Var;
                this.u0 = l0;
                this.v0 = 0.0f;
                this.w0 = true;
            }
        }
        if (!this.w0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.l0;
            float y = motionEvent.getY() - i4;
            ovb ovbVar = this.a0;
            int childCount = ovbVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                hvb e = ovbVar.e(i5);
                if (e.b instanceof zv9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            hvbVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (hvbVar != null) {
                this.t0 = (zv9) hvbVar.b;
                this.u0 = hvbVar.b() - this.l0;
                this.v0 = hvbVar.c() + i4;
                this.t0.S.set(hvbVar.p - hvbVar.b(), hvbVar.q - hvbVar.c(), (hvbVar.p + hvbVar.k) - hvbVar.b(), (hvbVar.q + hvbVar.l) - hvbVar.c());
                motionEvent.offsetLocation(-this.u0, -this.v0);
                this.w0 = this.t0.t(motionEvent);
                motionEvent.offsetLocation(this.u0, this.v0);
            }
        }
        return this.w0 || i > 0;
    }

    @Override // wu9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        zv9 zv9Var = this.d0;
        if (zv9Var != null) {
            zv9Var.c = (l0() + i) - zv9Var.n();
            zv9Var.d = i2;
            zv9Var.e = i3;
        }
        ovb ovbVar = this.a0;
        int childCount = ovbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            hvb e = ovbVar.e(i4);
            gvb gvbVar = e.b;
            if (gvbVar instanceof zv9) {
                zv9 zv9Var2 = (zv9) gvbVar;
                zv9Var2.c = ((e.b() + i) - this.l0) - zv9Var2.n();
                zv9Var2.d = e.c() + this.e0 + i2;
                zv9Var2.e = i3;
            }
        }
    }

    @Override // nvb
    public final gvb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = aw9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        aw9 aw9Var = this.a;
        zv9 zv9Var = new zv9(aw9Var, aw9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        zv9Var.r = true;
        return zv9Var;
    }

    @Override // nvb
    public final Paint getHeaderPaint() {
        j0();
        return this.o0;
    }

    @Override // nvb
    public final Paint getLinePaint() {
        j0();
        return this.m0;
    }

    @Override // nvb
    public final Paint getStripPaint() {
        j0();
        return this.p0;
    }

    public final void j0() {
        if (this.m0 == null) {
            Paint paint = new Paint(1);
            this.m0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.m0.setStrokeWidth(bm.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(bm.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        aw9 aw9Var = this.a;
        int u0 = p0c.u0(aw9Var.D() ? p0c.dl : p0c.cl, aw9Var.D);
        this.m0.setColor(u0);
        this.n0.setColor(u0);
        this.o0.setColor(p0c.u0(aw9Var.D() ? p0c.bl : p0c.al, aw9Var.D));
        this.p0.setColor(167772160);
    }

    public final void k0() {
        View view = this.Y;
        if (view != null) {
            view.invalidate();
            if (this.a.v && (this.Y.getParent() instanceof View)) {
                ((View) this.Y.getParent()).invalidate();
            }
        }
    }

    @Override // wu9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        wu9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i >= arrayList.size()) {
                return;
            }
            zv9 zv9Var = (zv9) arrayList.get(i);
            if (zv9Var != null && (staticLayout = zv9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        zv9 zv9Var = this.d0;
        if (zv9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = zv9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - zv9Var.f);
    }

    @Override // wu9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.f0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // wu9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        ovb ovbVar;
        int i2;
        int i3;
        ue3 ue3Var;
        zv9 zv9Var;
        xm xmVar;
        xm xmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        zv9 zv9Var2 = this.d0;
        if (zv9Var2 == null || (xmVar2 = zv9Var2.F) == null || xmVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            bn.drawAnimatedEmojis(canvas, zv9Var2.b, zv9Var2.F, 0.0f, zv9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        }
        canvas.translate(0.0f, this.e0);
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = z;
                break;
            }
            xm xmVar3 = ((zv9) arrayList.get(i4)).F;
            if (xmVar3 == null || xmVar3.a.isEmpty()) {
                i4++;
            } else {
                aw9 aw9Var = this.a;
                int i5 = aw9Var.S;
                ue3 ue3Var2 = aw9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((aw9Var.C + aw9Var.T) - rect.left) - rect.right, this.j0, xw7.d4, 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                ovb ovbVar2 = this.a0;
                int childCount = ovbVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    gvb gvbVar = ovbVar2.e(i6).b;
                    if (!(gvbVar instanceof zv9) || (xmVar = (zv9Var = (zv9) gvbVar).F) == null || xmVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        ovbVar = ovbVar2;
                        i2 = childCount;
                        i3 = i6;
                        ue3Var = ue3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        ovbVar = ovbVar2;
                        i2 = childCount;
                        i3 = i6;
                        ue3Var = ue3Var2;
                        i = saveLayerAlpha;
                        bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, zv9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    ue3Var2 = ue3Var;
                    ovbVar2 = ovbVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                ue3 ue3Var3 = ue3Var2;
                canvas.restore();
                RectF rectF = bm.P;
                rectF.set(-aw9Var.S, 0.0f, bm.M(12.0f) + r3, this.j0);
                ue3Var3.q(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - bm.M(12.0f), 0.0f, ((aw9Var.C + aw9Var.T) - rect.left) - rect.right, this.j0);
                ue3Var3.q(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // wu9
    public final void u(Canvas canvas) {
        ov9 ov9Var;
        float f;
        int i;
        ovb ovbVar;
        int i2;
        int i3;
        lq7 lq7Var = this.L;
        if (lq7Var != null && lq7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && lq7Var.d((jq7) arrayList.get(0)) >= 0) {
                float c = lq7Var.c((jq7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                zv9 zv9Var = this.d0;
                if (zv9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    zv9Var.d(canvas, zv9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                aw9 aw9Var = this.a;
                int i4 = aw9Var.S;
                ue3 ue3Var = aw9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((aw9Var.C + aw9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                ovb ovbVar2 = this.a0;
                int childCount = ovbVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    hvb e = ovbVar2.e(i5);
                    if (i6 >= arrayList.size() || ((ov9) arrayList.get(i6)).b != e) {
                        ov9Var = null;
                    } else {
                        ov9Var = (ov9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (ov9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (lq7Var.i(ov9Var)) {
                        if (lq7Var.g(ov9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof zv9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((zv9) e.b).m(canvas, lq7Var.g(ov9Var) ? lq7Var.e : -1, lq7Var.g(ov9Var) ? lq7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = lq7Var.c(ov9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    ovbVar = ovbVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.Y, false);
                                } else {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    ovbVar = ovbVar2;
                                    i3 = i5;
                                    i = saveLayerAlpha;
                                    i2 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f4), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                }
                                i5 = i3 + 1;
                                saveLayerAlpha = i;
                                f3 = f4;
                                i6 = i7;
                                f2 = f;
                                childCount = i2;
                                ovbVar2 = ovbVar;
                            }
                        }
                        i = saveLayerAlpha;
                        ovbVar = ovbVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        ovbVar2 = ovbVar;
                    } else {
                        e.a(canvas, this.Y, false);
                    }
                    ovbVar = ovbVar2;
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
                    ovbVar2 = ovbVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = bm.P;
                rectF.set(-aw9Var.S, f5, bm.M(12.0f) + r3, this.j0);
                ue3Var.q(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - bm.M(12.0f), 0.0f, ((aw9Var.C + aw9Var.T) - rect.left) - rect.right, this.j0);
                ue3Var.q(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // wu9
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        Rect rect = this.b;
        zv9 zv9Var = this.d0;
        if (zv9Var != null && zv9Var.o(characterStyle, ou9Var)) {
            ou9Var.e = (l0() + rect.left) - zv9Var.n();
            ou9Var.f = i + rect.top;
            return true;
        }
        ovb ovbVar = this.a0;
        int childCount = ovbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            gvb gvbVar = ovbVar.e(i2).b;
            if (gvbVar instanceof zv9) {
                if (((zv9) gvbVar).o(characterStyle, ou9Var)) {
                    ou9Var.e = ((r6.b() + rect.left) - this.l0) - r7.n();
                    ou9Var.f = r6.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // nvb
    public final void k(gvb gvbVar, int i) {
    }
}
