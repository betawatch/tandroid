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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mu9 extends tt9 implements bhe {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final hw6 F0;
    public final TL_iv.pageBlockTable c0;
    public final che d0;
    public final ArrayList e0;
    public final ike[] f0;
    public final wu9 g0;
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
    public wu9 w0;
    public float x0;
    public float y0;
    public boolean z0;

    public mu9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(xu9Var, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new hw6(this, (byte) 25);
        Rect rect2 = this.b;
        rect2.top = nm.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        wu9 wu9Var = null;
        che cheVar = new che(a.b, this, null);
        this.d0 = cheVar;
        cheVar.setOrientation(0);
        cheVar.setRowOrderPreserved(true);
        cheVar.setDrawLines(pageblocktable.bordered);
        cheVar.setStriped(pageblocktable.striped);
        cheVar.setRtl(xu9Var.H());
        cheVar.setFillWidth(false);
        cheVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = nm.M(5.0f);
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            if (cheVar.w != M || cheVar.r != M2 || cheVar.s != M3) {
                cheVar.w = M;
                cheVar.r = M2;
                cheVar.s = M3;
                cheVar.requestLayout();
            }
        }
        cheVar.setMinimumCellHeight(nm.M(pageblocktable.compact ? 18.0f : 36.0f));
        if (pageblocktable.rows.isEmpty()) {
            i2 = 0;
        } else {
            jkc jkcVar = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i3 = 0; i3 < jkcVar.cells.size(); i3++) {
                int i4 = jkcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
        for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
            jkc jkcVar2 = pageblocktable.rows.get(i5);
            int i6 = 0;
            for (int i7 = 0; i7 < jkcVar2.cells.size(); i7++) {
                ikc ikcVar = jkcVar2.cells.get(i7);
                int i8 = ikcVar.colspan;
                i8 = i8 == 0 ? 1 : i8;
                int i9 = ikcVar.rowspan;
                i9 = i9 == 0 ? 1 : i9;
                TL_iv.RichText richText = ikcVar.text;
                che cheVar2 = this.d0;
                if (richText != null) {
                    cheVar2.c(ikcVar, i6, i5, i8);
                } else {
                    cheVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(xu9.w(richText2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            wu9 wu9Var2 = new wu9(xu9Var, xu9Var.l(pageblocktable.title, xu9.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = wu9Var2;
            wu9Var2.r = true;
            this.h0 = nm.M(9.0f) + wu9Var2.b.getHeight();
            wu9Var = wu9Var2;
        }
        int r = wu9Var != null ? wu9Var.r() : 0;
        boolean C = xu9Var.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            wge e = this.d0.e(i11);
            vge vgeVar = e.b;
            if (vgeVar instanceof wu9) {
                this.e0.add((wu9) vgeVar);
                this.i0.add(new lu9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        wu9 wu9Var3 = this.g0;
        if (wu9Var3 != null) {
            arrayList.add(wu9Var3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (ike[]) arrayList.toArray(new ike[0]);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return nm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // tt9
    public final int K() {
        return L();
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // tt9
    public final ike[] M() {
        return this.f0;
    }

    @Override // tt9
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // tt9
    public final void U() {
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wu9) obj).k(this.b0);
        }
    }

    @Override // tt9
    public final void W() {
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wu9) obj).h(this.b0);
        }
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            wu9Var.d(canvas, wu9Var.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        xu9 xu9Var = this.a;
        int i = xu9Var.S;
        cl2 cl2Var = xu9Var.z;
        float f = -i;
        int i2 = xu9Var.C + xu9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, ex7.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            cheVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set(-xu9Var.S, 0.0f, nm.M(12.0f) + r2, this.m0);
        cl2Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
        cl2Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        wge wgeVar = null;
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
        wu9 wu9Var = this.g0;
        if (wu9Var != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = wu9Var.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = wu9Var;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            che cheVar = this.d0;
            int childCount = cheVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                wge e = cheVar.e(i5);
                if (e.b instanceof wu9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            wgeVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (wgeVar != null) {
                this.w0 = (wu9) wgeVar.b;
                this.x0 = wgeVar.b() - this.o0;
                this.y0 = wgeVar.c() + i4;
                this.w0.V.set(wgeVar.p - wgeVar.b(), wgeVar.q - wgeVar.c(), (wgeVar.p + wgeVar.k) - wgeVar.b(), (wgeVar.q + wgeVar.l) - wgeVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // tt9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        wu9 wu9Var = this.g0;
        if (wu9Var != null) {
            wu9Var.c = (l0() + i) - wu9Var.n();
            wu9Var.d = i2;
            wu9Var.e = i3;
        }
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            wge e = cheVar.e(i4);
            vge vgeVar = e.b;
            if (vgeVar instanceof wu9) {
                wu9 wu9Var2 = (wu9) vgeVar;
                wu9Var2.c = ((e.b() + i) - this.o0) - wu9Var2.n();
                wu9Var2.d = e.c() + this.h0 + i2;
                wu9Var2.e = i3;
            }
        }
    }

    @Override // bhe
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // bhe
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // bhe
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
            this.p0.setStrokeWidth(nm.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(nm.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        xu9 xu9Var = this.a;
        int u0 = yle.u0(xu9Var.D() ? yle.dl : yle.cl, xu9Var.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(yle.u0(xu9Var.D() ? yle.bl : yle.al, xu9Var.D));
        this.s0.setColor(167772160);
    }

    @Override // bhe
    public final vge k(ikc ikcVar, int i) {
        if (ikcVar == null) {
            return null;
        }
        int Q = xu9.Q(0, 14);
        TL_iv.RichText richText = ikcVar.text;
        xu9 xu9Var = this.a;
        wu9 wu9Var = new wu9(xu9Var, xu9Var.l(richText, Q), i, ikcVar.align_right ? Layout.Alignment.ALIGN_OPPOSITE : ikcVar.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        wu9Var.r = true;
        return wu9Var;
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

    @Override // tt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        tt9.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            wu9 wu9Var = (wu9) arrayList.get(i);
            if (wu9Var != null && (staticLayout = wu9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        wu9 wu9Var = this.g0;
        if (wu9Var == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = wu9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - wu9Var.f);
    }

    @Override // tt9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // tt9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        che cheVar;
        int i2;
        int i3;
        cl2 cl2Var;
        wu9 wu9Var;
        jn jnVar;
        jn jnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        wu9 wu9Var2 = this.g0;
        if (wu9Var2 == null || (jnVar2 = wu9Var2.I) == null || jnVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            nn.drawAnimatedEmojis(canvas, wu9Var2.b, wu9Var2.I, 0.0f, wu9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            jn jnVar3 = ((wu9) arrayList.get(i4)).I;
            if (jnVar3 == null || jnVar3.a.isEmpty()) {
                i4++;
            } else {
                xu9 xu9Var = this.a;
                int i5 = xu9Var.S;
                cl2 cl2Var2 = xu9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0, ex7.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                che cheVar2 = this.d0;
                int childCount = cheVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    vge vgeVar = cheVar2.e(i6).b;
                    if (!(vgeVar instanceof wu9) || (jnVar = (wu9Var = (wu9) vgeVar).I) == null || jnVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        cheVar = cheVar2;
                        i2 = childCount;
                        i3 = i6;
                        cl2Var = cl2Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        cheVar = cheVar2;
                        i2 = childCount;
                        i3 = i6;
                        cl2Var = cl2Var2;
                        i = saveLayerAlpha;
                        nn.drawAnimatedEmojis(canvas, wu9Var.b, wu9Var.I, 0.0f, wu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    cl2Var2 = cl2Var;
                    cheVar2 = cheVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                cl2 cl2Var3 = cl2Var2;
                canvas.restore();
                RectF rectF = nm.P;
                rectF.set(-xu9Var.S, 0.0f, nm.M(12.0f) + r3, this.m0);
                cl2Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
                cl2Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // tt9
    public final void u(Canvas canvas) {
        lu9 lu9Var;
        float f;
        int i;
        che cheVar;
        int i2;
        int i3;
        mq7 mq7Var = this.O;
        if (mq7Var != null && mq7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && mq7Var.d((kq7) arrayList.get(0)) >= 0) {
                float c = mq7Var.c((kq7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                wu9 wu9Var = this.g0;
                if (wu9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    wu9Var.d(canvas, wu9Var.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                xu9 xu9Var = this.a;
                int i4 = xu9Var.S;
                cl2 cl2Var = xu9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                che cheVar2 = this.d0;
                int childCount = cheVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    wge e = cheVar2.e(i5);
                    if (i6 >= arrayList.size() || ((lu9) arrayList.get(i6)).b != e) {
                        lu9Var = null;
                    } else {
                        lu9Var = (lu9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (lu9Var == null) {
                        e.a(canvas, this.b0, true);
                    } else if (mq7Var.i(lu9Var)) {
                        if (mq7Var.g(lu9Var)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof wu9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((wu9) e.b).m(canvas, mq7Var.g(lu9Var) ? mq7Var.e : -1, mq7Var.g(lu9Var) ? mq7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = mq7Var.c(lu9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    cheVar = cheVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    cheVar = cheVar2;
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
                                cheVar2 = cheVar;
                            }
                        }
                        i = saveLayerAlpha;
                        cheVar = cheVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        cheVar2 = cheVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    cheVar = cheVar2;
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
                    cheVar2 = cheVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = nm.P;
                rectF.set(-xu9Var.S, f5, nm.M(12.0f) + r3, this.m0);
                cl2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - nm.M(12.0f), 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, this.m0);
                cl2Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // tt9
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        Rect rect = this.b;
        wu9 wu9Var = this.g0;
        if (wu9Var != null && wu9Var.o(characterStyle, lt9Var)) {
            lt9Var.e = (l0() + rect.left) - wu9Var.n();
            lt9Var.f = i + rect.top;
            return true;
        }
        che cheVar = this.d0;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vge vgeVar = cheVar.e(i2).b;
            if (vgeVar instanceof wu9) {
                if (((wu9) vgeVar).o(characterStyle, lt9Var)) {
                    lt9Var.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    lt9Var.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bhe
    public final void i(vge vgeVar, int i) {
    }
}
