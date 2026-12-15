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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rt9 extends ys9 implements btb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final gd7 C0;
    public final TL_iv.pageBlockTable Z;
    public final ctb a0;
    public final ArrayList b0;
    public final pwb[] c0;
    public final bu9 d0;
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
    public bu9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public rt9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(cu9Var, rect, i);
        int i2;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new gd7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = bm.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        bu9 bu9Var = null;
        ctb ctbVar = new ctb(a.b, this, null);
        this.a0 = ctbVar;
        ctbVar.setOrientation(0);
        ctbVar.setRowOrderPreserved(true);
        ctbVar.setDrawLines(pageblocktable.bordered);
        ctbVar.setStriped(pageblocktable.striped);
        ctbVar.setRtl(cu9Var.H());
        ctbVar.setFillWidth(false);
        ctbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = bm.M(5.0f);
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            if (ctbVar.w != M || ctbVar.r != M2 || ctbVar.s != M3) {
                ctbVar.w = M;
                ctbVar.r = M2;
                ctbVar.s = M3;
                ctbVar.requestLayout();
            }
        }
        ctbVar.setMinimumCellHeight(bm.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                ctb ctbVar2 = this.a0;
                if (richText != null) {
                    ctbVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    ctbVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(cu9.w(richText2))) {
            this.d0 = null;
            this.e0 = 0;
        } else {
            bu9 bu9Var2 = new bu9(cu9Var, cu9Var.l(pageblocktable.title, cu9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = bu9Var2;
            bu9Var2.r = true;
            this.e0 = bm.M(9.0f) + bu9Var2.b.getHeight();
            bu9Var = bu9Var2;
        }
        int r = bu9Var != null ? bu9Var.r() : 0;
        boolean C = cu9Var.C();
        int i10 = this.g0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.h0 = max;
        this.i0 = max;
        for (int i11 = 0; i11 < this.a0.getChildCount(); i11++) {
            vsb e = this.a0.e(i11);
            usb usbVar = e.b;
            if (usbVar instanceof bu9) {
                this.b0.add((bu9) usbVar);
                this.f0.add(new qt9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        bu9 bu9Var3 = this.d0;
        if (bu9Var3 != null) {
            arrayList.add(bu9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (pwb[]) arrayList.toArray(new pwb[0]);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return bm.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        return L();
    }

    @Override // ys9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.c0;
    }

    @Override // ys9
    public final boolean R() {
        if (this.s0) {
            return true;
        }
        OverScroller overScroller = this.B0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // ys9
    public final void U() {
        bu9 bu9Var = this.d0;
        if (bu9Var != null) {
            bu9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bu9) obj).k(this.Y);
        }
    }

    @Override // ys9
    public final void W() {
        bu9 bu9Var = this.d0;
        if (bu9Var != null) {
            bu9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bu9) obj).h(this.Y);
        }
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        bu9 bu9Var = this.d0;
        if (bu9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            bu9Var.d(canvas, bu9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        cu9 cu9Var = this.a;
        int i = cu9Var.S;
        lp3 lp3Var = cu9Var.z;
        float f = -i;
        int i2 = cu9Var.C + cu9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.j0, rv7.d4, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        ctb ctbVar = this.a0;
        int childCount = ctbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ctbVar.e(i3).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set(-cu9Var.S, 0.0f, bm.M(12.0f) + r2, this.j0);
        lp3Var.q(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - bm.M(12.0f), 0.0f, ((cu9Var.C + cu9Var.T) - rect.left) - rect.right, this.j0);
        lp3Var.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.k0;
        vsb vsbVar = null;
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
        bu9 bu9Var = this.d0;
        if (bu9Var != null && motionEvent.getY() < i4) {
            float k0 = k0();
            motionEvent.offsetLocation(-k0, 0.0f);
            boolean t = bu9Var.t(motionEvent);
            motionEvent.offsetLocation(k0, 0.0f);
            if (t) {
                this.t0 = bu9Var;
                this.u0 = k0;
                this.v0 = 0.0f;
                this.w0 = true;
            }
        }
        if (!this.w0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.l0;
            float y = motionEvent.getY() - i4;
            ctb ctbVar = this.a0;
            int childCount = ctbVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                vsb e = ctbVar.e(i5);
                if (e.b instanceof bu9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            vsbVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (vsbVar != null) {
                this.t0 = (bu9) vsbVar.b;
                this.u0 = vsbVar.b() - this.l0;
                this.v0 = vsbVar.c() + i4;
                this.t0.S.set(vsbVar.p - vsbVar.b(), vsbVar.q - vsbVar.c(), (vsbVar.p + vsbVar.k) - vsbVar.b(), (vsbVar.q + vsbVar.l) - vsbVar.c());
                motionEvent.offsetLocation(-this.u0, -this.v0);
                this.w0 = this.t0.t(motionEvent);
                motionEvent.offsetLocation(this.u0, this.v0);
            }
        }
        return this.w0 || i > 0;
    }

    @Override // ys9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        bu9 bu9Var = this.d0;
        if (bu9Var != null) {
            bu9Var.c = (k0() + i) - bu9Var.n();
            bu9Var.d = i2;
            bu9Var.e = i3;
        }
        ctb ctbVar = this.a0;
        int childCount = ctbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            vsb e = ctbVar.e(i4);
            usb usbVar = e.b;
            if (usbVar instanceof bu9) {
                bu9 bu9Var2 = (bu9) usbVar;
                bu9Var2.c = ((e.b() + i) - this.l0) - bu9Var2.n();
                bu9Var2.d = e.c() + this.e0 + i2;
                bu9Var2.e = i3;
            }
        }
    }

    @Override // btb
    public final usb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = cu9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        cu9 cu9Var = this.a;
        bu9 bu9Var = new bu9(cu9Var, cu9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        bu9Var.r = true;
        return bu9Var;
    }

    @Override // btb
    public final Paint getHeaderPaint() {
        j0();
        return this.o0;
    }

    @Override // btb
    public final Paint getLinePaint() {
        j0();
        return this.m0;
    }

    @Override // btb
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
        cu9 cu9Var = this.a;
        int u0 = cyb.u0(cu9Var.D() ? cyb.dl : cyb.cl, cu9Var.D);
        this.m0.setColor(u0);
        this.n0.setColor(u0);
        this.o0.setColor(cyb.u0(cu9Var.D() ? cyb.bl : cyb.al, cu9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        bu9 bu9Var = this.d0;
        if (bu9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = bu9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - bu9Var.f);
    }

    @Override // ys9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        ys9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i >= arrayList.size()) {
                return;
            }
            bu9 bu9Var = (bu9) arrayList.get(i);
            if (bu9Var != null && (staticLayout = bu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    @Override // ys9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.f0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // ys9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        ctb ctbVar;
        int i2;
        int i3;
        lp3 lp3Var;
        bu9 bu9Var;
        xm xmVar;
        xm xmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        bu9 bu9Var2 = this.d0;
        if (bu9Var2 == null || (xmVar2 = bu9Var2.F) == null || xmVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            bn.drawAnimatedEmojis(canvas, bu9Var2.b, bu9Var2.F, 0.0f, bu9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            xm xmVar3 = ((bu9) arrayList.get(i4)).F;
            if (xmVar3 == null || xmVar3.a.isEmpty()) {
                i4++;
            } else {
                cu9 cu9Var = this.a;
                int i5 = cu9Var.S;
                lp3 lp3Var2 = cu9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((cu9Var.C + cu9Var.T) - rect.left) - rect.right, this.j0, rv7.d4, 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                ctb ctbVar2 = this.a0;
                int childCount = ctbVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    usb usbVar = ctbVar2.e(i6).b;
                    if (!(usbVar instanceof bu9) || (xmVar = (bu9Var = (bu9) usbVar).F) == null || xmVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        ctbVar = ctbVar2;
                        i2 = childCount;
                        i3 = i6;
                        lp3Var = lp3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        ctbVar = ctbVar2;
                        i2 = childCount;
                        i3 = i6;
                        lp3Var = lp3Var2;
                        i = saveLayerAlpha;
                        bn.drawAnimatedEmojis(canvas, bu9Var.b, bu9Var.F, 0.0f, bu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    lp3Var2 = lp3Var;
                    ctbVar2 = ctbVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                lp3 lp3Var3 = lp3Var2;
                canvas.restore();
                RectF rectF = bm.P;
                rectF.set(-cu9Var.S, 0.0f, bm.M(12.0f) + r3, this.j0);
                lp3Var3.q(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - bm.M(12.0f), 0.0f, ((cu9Var.C + cu9Var.T) - rect.left) - rect.right, this.j0);
                lp3Var3.q(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // ys9
    public final void u(Canvas canvas) {
        qt9 qt9Var;
        float f;
        int i;
        ctb ctbVar;
        int i2;
        int i3;
        gp7 gp7Var = this.L;
        if (gp7Var != null && gp7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && gp7Var.d((ep7) arrayList.get(0)) >= 0) {
                float c = gp7Var.c((ep7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                bu9 bu9Var = this.d0;
                if (bu9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    bu9Var.d(canvas, bu9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                cu9 cu9Var = this.a;
                int i4 = cu9Var.S;
                lp3 lp3Var = cu9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((cu9Var.C + cu9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                ctb ctbVar2 = this.a0;
                int childCount = ctbVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    vsb e = ctbVar2.e(i5);
                    if (i6 >= arrayList.size() || ((qt9) arrayList.get(i6)).b != e) {
                        qt9Var = null;
                    } else {
                        qt9Var = (qt9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (qt9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (gp7Var.i(qt9Var)) {
                        if (gp7Var.g(qt9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof bu9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((bu9) e.b).m(canvas, gp7Var.g(qt9Var) ? gp7Var.e : -1, gp7Var.g(qt9Var) ? gp7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = gp7Var.c(qt9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    ctbVar = ctbVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.Y, false);
                                } else {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    ctbVar = ctbVar2;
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
                                ctbVar2 = ctbVar;
                            }
                        }
                        i = saveLayerAlpha;
                        ctbVar = ctbVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        ctbVar2 = ctbVar;
                    } else {
                        e.a(canvas, this.Y, false);
                    }
                    ctbVar = ctbVar2;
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
                    ctbVar2 = ctbVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = bm.P;
                rectF.set(-cu9Var.S, f5, bm.M(12.0f) + r3, this.j0);
                lp3Var.q(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - bm.M(12.0f), 0.0f, ((cu9Var.C + cu9Var.T) - rect.left) - rect.right, this.j0);
                lp3Var.q(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // ys9
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        Rect rect = this.b;
        bu9 bu9Var = this.d0;
        if (bu9Var != null && bu9Var.o(characterStyle, qs9Var)) {
            qs9Var.e = (k0() + rect.left) - bu9Var.n();
            qs9Var.f = i + rect.top;
            return true;
        }
        ctb ctbVar = this.a0;
        int childCount = ctbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            usb usbVar = ctbVar.e(i2).b;
            if (usbVar instanceof bu9) {
                if (((bu9) usbVar).o(characterStyle, qs9Var)) {
                    qs9Var.e = ((r6.b() + rect.left) - this.l0) - r7.n();
                    qs9Var.f = r6.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // btb
    public final void k(usb usbVar, int i) {
    }
}
