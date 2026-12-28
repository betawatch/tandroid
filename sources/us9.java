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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class us9 extends bs9 implements fee {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final bv6 F0;
    public final TL_iv.pageBlockTable c0;
    public final gee d0;
    public final ArrayList e0;
    public final mhe[] f0;
    public final et9 g0;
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
    public et9 w0;
    public float x0;
    public float y0;
    public boolean z0;

    public us9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(ft9Var, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new bv6(this, (byte) 25);
        Rect rect2 = this.b;
        rect2.top = nm.M(10.0f) + rect2.top;
        this.c0 = pageblocktable;
        this.j0 = this.c;
        et9 et9Var = null;
        gee geeVar = new gee(a.b, this, null);
        this.d0 = geeVar;
        geeVar.setOrientation(0);
        geeVar.setRowOrderPreserved(true);
        geeVar.setDrawLines(pageblocktable.bordered);
        geeVar.setStriped(pageblocktable.striped);
        geeVar.setRtl(ft9Var.H());
        geeVar.setFillWidth(false);
        geeVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = nm.M(5.0f);
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            if (geeVar.w != M || geeVar.r != M2 || geeVar.s != M3) {
                geeVar.w = M;
                geeVar.r = M2;
                geeVar.s = M3;
                geeVar.requestLayout();
            }
        }
        geeVar.setMinimumCellHeight(nm.M(pageblocktable.compact ? 18.0f : 36.0f));
        if (pageblocktable.rows.isEmpty()) {
            i2 = 0;
        } else {
            rhc rhcVar = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i3 = 0; i3 < rhcVar.cells.size(); i3++) {
                int i4 = rhcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
        for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
            rhc rhcVar2 = pageblocktable.rows.get(i5);
            int i6 = 0;
            for (int i7 = 0; i7 < rhcVar2.cells.size(); i7++) {
                qhc qhcVar = rhcVar2.cells.get(i7);
                int i8 = qhcVar.colspan;
                i8 = i8 == 0 ? 1 : i8;
                int i9 = qhcVar.rowspan;
                i9 = i9 == 0 ? 1 : i9;
                TL_iv.RichText richText = qhcVar.text;
                gee geeVar2 = this.d0;
                if (richText != null) {
                    geeVar2.c(qhcVar, i6, i5, i8);
                } else {
                    geeVar2.b(i6, i5, i8, i9);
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
        if (richText2 == null || (richText2 instanceof TL_iv.textEmpty) || TextUtils.isEmpty(ft9.w(richText2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            et9 et9Var2 = new et9(ft9Var, ft9Var.l(pageblocktable.title, ft9.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = et9Var2;
            et9Var2.r = true;
            this.h0 = nm.M(9.0f) + et9Var2.b.getHeight();
            et9Var = et9Var2;
        }
        int r = et9Var != null ? et9Var.r() : 0;
        boolean C = ft9Var.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            aee e = this.d0.e(i11);
            zde zdeVar = e.b;
            if (zdeVar instanceof et9) {
                this.e0.add((et9) zdeVar);
                this.i0.add(new ts9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        et9 et9Var3 = this.g0;
        if (et9Var3 != null) {
            arrayList.add(et9Var3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (mhe[]) arrayList.toArray(new mhe[0]);
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return nm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // bs9
    public final int K() {
        return L();
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // bs9
    public final mhe[] M() {
        return this.f0;
    }

    @Override // bs9
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // bs9
    public final void U() {
        et9 et9Var = this.g0;
        if (et9Var != null) {
            et9Var.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((et9) obj).k(this.b0);
        }
    }

    @Override // bs9
    public final void W() {
        et9 et9Var = this.g0;
        if (et9Var != null) {
            et9Var.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((et9) obj).h(this.b0);
        }
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        et9 et9Var = this.g0;
        if (et9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            et9Var.d(canvas, et9Var.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        ft9 ft9Var = this.a;
        int i = ft9Var.S;
        bl2 bl2Var = ft9Var.z;
        float f = -i;
        int i2 = ft9Var.C + ft9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, yv7.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        gee geeVar = this.d0;
        int childCount = geeVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            geeVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set(-ft9Var.S, 0.0f, nm.M(12.0f) + r2, this.m0);
        bl2Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - nm.M(12.0f), 0.0f, ((ft9Var.C + ft9Var.T) - rect.left) - rect.right, this.m0);
        bl2Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        aee aeeVar = null;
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
        et9 et9Var = this.g0;
        if (et9Var != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = et9Var.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = et9Var;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            gee geeVar = this.d0;
            int childCount = geeVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                aee e = geeVar.e(i5);
                if (e.b instanceof et9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            aeeVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (aeeVar != null) {
                this.w0 = (et9) aeeVar.b;
                this.x0 = aeeVar.b() - this.o0;
                this.y0 = aeeVar.c() + i4;
                this.w0.V.set(aeeVar.p - aeeVar.b(), aeeVar.q - aeeVar.c(), (aeeVar.p + aeeVar.k) - aeeVar.b(), (aeeVar.q + aeeVar.l) - aeeVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // bs9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        et9 et9Var = this.g0;
        if (et9Var != null) {
            et9Var.c = (l0() + i) - et9Var.n();
            et9Var.d = i2;
            et9Var.e = i3;
        }
        gee geeVar = this.d0;
        int childCount = geeVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            aee e = geeVar.e(i4);
            zde zdeVar = e.b;
            if (zdeVar instanceof et9) {
                et9 et9Var2 = (et9) zdeVar;
                et9Var2.c = ((e.b() + i) - this.o0) - et9Var2.n();
                et9Var2.d = e.c() + this.h0 + i2;
                et9Var2.e = i3;
            }
        }
    }

    @Override // fee
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // fee
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // fee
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
        ft9 ft9Var = this.a;
        int u0 = aje.u0(ft9Var.D() ? aje.dl : aje.cl, ft9Var.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(aje.u0(ft9Var.D() ? aje.bl : aje.al, ft9Var.D));
        this.s0.setColor(167772160);
    }

    @Override // fee
    public final zde k(qhc qhcVar, int i) {
        if (qhcVar == null) {
            return null;
        }
        int Q = ft9.Q(0, 14);
        TL_iv.RichText richText = qhcVar.text;
        ft9 ft9Var = this.a;
        et9 et9Var = new et9(ft9Var, ft9Var.l(richText, Q), i, qhcVar.align_right ? Layout.Alignment.ALIGN_OPPOSITE : qhcVar.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        et9Var.r = true;
        return et9Var;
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

    @Override // bs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        bs9.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            et9 et9Var = (et9) arrayList.get(i);
            if (et9Var != null && (staticLayout = et9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        et9 et9Var = this.g0;
        if (et9Var == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = et9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - et9Var.f);
    }

    @Override // bs9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // bs9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        gee geeVar;
        int i2;
        int i3;
        bl2 bl2Var;
        et9 et9Var;
        jn jnVar;
        jn jnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        et9 et9Var2 = this.g0;
        if (et9Var2 == null || (jnVar2 = et9Var2.I) == null || jnVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            nn.drawAnimatedEmojis(canvas, et9Var2.b, et9Var2.I, 0.0f, et9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            jn jnVar3 = ((et9) arrayList.get(i4)).I;
            if (jnVar3 == null || jnVar3.a.isEmpty()) {
                i4++;
            } else {
                ft9 ft9Var = this.a;
                int i5 = ft9Var.S;
                bl2 bl2Var2 = ft9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((ft9Var.C + ft9Var.T) - rect.left) - rect.right, this.m0, yv7.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                gee geeVar2 = this.d0;
                int childCount = geeVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    zde zdeVar = geeVar2.e(i6).b;
                    if (!(zdeVar instanceof et9) || (jnVar = (et9Var = (et9) zdeVar).I) == null || jnVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        geeVar = geeVar2;
                        i2 = childCount;
                        i3 = i6;
                        bl2Var = bl2Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        geeVar = geeVar2;
                        i2 = childCount;
                        i3 = i6;
                        bl2Var = bl2Var2;
                        i = saveLayerAlpha;
                        nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, et9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    bl2Var2 = bl2Var;
                    geeVar2 = geeVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                bl2 bl2Var3 = bl2Var2;
                canvas.restore();
                RectF rectF = nm.P;
                rectF.set(-ft9Var.S, 0.0f, nm.M(12.0f) + r3, this.m0);
                bl2Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - nm.M(12.0f), 0.0f, ((ft9Var.C + ft9Var.T) - rect.left) - rect.right, this.m0);
                bl2Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // bs9
    public final void u(Canvas canvas) {
        ts9 ts9Var;
        float f;
        int i;
        gee geeVar;
        int i2;
        int i3;
        hp7 hp7Var = this.O;
        if (hp7Var != null && hp7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && hp7Var.d((fp7) arrayList.get(0)) >= 0) {
                float c = hp7Var.c((fp7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                et9 et9Var = this.g0;
                if (et9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    et9Var.d(canvas, et9Var.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                ft9 ft9Var = this.a;
                int i4 = ft9Var.S;
                bl2 bl2Var = ft9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((ft9Var.C + ft9Var.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                gee geeVar2 = this.d0;
                int childCount = geeVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    aee e = geeVar2.e(i5);
                    if (i6 >= arrayList.size() || ((ts9) arrayList.get(i6)).b != e) {
                        ts9Var = null;
                    } else {
                        ts9Var = (ts9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (ts9Var == null) {
                        e.a(canvas, this.b0, true);
                    } else if (hp7Var.i(ts9Var)) {
                        if (hp7Var.g(ts9Var)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof et9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((et9) e.b).m(canvas, hp7Var.g(ts9Var) ? hp7Var.e : -1, hp7Var.g(ts9Var) ? hp7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = hp7Var.c(ts9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    geeVar = geeVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    geeVar = geeVar2;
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
                                geeVar2 = geeVar;
                            }
                        }
                        i = saveLayerAlpha;
                        geeVar = geeVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        geeVar2 = geeVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    geeVar = geeVar2;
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
                    geeVar2 = geeVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = nm.P;
                rectF.set(-ft9Var.S, f5, nm.M(12.0f) + r3, this.m0);
                bl2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - nm.M(12.0f), 0.0f, ((ft9Var.C + ft9Var.T) - rect.left) - rect.right, this.m0);
                bl2Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // bs9
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        Rect rect = this.b;
        et9 et9Var = this.g0;
        if (et9Var != null && et9Var.o(characterStyle, tr9Var)) {
            tr9Var.e = (l0() + rect.left) - et9Var.n();
            tr9Var.f = i + rect.top;
            return true;
        }
        gee geeVar = this.d0;
        int childCount = geeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zde zdeVar = geeVar.e(i2).b;
            if (zdeVar instanceof et9) {
                if (((et9) zdeVar).o(characterStyle, tr9Var)) {
                    tr9Var.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    tr9Var.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fee
    public final void i(zde zdeVar, int i) {
    }
}
