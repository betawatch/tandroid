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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class js9 extends qr9 implements irb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final ic7 C0;
    public final TL_iv.pageBlockTable Z;
    public final jrb a0;
    public final ArrayList b0;
    public final vub[] c0;
    public final ts9 d0;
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
    public ts9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public js9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(us9Var, rect, i);
        int i2;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new ic7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = am.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        ts9 ts9Var = null;
        jrb jrbVar = new jrb(a.b, this, null);
        this.a0 = jrbVar;
        jrbVar.setOrientation(0);
        jrbVar.setRowOrderPreserved(true);
        jrbVar.setDrawLines(pageblocktable.bordered);
        jrbVar.setStriped(pageblocktable.striped);
        jrbVar.setRtl(us9Var.H());
        jrbVar.setFillWidth(false);
        jrbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = am.M(5.0f);
            int M2 = am.M(5.0f);
            int M3 = am.M(5.0f);
            if (jrbVar.w != M || jrbVar.r != M2 || jrbVar.s != M3) {
                jrbVar.w = M;
                jrbVar.r = M2;
                jrbVar.s = M3;
                jrbVar.requestLayout();
            }
        }
        jrbVar.setMinimumCellHeight(am.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                jrb jrbVar2 = this.a0;
                if (richText != null) {
                    jrbVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    jrbVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(us9.w(richText2))) {
            this.d0 = null;
            this.e0 = 0;
        } else {
            ts9 ts9Var2 = new ts9(us9Var, us9Var.l(pageblocktable.title, us9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = ts9Var2;
            ts9Var2.r = true;
            this.e0 = am.M(9.0f) + ts9Var2.b.getHeight();
            ts9Var = ts9Var2;
        }
        int r = ts9Var != null ? ts9Var.r() : 0;
        boolean C = us9Var.C();
        int i10 = this.g0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.h0 = max;
        this.i0 = max;
        for (int i11 = 0; i11 < this.a0.getChildCount(); i11++) {
            crb e = this.a0.e(i11);
            brb brbVar = e.b;
            if (brbVar instanceof ts9) {
                this.b0.add((ts9) brbVar);
                this.f0.add(new is9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        ts9 ts9Var3 = this.d0;
        if (ts9Var3 != null) {
            arrayList.add(ts9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (vub[]) arrayList.toArray(new vub[0]);
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return am.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
    }

    @Override // qr9
    public final int K() {
        return L();
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override // qr9
    public final vub[] M() {
        return this.c0;
    }

    @Override // qr9
    public final boolean R() {
        if (this.s0) {
            return true;
        }
        OverScroller overScroller = this.B0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // qr9
    public final void U() {
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ts9) obj).k(this.Y);
        }
    }

    @Override // qr9
    public final void W() {
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ts9) obj).h(this.Y);
        }
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            ts9Var.d(canvas, ts9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        us9 us9Var = this.a;
        int i = us9Var.S;
        wo3 wo3Var = us9Var.z;
        float f = -i;
        int i2 = us9Var.C + us9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.j0, ru7.d4, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            jrbVar.e(i3).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = am.P;
        rectF.set(-us9Var.S, 0.0f, am.M(12.0f) + r2, this.j0);
        wo3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
        wo3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.k0;
        crb crbVar = null;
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
        ts9 ts9Var = this.d0;
        if (ts9Var != null && motionEvent.getY() < i4) {
            float k0 = k0();
            motionEvent.offsetLocation(-k0, 0.0f);
            boolean t = ts9Var.t(motionEvent);
            motionEvent.offsetLocation(k0, 0.0f);
            if (t) {
                this.t0 = ts9Var;
                this.u0 = k0;
                this.v0 = 0.0f;
                this.w0 = true;
            }
        }
        if (!this.w0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.l0;
            float y = motionEvent.getY() - i4;
            jrb jrbVar = this.a0;
            int childCount = jrbVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                crb e = jrbVar.e(i5);
                if (e.b instanceof ts9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            crbVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (crbVar != null) {
                this.t0 = (ts9) crbVar.b;
                this.u0 = crbVar.b() - this.l0;
                this.v0 = crbVar.c() + i4;
                this.t0.S.set(crbVar.p - crbVar.b(), crbVar.q - crbVar.c(), (crbVar.p + crbVar.k) - crbVar.b(), (crbVar.q + crbVar.l) - crbVar.c());
                motionEvent.offsetLocation(-this.u0, -this.v0);
                this.w0 = this.t0.t(motionEvent);
                motionEvent.offsetLocation(this.u0, this.v0);
            }
        }
        return this.w0 || i > 0;
    }

    @Override // qr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.c = (k0() + i) - ts9Var.n();
            ts9Var.d = i2;
            ts9Var.e = i3;
        }
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            crb e = jrbVar.e(i4);
            brb brbVar = e.b;
            if (brbVar instanceof ts9) {
                ts9 ts9Var2 = (ts9) brbVar;
                ts9Var2.c = ((e.b() + i) - this.l0) - ts9Var2.n();
                ts9Var2.d = e.c() + this.e0 + i2;
                ts9Var2.e = i3;
            }
        }
    }

    @Override // irb
    public final brb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = us9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        us9 us9Var = this.a;
        ts9 ts9Var = new ts9(us9Var, us9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        ts9Var.r = true;
        return ts9Var;
    }

    @Override // irb
    public final Paint getHeaderPaint() {
        j0();
        return this.o0;
    }

    @Override // irb
    public final Paint getLinePaint() {
        j0();
        return this.m0;
    }

    @Override // irb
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
            this.m0.setStrokeWidth(am.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(am.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        us9 us9Var = this.a;
        int w0 = jwb.w0(us9Var.D() ? jwb.jl : jwb.il, us9Var.D);
        this.m0.setColor(w0);
        this.n0.setColor(w0);
        this.o0.setColor(jwb.w0(us9Var.D() ? jwb.hl : jwb.gl, us9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        ts9 ts9Var = this.d0;
        if (ts9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = ts9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - ts9Var.f);
    }

    @Override // qr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        qr9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i >= arrayList.size()) {
                return;
            }
            ts9 ts9Var = (ts9) arrayList.get(i);
            if (ts9Var != null && (staticLayout = ts9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    @Override // qr9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.f0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // qr9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        jrb jrbVar;
        int i2;
        int i3;
        wo3 wo3Var;
        ts9 ts9Var;
        wm wmVar;
        wm wmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        ts9 ts9Var2 = this.d0;
        if (ts9Var2 == null || (wmVar2 = ts9Var2.F) == null || wmVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            an.drawAnimatedEmojis(canvas, ts9Var2.b, ts9Var2.F, 0.0f, ts9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            wm wmVar3 = ((ts9) arrayList.get(i4)).F;
            if (wmVar3 == null || wmVar3.a.isEmpty()) {
                i4++;
            } else {
                us9 us9Var = this.a;
                int i5 = us9Var.S;
                wo3 wo3Var2 = us9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0, ru7.d4, 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                jrb jrbVar2 = this.a0;
                int childCount = jrbVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    brb brbVar = jrbVar2.e(i6).b;
                    if (!(brbVar instanceof ts9) || (wmVar = (ts9Var = (ts9) brbVar).F) == null || wmVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        jrbVar = jrbVar2;
                        i2 = childCount;
                        i3 = i6;
                        wo3Var = wo3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        jrbVar = jrbVar2;
                        i2 = childCount;
                        i3 = i6;
                        wo3Var = wo3Var2;
                        i = saveLayerAlpha;
                        an.drawAnimatedEmojis(canvas, ts9Var.b, ts9Var.F, 0.0f, ts9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    wo3Var2 = wo3Var;
                    jrbVar2 = jrbVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                wo3 wo3Var3 = wo3Var2;
                canvas.restore();
                RectF rectF = am.P;
                rectF.set(-us9Var.S, 0.0f, am.M(12.0f) + r3, this.j0);
                wo3Var3.r(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
                wo3Var3.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // qr9
    public final void u(Canvas canvas) {
        is9 is9Var;
        float f;
        int i;
        jrb jrbVar;
        int i2;
        int i3;
        ho7 ho7Var = this.L;
        if (ho7Var != null && ho7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && ho7Var.d((fo7) arrayList.get(0)) >= 0) {
                float c = ho7Var.c((fo7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                ts9 ts9Var = this.d0;
                if (ts9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    ts9Var.d(canvas, ts9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                us9 us9Var = this.a;
                int i4 = us9Var.S;
                wo3 wo3Var = us9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                jrb jrbVar2 = this.a0;
                int childCount = jrbVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    crb e = jrbVar2.e(i5);
                    if (i6 >= arrayList.size() || ((is9) arrayList.get(i6)).b != e) {
                        is9Var = null;
                    } else {
                        is9Var = (is9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (is9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (ho7Var.i(is9Var)) {
                        if (ho7Var.g(is9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof ts9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((ts9) e.b).m(canvas, ho7Var.g(is9Var) ? ho7Var.e : -1, ho7Var.g(is9Var) ? ho7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = ho7Var.c(is9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    jrbVar = jrbVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.Y, false);
                                } else {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    jrbVar = jrbVar2;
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
                                jrbVar2 = jrbVar;
                            }
                        }
                        i = saveLayerAlpha;
                        jrbVar = jrbVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        jrbVar2 = jrbVar;
                    } else {
                        e.a(canvas, this.Y, false);
                    }
                    jrbVar = jrbVar2;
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
                    jrbVar2 = jrbVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = am.P;
                rectF.set(-us9Var.S, f5, am.M(12.0f) + r3, this.j0);
                wo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
                wo3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // qr9
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        Rect rect = this.b;
        ts9 ts9Var = this.d0;
        if (ts9Var != null && ts9Var.o(characterStyle, ir9Var)) {
            ir9Var.e = (k0() + rect.left) - ts9Var.n();
            ir9Var.f = i + rect.top;
            return true;
        }
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            brb brbVar = jrbVar.e(i2).b;
            if (brbVar instanceof ts9) {
                if (((ts9) brbVar).o(characterStyle, ir9Var)) {
                    ir9Var.e = ((r6.b() + rect.left) - this.l0) - r7.n();
                    ir9Var.f = r6.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // irb
    public final void k(brb brbVar, int i) {
    }
}
