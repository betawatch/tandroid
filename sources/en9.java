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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class en9 extends lm9 implements nlb {
    public final uj7 A0;
    public final TL_iv.pageBlockTable X;
    public final olb Y;
    public final ArrayList Z;
    public final apb[] a0;
    public final on9 b0;
    public final int c0;
    public final ArrayList d0;
    public final int e0;
    public final int f0;
    public int g0;
    public int h0;
    public final int i0;
    public int j0;
    public Paint k0;
    public Paint l0;
    public Paint m0;
    public Paint n0;
    public float o0;
    public int p0;
    public boolean q0;
    public on9 r0;
    public float s0;
    public float t0;
    public boolean u0;
    public int v0;
    public int w0;
    public int x0;
    public VelocityTracker y0;
    public OverScroller z0;

    public en9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(pn9Var, rect, i);
        int i2;
        this.Z = new ArrayList();
        this.d0 = new ArrayList();
        this.A0 = new uj7(this, (byte) 20);
        Rect rect2 = this.b;
        rect2.top = gl.M(10.0f) + rect2.top;
        this.X = pageblocktable;
        this.e0 = this.c;
        on9 on9Var = null;
        olb olbVar = new olb(a.b, this, null);
        this.Y = olbVar;
        olbVar.setOrientation(0);
        olbVar.setRowOrderPreserved(true);
        olbVar.setDrawLines(pageblocktable.bordered);
        olbVar.setStriped(pageblocktable.striped);
        olbVar.setRtl(pn9Var.H());
        olbVar.setFillWidth(false);
        olbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = gl.M(5.0f);
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            if (olbVar.w != M || olbVar.r != M2 || olbVar.s != M3) {
                olbVar.w = M;
                olbVar.r = M2;
                olbVar.s = M3;
                olbVar.requestLayout();
            }
        }
        olbVar.setMinimumCellHeight(gl.M(pageblocktable.compact ? 18.0f : 36.0f));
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
                olb olbVar2 = this.Y;
                if (richText != null) {
                    olbVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    olbVar2.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        this.Y.setColumnCount(i2);
        this.Y.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.Y.getMeasuredWidth();
        this.h0 = this.Y.getMeasuredHeight();
        this.i0 = Math.max(0, measuredWidth - this.e0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(pn9.w(richText2))) {
            this.b0 = null;
            this.c0 = 0;
        } else {
            on9 on9Var2 = new on9(pn9Var, pn9Var.l(pageblocktable.title, pn9.Q(0, 15)), this.e0, Layout.Alignment.ALIGN_CENTER);
            this.b0 = on9Var2;
            on9Var2.r = true;
            this.c0 = gl.M(9.0f) + on9Var2.b.getHeight();
            on9Var = on9Var2;
        }
        int r = on9Var != null ? on9Var.r() : 0;
        boolean C = pn9Var.C();
        int i10 = this.e0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.f0 = max;
        this.g0 = max;
        for (int i11 = 0; i11 < this.Y.getChildCount(); i11++) {
            hlb e = this.Y.e(i11);
            glb glbVar = e.b;
            if (glbVar instanceof on9) {
                this.Z.add((on9) glbVar);
                this.d0.add(new dn9(e));
            }
        }
        ArrayList arrayList = new ArrayList();
        on9 on9Var3 = this.b0;
        if (on9Var3 != null) {
            arrayList.add(on9Var3);
        }
        arrayList.addAll(this.Z);
        this.a0 = (apb[]) arrayList.toArray(new apb[0]);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return gl.M(10.0f) + rect.top + this.c0 + this.h0 + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        return J();
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return rect.left + this.f0 + rect.right;
    }

    @Override // lm9
    public final apb[] K() {
        return this.a0;
    }

    @Override // lm9
    public final boolean P() {
        if (this.q0) {
            return true;
        }
        OverScroller overScroller = this.z0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // lm9
    public final void S() {
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.i(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((on9) obj).i(this.W);
        }
    }

    @Override // lm9
    public final void U() {
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.f(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((on9) obj).f(this.W);
        }
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        on9 on9Var = this.b0;
        if (on9Var != null) {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            on9Var.d(canvas, on9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.c0);
        pn9 pn9Var = this.a;
        int i = pn9Var.S;
        zm3 zm3Var = pn9Var.z;
        float f = -i;
        int i2 = pn9Var.C + pn9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.h0, ep7.d4, 31);
        canvas.save();
        canvas.translate(-this.j0, 0.0f);
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            olbVar.e(i3).a(canvas, this.W, true);
        }
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set(-pn9Var.S, 0.0f, gl.M(12.0f) + r2, this.h0);
        zm3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
        zm3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.i0;
        hlb hlbVar = null;
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked == 1 || actionMasked == 3) {
                    boolean z = this.q0;
                    this.q0 = false;
                    if (z) {
                        Z(false);
                        if (actionMasked == 1 && (velocityTracker = this.y0) != null && this.z0 != null && this.W != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.y0.computeCurrentVelocity(1000, this.x0);
                            float f = -this.y0.getXVelocity();
                            if (Math.abs(f) > this.w0) {
                                this.z0.fling(this.j0, 0, (int) f, 0, 0, this.i0, 0, 0);
                                this.W.postOnAnimation(this.A0);
                            }
                        }
                    }
                    if (!z && this.u0 && this.r0 != null) {
                        motionEvent.offsetLocation(-this.s0, -this.t0);
                        this.r0.t(motionEvent);
                        motionEvent.offsetLocation(this.s0, this.t0);
                    }
                    boolean z2 = this.u0;
                    this.u0 = false;
                    this.r0 = null;
                    VelocityTracker velocityTracker2 = this.y0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.y0 = null;
                    }
                    if (z || z2) {
                    }
                }
            }
            VelocityTracker velocityTracker3 = this.y0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.o0;
            if (!this.q0 && i > 0 && Math.abs(x) > this.v0) {
                this.q0 = true;
                Z(true);
                if (this.u0 && this.r0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.s0, -this.t0);
                    this.r0.t(obtain);
                    obtain.recycle();
                    this.u0 = false;
                }
            }
            if (!this.q0) {
                return this.u0;
            }
            int i2 = (int) (this.p0 - x);
            int i3 = i2 >= 0 ? i2 : 0;
            if (i3 <= i) {
                i = i3;
            }
            if (i != this.j0) {
                this.j0 = i;
                Y(this.T, this.U, this.V);
                View view2 = this.W;
                if (view2 != null) {
                    view2.invalidate();
                    return true;
                }
            }
        }
        if (this.v0 == 0 && (view = this.W) != null) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
            this.v0 = viewConfiguration.getScaledTouchSlop();
            this.w0 = viewConfiguration.getScaledMinimumFlingVelocity();
            this.x0 = viewConfiguration.getScaledMaximumFlingVelocity();
        }
        OverScroller overScroller = this.z0;
        if (overScroller == null && this.W != null) {
            overScroller = new OverScroller(this.W.getContext());
            this.z0 = overScroller;
        }
        if (overScroller != null && !overScroller.isFinished()) {
            this.z0.forceFinished(true);
        }
        this.o0 = motionEvent.getX();
        motionEvent.getY();
        this.p0 = this.j0;
        this.q0 = false;
        VelocityTracker velocityTracker4 = this.y0;
        if (velocityTracker4 == null) {
            this.y0 = VelocityTracker.obtain();
        } else {
            velocityTracker4.clear();
        }
        this.y0.addMovement(motionEvent);
        this.r0 = null;
        this.u0 = false;
        int i4 = this.c0;
        on9 on9Var = this.b0;
        if (on9Var != null && motionEvent.getY() < i4) {
            float i0 = i0();
            motionEvent.offsetLocation(-i0, 0.0f);
            boolean t = on9Var.t(motionEvent);
            motionEvent.offsetLocation(i0, 0.0f);
            if (t) {
                this.r0 = on9Var;
                this.s0 = i0;
                this.t0 = 0.0f;
                this.u0 = true;
            }
        }
        if (!this.u0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.j0;
            float y = motionEvent.getY() - i4;
            olb olbVar = this.Y;
            int childCount = olbVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                hlb e = olbVar.e(i5);
                if (e.b instanceof on9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            hlbVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (hlbVar != null) {
                this.r0 = (on9) hlbVar.b;
                this.s0 = hlbVar.b() - this.j0;
                this.t0 = hlbVar.c() + i4;
                this.r0.S.set(hlbVar.p - hlbVar.b(), hlbVar.q - hlbVar.c(), (hlbVar.p + hlbVar.k) - hlbVar.b(), (hlbVar.q + hlbVar.l) - hlbVar.c());
                motionEvent.offsetLocation(-this.s0, -this.t0);
                this.u0 = this.r0.t(motionEvent);
                motionEvent.offsetLocation(this.s0, this.t0);
            }
        }
        return this.u0 || i > 0;
    }

    @Override // lm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.c = (i0() + i) - on9Var.n();
            on9Var.d = i2;
            on9Var.e = i3;
        }
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            hlb e = olbVar.e(i4);
            glb glbVar = e.b;
            if (glbVar instanceof on9) {
                on9 on9Var2 = (on9) glbVar;
                on9Var2.c = ((e.b() + i) - this.j0) - on9Var2.n();
                on9Var2.d = e.c() + this.c0 + i2;
                on9Var2.e = i3;
            }
        }
    }

    @Override // nlb
    public final glb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = pn9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        pn9 pn9Var = this.a;
        on9 on9Var = new on9(pn9Var, pn9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        on9Var.r = true;
        return on9Var;
    }

    @Override // nlb
    public final Paint getHeaderPaint() {
        h0();
        return this.m0;
    }

    @Override // nlb
    public final Paint getLinePaint() {
        h0();
        return this.k0;
    }

    @Override // nlb
    public final Paint getStripPaint() {
        h0();
        return this.n0;
    }

    public final void h0() {
        if (this.k0 == null) {
            Paint paint = new Paint(1);
            this.k0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.k0.setStrokeWidth(gl.O(0.66f));
            Paint paint2 = new Paint();
            this.l0 = paint2;
            paint2.setStyle(style);
            this.l0.setStrokeWidth(gl.O(0.66f));
            this.m0 = new Paint();
            this.n0 = new Paint();
        }
        pn9 pn9Var = this.a;
        int v0 = pqb.v0(pn9Var.D() ? pqb.ll : pqb.kl, pn9Var.D);
        this.k0.setColor(v0);
        this.l0.setColor(v0);
        this.m0.setColor(pqb.v0(pn9Var.D() ? pqb.jl : pqb.il, pn9Var.D));
        this.n0.setColor(167772160);
    }

    public final int i0() {
        on9 on9Var = this.b0;
        if (on9Var == null) {
            return 0;
        }
        int i = this.g0;
        int i2 = on9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - on9Var.f);
    }

    @Override // lm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        lm9.k(spannableStringBuilder, this.b0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Z;
            if (i >= arrayList.size()) {
                return;
            }
            on9 on9Var = (on9) arrayList.get(i);
            if (on9Var != null && (staticLayout = on9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    @Override // lm9
    public final void o(ArrayList arrayList) {
        ArrayList arrayList2 = this.d0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // lm9
    public final boolean r(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        olb olbVar;
        int i2;
        int i3;
        zm3 zm3Var;
        on9 on9Var;
        cm cmVar;
        cm cmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        on9 on9Var2 = this.b0;
        if (on9Var2 == null || (cmVar2 = on9Var2.F) == null || cmVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            gm.drawAnimatedEmojis(canvas, on9Var2.b, on9Var2.F, 0.0f, on9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        }
        canvas.translate(0.0f, this.c0);
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = z;
                break;
            }
            cm cmVar3 = ((on9) arrayList.get(i4)).F;
            if (cmVar3 == null || cmVar3.a.isEmpty()) {
                i4++;
            } else {
                pn9 pn9Var = this.a;
                int i5 = pn9Var.S;
                zm3 zm3Var2 = pn9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0, ep7.d4, 31);
                canvas.save();
                canvas.translate(-this.j0, 0.0f);
                olb olbVar2 = this.Y;
                int childCount = olbVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    glb glbVar = olbVar2.e(i6).b;
                    if (!(glbVar instanceof on9) || (cmVar = (on9Var = (on9) glbVar).F) == null || cmVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        olbVar = olbVar2;
                        i2 = childCount;
                        i3 = i6;
                        zm3Var = zm3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        olbVar = olbVar2;
                        i2 = childCount;
                        i3 = i6;
                        zm3Var = zm3Var2;
                        i = saveLayerAlpha;
                        gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, on9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    zm3Var2 = zm3Var;
                    olbVar2 = olbVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                zm3 zm3Var3 = zm3Var2;
                canvas.restore();
                RectF rectF = gl.P;
                rectF.set(-pn9Var.S, 0.0f, gl.M(12.0f) + r3, this.h0);
                zm3Var3.r(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
                zm3Var3.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // lm9
    public final void s(Canvas canvas) {
        dn9 dn9Var;
        float f;
        int i;
        olb olbVar;
        int i2;
        int i3;
        ek7 ek7Var = this.L;
        if (ek7Var != null && ek7Var.h) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty() && ek7Var.d((ck7) arrayList.get(0)) >= 0) {
                float c = ek7Var.c((ck7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                on9 on9Var = this.b0;
                if (on9Var != null) {
                    canvas.save();
                    canvas.translate(i0(), 0.0f);
                    on9Var.d(canvas, on9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.c0);
                pn9 pn9Var = this.a;
                int i4 = pn9Var.S;
                zm3 zm3Var = pn9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.j0, 0.0f);
                olb olbVar2 = this.Y;
                int childCount = olbVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    hlb e = olbVar2.e(i5);
                    if (i6 >= arrayList.size() || ((dn9) arrayList.get(i6)).a != e) {
                        dn9Var = null;
                    } else {
                        dn9Var = (dn9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (dn9Var == null) {
                        e.a(canvas, this.W, true);
                    } else if (ek7Var.i(dn9Var)) {
                        if (ek7Var.g(dn9Var)) {
                            e.a(canvas, this.W, false);
                            if (e.b instanceof on9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((on9) e.b).m(canvas, ek7Var.g(dn9Var) ? ek7Var.e : -1, ek7Var.g(dn9Var) ? ek7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = ek7Var.c(dn9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.W, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    olbVar = olbVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.W, false);
                                } else {
                                    e.a(canvas, this.W, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    olbVar = olbVar2;
                                    i3 = i5;
                                    i = saveLayerAlpha;
                                    i2 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f4), 31);
                                    e.b.d(canvas, this.W);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                }
                                i5 = i3 + 1;
                                saveLayerAlpha = i;
                                f3 = f4;
                                i6 = i7;
                                f2 = f;
                                childCount = i2;
                                olbVar2 = olbVar;
                            }
                        }
                        i = saveLayerAlpha;
                        olbVar = olbVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        olbVar2 = olbVar;
                    } else {
                        e.a(canvas, this.W, false);
                    }
                    olbVar = olbVar2;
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
                    olbVar2 = olbVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = gl.P;
                rectF.set(-pn9Var.S, f5, gl.M(12.0f) + r3, this.h0);
                zm3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
                zm3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        p(canvas);
    }

    @Override // lm9
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        Rect rect = this.b;
        on9 on9Var = this.b0;
        if (on9Var != null && on9Var.o(characterStyle, dm9Var)) {
            dm9Var.e = (i0() + rect.left) - on9Var.n();
            dm9Var.f = i + rect.top;
            return true;
        }
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            glb glbVar = olbVar.e(i2).b;
            if (glbVar instanceof on9) {
                if (((on9) glbVar).o(characterStyle, dm9Var)) {
                    dm9Var.e = ((r6.b() + rect.left) - this.j0) - r7.n();
                    dm9Var.f = r6.c() + i + rect.top + this.c0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // nlb
    public final void g(glb glbVar, int i) {
    }
}
