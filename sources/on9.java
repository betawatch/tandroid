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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class on9 extends vm9 implements ylb {
    public final pk7 A0;
    public final TL_iv.pageBlockTable X;
    public final zlb Y;
    public final ArrayList Z;
    public final mpb[] a0;
    public final yn9 b0;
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
    public yn9 r0;
    public float s0;
    public float t0;
    public boolean u0;
    public int v0;
    public int w0;
    public int x0;
    public VelocityTracker y0;
    public OverScroller z0;

    public on9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(zn9Var, rect, i);
        int i2;
        this.Z = new ArrayList();
        this.d0 = new ArrayList();
        this.A0 = new pk7(this, (byte) 20);
        Rect rect2 = this.b;
        rect2.top = hm.L(10.0f) + rect2.top;
        this.X = pageblocktable;
        this.e0 = this.c;
        yn9 yn9Var = null;
        zlb zlbVar = new zlb(a.b, this, null);
        this.Y = zlbVar;
        zlbVar.setOrientation(0);
        zlbVar.setRowOrderPreserved(true);
        zlbVar.setDrawLines(pageblocktable.bordered);
        zlbVar.setStriped(pageblocktable.striped);
        zlbVar.setRtl(zn9Var.H());
        zlbVar.setFillWidth(false);
        zlbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int L = hm.L(5.0f);
            int L2 = hm.L(5.0f);
            int L3 = hm.L(5.0f);
            if (zlbVar.w != L || zlbVar.r != L2 || zlbVar.s != L3) {
                zlbVar.w = L;
                zlbVar.r = L2;
                zlbVar.s = L3;
                zlbVar.requestLayout();
            }
        }
        zlbVar.setMinimumCellHeight(hm.L(pageblocktable.compact ? 18.0f : 36.0f));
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
                zlb zlbVar2 = this.Y;
                if (richText != null) {
                    zlbVar2.c(pagetablecell, i6, i5, i8);
                } else {
                    zlbVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(zn9.w(richText2))) {
            this.b0 = null;
            this.c0 = 0;
        } else {
            yn9 yn9Var2 = new yn9(zn9Var, zn9Var.l(pageblocktable.title, zn9.Q(0, 15)), this.e0, Layout.Alignment.ALIGN_CENTER);
            this.b0 = yn9Var2;
            yn9Var2.r = true;
            this.c0 = hm.L(9.0f) + yn9Var2.b.getHeight();
            yn9Var = yn9Var2;
        }
        int r = yn9Var != null ? yn9Var.r() : 0;
        boolean C = zn9Var.C();
        int i10 = this.e0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.f0 = max;
        this.g0 = max;
        for (int i11 = 0; i11 < this.Y.getChildCount(); i11++) {
            slb e = this.Y.e(i11);
            rlb rlbVar = e.b;
            if (rlbVar instanceof yn9) {
                this.Z.add((yn9) rlbVar);
                this.d0.add(new nn9(e));
            }
        }
        ArrayList arrayList = new ArrayList();
        yn9 yn9Var3 = this.b0;
        if (yn9Var3 != null) {
            arrayList.add(yn9Var3);
        }
        arrayList.addAll(this.Z);
        this.a0 = (mpb[]) arrayList.toArray(new mpb[0]);
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return hm.L(10.0f) + rect.top + this.c0 + this.h0 + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        return J();
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return rect.left + this.f0 + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.a0;
    }

    @Override // vm9
    public final boolean P() {
        if (this.q0) {
            return true;
        }
        OverScroller overScroller = this.z0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // vm9
    public final void S() {
        yn9 yn9Var = this.b0;
        if (yn9Var != null) {
            yn9Var.i(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yn9) obj).i(this.W);
        }
    }

    @Override // vm9
    public final void U() {
        yn9 yn9Var = this.b0;
        if (yn9Var != null) {
            yn9Var.f(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yn9) obj).f(this.W);
        }
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        yn9 yn9Var = this.b0;
        if (yn9Var != null) {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            yn9Var.d(canvas, yn9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.c0);
        zn9 zn9Var = this.a;
        int i = zn9Var.S;
        wn3 wn3Var = zn9Var.z;
        float f = -i;
        int i2 = zn9Var.C + zn9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.h0, op7.d4, 31);
        canvas.save();
        canvas.translate(-this.j0, 0.0f);
        zlb zlbVar = this.Y;
        int childCount = zlbVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            zlbVar.e(i3).a(canvas, this.W, true);
        }
        canvas.restore();
        RectF rectF = hm.P;
        rectF.set(-zn9Var.S, 0.0f, hm.L(12.0f) + r2, this.h0);
        wn3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - hm.L(12.0f), 0.0f, ((zn9Var.C + zn9Var.T) - rect.left) - rect.right, this.h0);
        wn3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.i0;
        slb slbVar = null;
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
        yn9 yn9Var = this.b0;
        if (yn9Var != null && motionEvent.getY() < i4) {
            float i0 = i0();
            motionEvent.offsetLocation(-i0, 0.0f);
            boolean t = yn9Var.t(motionEvent);
            motionEvent.offsetLocation(i0, 0.0f);
            if (t) {
                this.r0 = yn9Var;
                this.s0 = i0;
                this.t0 = 0.0f;
                this.u0 = true;
            }
        }
        if (!this.u0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.j0;
            float y = motionEvent.getY() - i4;
            zlb zlbVar = this.Y;
            int childCount = zlbVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                slb e = zlbVar.e(i5);
                if (e.b instanceof yn9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            slbVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (slbVar != null) {
                this.r0 = (yn9) slbVar.b;
                this.s0 = slbVar.b() - this.j0;
                this.t0 = slbVar.c() + i4;
                this.r0.S.set(slbVar.p - slbVar.b(), slbVar.q - slbVar.c(), (slbVar.p + slbVar.k) - slbVar.b(), (slbVar.q + slbVar.l) - slbVar.c());
                motionEvent.offsetLocation(-this.s0, -this.t0);
                this.u0 = this.r0.t(motionEvent);
                motionEvent.offsetLocation(this.s0, this.t0);
            }
        }
        return this.u0 || i > 0;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        yn9 yn9Var = this.b0;
        if (yn9Var != null) {
            yn9Var.c = (i0() + i) - yn9Var.n();
            yn9Var.d = i2;
            yn9Var.e = i3;
        }
        zlb zlbVar = this.Y;
        int childCount = zlbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            slb e = zlbVar.e(i4);
            rlb rlbVar = e.b;
            if (rlbVar instanceof yn9) {
                yn9 yn9Var2 = (yn9) rlbVar;
                yn9Var2.c = ((e.b() + i) - this.j0) - yn9Var2.n();
                yn9Var2.d = e.c() + this.c0 + i2;
                yn9Var2.e = i3;
            }
        }
    }

    @Override // ylb
    public final rlb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        int Q = zn9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        zn9 zn9Var = this.a;
        yn9 yn9Var = new yn9(zn9Var, zn9Var.l(richText, Q), i, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        yn9Var.r = true;
        return yn9Var;
    }

    @Override // ylb
    public final Paint getHeaderPaint() {
        h0();
        return this.m0;
    }

    @Override // ylb
    public final Paint getLinePaint() {
        h0();
        return this.k0;
    }

    @Override // ylb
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
            this.k0.setStrokeWidth(hm.N(0.66f));
            Paint paint2 = new Paint();
            this.l0 = paint2;
            paint2.setStyle(style);
            this.l0.setStrokeWidth(hm.N(0.66f));
            this.m0 = new Paint();
            this.n0 = new Paint();
        }
        zn9 zn9Var = this.a;
        int v0 = brb.v0(zn9Var.D() ? brb.ll : brb.kl, zn9Var.D);
        this.k0.setColor(v0);
        this.l0.setColor(v0);
        this.m0.setColor(brb.v0(zn9Var.D() ? brb.jl : brb.il, zn9Var.D));
        this.n0.setColor(167772160);
    }

    public final int i0() {
        yn9 yn9Var = this.b0;
        if (yn9Var == null) {
            return 0;
        }
        int i = this.g0;
        int i2 = yn9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - yn9Var.f);
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        vm9.k(spannableStringBuilder, this.b0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Z;
            if (i >= arrayList.size()) {
                return;
            }
            yn9 yn9Var = (yn9) arrayList.get(i);
            if (yn9Var != null && (staticLayout = yn9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    @Override // vm9
    public final void o(ArrayList arrayList) {
        ArrayList arrayList2 = this.d0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // vm9
    public final boolean r(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        zlb zlbVar;
        int i2;
        int i3;
        wn3 wn3Var;
        yn9 yn9Var;
        dn dnVar;
        dn dnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        yn9 yn9Var2 = this.b0;
        if (yn9Var2 == null || (dnVar2 = yn9Var2.F) == null || dnVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            hn.drawAnimatedEmojis(canvas, yn9Var2.b, yn9Var2.F, 0.0f, yn9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            dn dnVar3 = ((yn9) arrayList.get(i4)).F;
            if (dnVar3 == null || dnVar3.a.isEmpty()) {
                i4++;
            } else {
                zn9 zn9Var = this.a;
                int i5 = zn9Var.S;
                wn3 wn3Var2 = zn9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((zn9Var.C + zn9Var.T) - rect.left) - rect.right, this.h0, op7.d4, 31);
                canvas.save();
                canvas.translate(-this.j0, 0.0f);
                zlb zlbVar2 = this.Y;
                int childCount = zlbVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    rlb rlbVar = zlbVar2.e(i6).b;
                    if (!(rlbVar instanceof yn9) || (dnVar = (yn9Var = (yn9) rlbVar).F) == null || dnVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        zlbVar = zlbVar2;
                        i2 = childCount;
                        i3 = i6;
                        wn3Var = wn3Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        zlbVar = zlbVar2;
                        i2 = childCount;
                        i3 = i6;
                        wn3Var = wn3Var2;
                        i = saveLayerAlpha;
                        hn.drawAnimatedEmojis(canvas, yn9Var.b, yn9Var.F, 0.0f, yn9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    wn3Var2 = wn3Var;
                    zlbVar2 = zlbVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                wn3 wn3Var3 = wn3Var2;
                canvas.restore();
                RectF rectF = hm.P;
                rectF.set(-zn9Var.S, 0.0f, hm.L(12.0f) + r3, this.h0);
                wn3Var3.r(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - hm.L(12.0f), 0.0f, ((zn9Var.C + zn9Var.T) - rect.left) - rect.right, this.h0);
                wn3Var3.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // vm9
    public final void s(Canvas canvas) {
        nn9 nn9Var;
        float f;
        int i;
        zlb zlbVar;
        int i2;
        int i3;
        zk7 zk7Var = this.L;
        if (zk7Var != null && zk7Var.h) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty() && zk7Var.d((xk7) arrayList.get(0)) >= 0) {
                float c = zk7Var.c((xk7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                yn9 yn9Var = this.b0;
                if (yn9Var != null) {
                    canvas.save();
                    canvas.translate(i0(), 0.0f);
                    yn9Var.d(canvas, yn9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.c0);
                zn9 zn9Var = this.a;
                int i4 = zn9Var.S;
                wn3 wn3Var = zn9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((zn9Var.C + zn9Var.T) - rect.left) - rect.right, this.h0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.j0, 0.0f);
                zlb zlbVar2 = this.Y;
                int childCount = zlbVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    slb e = zlbVar2.e(i5);
                    if (i6 >= arrayList.size() || ((nn9) arrayList.get(i6)).a != e) {
                        nn9Var = null;
                    } else {
                        nn9Var = (nn9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (nn9Var == null) {
                        e.a(canvas, this.W, true);
                    } else if (zk7Var.i(nn9Var)) {
                        if (zk7Var.g(nn9Var)) {
                            e.a(canvas, this.W, false);
                            if (e.b instanceof yn9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((yn9) e.b).m(canvas, zk7Var.g(nn9Var) ? zk7Var.e : -1, zk7Var.g(nn9Var) ? zk7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = zk7Var.c(nn9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.W, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    zlbVar = zlbVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.W, false);
                                } else {
                                    e.a(canvas, this.W, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    zlbVar = zlbVar2;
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
                                zlbVar2 = zlbVar;
                            }
                        }
                        i = saveLayerAlpha;
                        zlbVar = zlbVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        zlbVar2 = zlbVar;
                    } else {
                        e.a(canvas, this.W, false);
                    }
                    zlbVar = zlbVar2;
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
                    zlbVar2 = zlbVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = hm.P;
                rectF.set(-zn9Var.S, f5, hm.L(12.0f) + r3, this.h0);
                wn3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - hm.L(12.0f), 0.0f, ((zn9Var.C + zn9Var.T) - rect.left) - rect.right, this.h0);
                wn3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        p(canvas);
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        Rect rect = this.b;
        yn9 yn9Var = this.b0;
        if (yn9Var != null && yn9Var.o(characterStyle, nm9Var)) {
            nm9Var.e = (i0() + rect.left) - yn9Var.n();
            nm9Var.f = i + rect.top;
            return true;
        }
        zlb zlbVar = this.Y;
        int childCount = zlbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rlb rlbVar = zlbVar.e(i2).b;
            if (rlbVar instanceof yn9) {
                if (((yn9) rlbVar).o(characterStyle, nm9Var)) {
                    nm9Var.e = ((r6.b() + rect.left) - this.j0) - r7.n();
                    nm9Var.f = r6.c() + i + rect.top + this.c0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ylb
    public final void g(rlb rlbVar, int i) {
    }
}
