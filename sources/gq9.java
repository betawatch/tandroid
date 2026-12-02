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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gq9 extends np9 implements vob {
    public VelocityTracker A0;
    public OverScroller B0;
    public final z87 C0;
    public final TL_iv.pageBlockTable Z;
    public final wob a0;
    public final ArrayList b0;
    public final jsb[] c0;
    public final qq9 d0;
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
    public qq9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public gq9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(rq9Var, rect, i);
        int i2;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new z87(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = ol.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        qq9 qq9Var = null;
        wob wobVar = new wob(a.b, this, null);
        this.a0 = wobVar;
        wobVar.setOrientation(0);
        wobVar.setRowOrderPreserved(true);
        wobVar.setDrawLines(pageblocktable.bordered);
        wobVar.setStriped(pageblocktable.striped);
        wobVar.setRtl(rq9Var.H());
        wobVar.setFillWidth(false);
        wobVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = ol.M(5.0f);
            int M2 = ol.M(5.0f);
            int M3 = ol.M(5.0f);
            if (wobVar.w != M || wobVar.r != M2 || wobVar.s != M3) {
                wobVar.w = M;
                wobVar.r = M2;
                wobVar.s = M3;
                wobVar.requestLayout();
            }
        }
        wobVar.setMinimumCellHeight(ol.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                wob wobVar2 = this.a0;
                if (richText != null) {
                    wobVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    wobVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(rq9.w(richText2))) {
            this.d0 = null;
            this.e0 = 0;
        } else {
            qq9 qq9Var2 = new qq9(rq9Var, rq9Var.l(pageblocktable.title, rq9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = qq9Var2;
            qq9Var2.r = true;
            this.e0 = ol.M(9.0f) + qq9Var2.b.getHeight();
            qq9Var = qq9Var2;
        }
        int r = qq9Var != null ? qq9Var.r() : 0;
        boolean C = rq9Var.C();
        int i10 = this.g0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.h0 = max;
        this.i0 = max;
        for (int i11 = 0; i11 < this.a0.getChildCount(); i11++) {
            pob e = this.a0.e(i11);
            oob oobVar = e.b;
            if (oobVar instanceof qq9) {
                this.b0.add((qq9) oobVar);
                this.f0.add(new fq9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        qq9 qq9Var3 = this.d0;
        if (qq9Var3 != null) {
            arrayList.add(qq9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (jsb[]) arrayList.toArray(new jsb[0]);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return ol.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
    }

    @Override // np9
    public final int K() {
        return L();
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override // np9
    public final jsb[] M() {
        return this.c0;
    }

    @Override // np9
    public final boolean R() {
        if (this.s0) {
            return true;
        }
        OverScroller overScroller = this.B0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // np9
    public final void U() {
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qq9) obj).k(this.Y);
        }
    }

    @Override // np9
    public final void W() {
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qq9) obj).h(this.Y);
        }
    }

    @Override // np9
    public final void X(Canvas canvas) {
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            qq9Var.d(canvas, qq9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        rq9 rq9Var = this.a;
        int i = rq9Var.S;
        no3 no3Var = rq9Var.z;
        float f = -i;
        int i2 = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.j0, es7.d4, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            wobVar.e(i3).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = ol.P;
        rectF.set(-rq9Var.S, 0.0f, ol.M(12.0f) + r2, this.j0);
        no3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - ol.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
        no3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.k0;
        pob pobVar = null;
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
                View view2 = this.Y;
                if (view2 != null) {
                    view2.invalidate();
                    return true;
                }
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
        qq9 qq9Var = this.d0;
        if (qq9Var != null && motionEvent.getY() < i4) {
            float k0 = k0();
            motionEvent.offsetLocation(-k0, 0.0f);
            boolean t = qq9Var.t(motionEvent);
            motionEvent.offsetLocation(k0, 0.0f);
            if (t) {
                this.t0 = qq9Var;
                this.u0 = k0;
                this.v0 = 0.0f;
                this.w0 = true;
            }
        }
        if (!this.w0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.l0;
            float y = motionEvent.getY() - i4;
            wob wobVar = this.a0;
            int childCount = wobVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                pob e = wobVar.e(i5);
                if (e.b instanceof qq9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            pobVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (pobVar != null) {
                this.t0 = (qq9) pobVar.b;
                this.u0 = pobVar.b() - this.l0;
                this.v0 = pobVar.c() + i4;
                this.t0.S.set(pobVar.p - pobVar.b(), pobVar.q - pobVar.c(), (pobVar.p + pobVar.k) - pobVar.b(), (pobVar.q + pobVar.l) - pobVar.c());
                motionEvent.offsetLocation(-this.u0, -this.v0);
                this.w0 = this.t0.t(motionEvent);
                motionEvent.offsetLocation(this.u0, this.v0);
            }
        }
        return this.w0 || i > 0;
    }

    @Override // np9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.c = (k0() + i) - qq9Var.n();
            qq9Var.d = i2;
            qq9Var.e = i3;
        }
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            pob e = wobVar.e(i4);
            oob oobVar = e.b;
            if (oobVar instanceof qq9) {
                qq9 qq9Var2 = (qq9) oobVar;
                qq9Var2.c = ((e.b() + i) - this.l0) - qq9Var2.n();
                qq9Var2.d = e.c() + this.e0 + i2;
                qq9Var2.e = i3;
            }
        }
    }

    @Override // vob
    public final oob c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = rq9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        rq9 rq9Var = this.a;
        qq9 qq9Var = new qq9(rq9Var, rq9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        qq9Var.r = true;
        return qq9Var;
    }

    @Override // vob
    public final Paint getHeaderPaint() {
        j0();
        return this.o0;
    }

    @Override // vob
    public final Paint getLinePaint() {
        j0();
        return this.m0;
    }

    @Override // vob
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
            this.m0.setStrokeWidth(ol.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(ol.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        rq9 rq9Var = this.a;
        int v0 = xtb.v0(rq9Var.D() ? xtb.ll : xtb.kl, rq9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        this.o0.setColor(xtb.v0(rq9Var.D() ? xtb.jl : xtb.il, rq9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        qq9 qq9Var = this.d0;
        if (qq9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = qq9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - qq9Var.f);
    }

    @Override // np9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        np9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i >= arrayList.size()) {
                return;
            }
            qq9 qq9Var = (qq9) arrayList.get(i);
            if (qq9Var != null && (staticLayout = qq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    @Override // np9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.f0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // np9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        wob wobVar;
        int i2;
        int i3;
        no3 no3Var;
        qq9 qq9Var;
        km kmVar;
        km kmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        qq9 qq9Var2 = this.d0;
        if (qq9Var2 == null || (kmVar2 = qq9Var2.F) == null || kmVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            om.drawAnimatedEmojis(canvas, qq9Var2.b, qq9Var2.F, 0.0f, qq9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            km kmVar3 = ((qq9) arrayList.get(i4)).F;
            if (kmVar3 == null || kmVar3.a.isEmpty()) {
                i4++;
            } else {
                rq9 rq9Var = this.a;
                int i5 = rq9Var.S;
                no3 no3Var2 = rq9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0, es7.d4, 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                wob wobVar2 = this.a0;
                int childCount = wobVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    oob oobVar = wobVar2.e(i6).b;
                    if (!(oobVar instanceof qq9) || (kmVar = (qq9Var = (qq9) oobVar).F) == null || kmVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        wobVar = wobVar2;
                        i2 = childCount;
                        i3 = i6;
                        no3Var = no3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        wobVar = wobVar2;
                        i2 = childCount;
                        i3 = i6;
                        no3Var = no3Var2;
                        i = saveLayerAlpha;
                        om.drawAnimatedEmojis(canvas, qq9Var.b, qq9Var.F, 0.0f, qq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    no3Var2 = no3Var;
                    wobVar2 = wobVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                no3 no3Var3 = no3Var2;
                canvas.restore();
                RectF rectF = ol.P;
                rectF.set(-rq9Var.S, 0.0f, ol.M(12.0f) + r3, this.j0);
                no3Var3.r(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - ol.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
                no3Var3.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // np9
    public final void u(Canvas canvas) {
        fq9 fq9Var;
        float f;
        int i;
        wob wobVar;
        int i2;
        int i3;
        wm7 wm7Var = this.L;
        if (wm7Var != null && wm7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && wm7Var.d((um7) arrayList.get(0)) >= 0) {
                float c = wm7Var.c((um7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                qq9 qq9Var = this.d0;
                if (qq9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    qq9Var.d(canvas, qq9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                rq9 rq9Var = this.a;
                int i4 = rq9Var.S;
                no3 no3Var = rq9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                wob wobVar2 = this.a0;
                int childCount = wobVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    pob e = wobVar2.e(i5);
                    if (i6 >= arrayList.size() || ((fq9) arrayList.get(i6)).b != e) {
                        fq9Var = null;
                    } else {
                        fq9Var = (fq9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (fq9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (wm7Var.i(fq9Var)) {
                        if (wm7Var.g(fq9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof qq9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((qq9) e.b).m(canvas, wm7Var.g(fq9Var) ? wm7Var.e : -1, wm7Var.g(fq9Var) ? wm7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = wm7Var.c(fq9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    wobVar = wobVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.Y, false);
                                } else {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    wobVar = wobVar2;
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
                                wobVar2 = wobVar;
                            }
                        }
                        i = saveLayerAlpha;
                        wobVar = wobVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        wobVar2 = wobVar;
                    } else {
                        e.a(canvas, this.Y, false);
                    }
                    wobVar = wobVar2;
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
                    wobVar2 = wobVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = ol.P;
                rectF.set(-rq9Var.S, f5, ol.M(12.0f) + r3, this.j0);
                no3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - ol.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
                no3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // np9
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        Rect rect = this.b;
        qq9 qq9Var = this.d0;
        if (qq9Var != null && qq9Var.o(characterStyle, fp9Var)) {
            fp9Var.e = (k0() + rect.left) - qq9Var.n();
            fp9Var.f = i + rect.top;
            return true;
        }
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            oob oobVar = wobVar.e(i2).b;
            if (oobVar instanceof qq9) {
                if (((qq9) oobVar).o(characterStyle, fp9Var)) {
                    fp9Var.e = ((r6.b() + rect.left) - this.l0) - r7.n();
                    fp9Var.f = r6.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vob
    public final void j(oob oobVar, int i) {
    }
}
