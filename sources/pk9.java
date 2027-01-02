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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pk9 extends wj9 implements jqe {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final ci6 F0;
    public final kkc c0;
    public final kqe d0;
    public final ArrayList e0;
    public final ote[] f0;
    public final zk9 g0;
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
    public zk9 w0;
    public float x0;
    public float y0;
    public boolean z0;

    public pk9(al9 al9Var, Rect rect, int i, kkc kkcVar) {
        super(al9Var, rect, i);
        int i2;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new ci6(this, (byte) 28);
        Rect rect2 = this.b;
        rect2.top = pm.M(10.0f) + rect2.top;
        this.c0 = kkcVar;
        this.j0 = this.c;
        zk9 zk9Var = null;
        kqe kqeVar = new kqe(a.b, this, null);
        this.d0 = kqeVar;
        kqeVar.setOrientation(0);
        kqeVar.setRowOrderPreserved(true);
        kqeVar.setDrawLines(kkcVar.bordered);
        kqeVar.setStriped(kkcVar.striped);
        kqeVar.setRtl(al9Var.H());
        kqeVar.setFillWidth(false);
        kqeVar.setBalancedColumns(true);
        if (kkcVar.compact) {
            int M = pm.M(5.0f);
            int M2 = pm.M(5.0f);
            int M3 = pm.M(5.0f);
            if (kqeVar.w != M || kqeVar.r != M2 || kqeVar.s != M3) {
                kqeVar.w = M;
                kqeVar.r = M2;
                kqeVar.s = M3;
                kqeVar.requestLayout();
            }
        }
        kqeVar.setMinimumCellHeight(pm.M(kkcVar.compact ? 18.0f : 36.0f));
        if (kkcVar.rows.isEmpty()) {
            i2 = 0;
        } else {
            elc elcVar = kkcVar.rows.get(0);
            i2 = 0;
            for (int i3 = 0; i3 < elcVar.cells.size(); i3++) {
                int i4 = elcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
        for (int i5 = 0; i5 < kkcVar.rows.size(); i5++) {
            elc elcVar2 = kkcVar.rows.get(i5);
            int i6 = 0;
            for (int i7 = 0; i7 < elcVar2.cells.size(); i7++) {
                dlc dlcVar = elcVar2.cells.get(i7);
                int i8 = dlcVar.colspan;
                i8 = i8 == 0 ? 1 : i8;
                int i9 = dlcVar.rowspan;
                i9 = i9 == 0 ? 1 : i9;
                qrc qrcVar = dlcVar.text;
                kqe kqeVar2 = this.d0;
                if (qrcVar != null) {
                    kqeVar2.c(dlcVar, i6, i5, i8);
                } else {
                    kqeVar2.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        this.d0.setColumnCount(i2);
        this.d0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.d0.getMeasuredWidth();
        this.m0 = this.d0.getMeasuredHeight();
        this.n0 = Math.max(0, measuredWidth - this.j0);
        qrc qrcVar2 = kkcVar.title;
        if (qrcVar2 == null || (qrcVar2 instanceof fsc) || TextUtils.isEmpty(al9.w(qrcVar2))) {
            this.g0 = null;
            this.h0 = 0;
        } else {
            zk9 zk9Var2 = new zk9(al9Var, al9Var.l(kkcVar.title, al9.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = zk9Var2;
            zk9Var2.r = true;
            this.h0 = pm.M(9.0f) + zk9Var2.b.getHeight();
            zk9Var = zk9Var2;
        }
        int r = zk9Var != null ? zk9Var.r() : 0;
        boolean C = al9Var.C();
        int i10 = this.j0;
        int max = C ? Math.max(0, i10) : Math.max(0, Math.min(i10, Math.max(measuredWidth, r)));
        this.k0 = max;
        this.l0 = max;
        for (int i11 = 0; i11 < this.d0.getChildCount(); i11++) {
            eqe e = this.d0.e(i11);
            dqe dqeVar = e.b;
            if (dqeVar instanceof zk9) {
                this.e0.add((zk9) dqeVar);
                this.i0.add(new ok9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        zk9 zk9Var3 = this.g0;
        if (zk9Var3 != null) {
            arrayList.add(zk9Var3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (ote[]) arrayList.toArray(new ote[0]);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return pm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        return L();
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.f0;
    }

    @Override // wj9
    public final boolean Q() {
        if (this.v0) {
            return true;
        }
        OverScroller overScroller = this.E0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // wj9
    public final void U() {
        zk9 zk9Var = this.g0;
        if (zk9Var != null) {
            zk9Var.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zk9) obj).k(this.b0);
        }
    }

    @Override // wj9
    public final void W() {
        zk9 zk9Var = this.g0;
        if (zk9Var != null) {
            zk9Var.f(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zk9) obj).f(this.b0);
        }
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        zk9 zk9Var = this.g0;
        if (zk9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            zk9Var.d(canvas, zk9Var.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        al9 al9Var = this.a;
        int i = al9Var.S;
        qg2 qg2Var = al9Var.z;
        float f = -i;
        int i2 = al9Var.C + al9Var.T;
        Rect rect = this.b;
        canvas.saveLayerAlpha(f, 0.0f, (i2 - rect.left) - rect.right, this.m0, jq7.d4, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        kqe kqeVar = this.d0;
        int childCount = kqeVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            kqeVar.e(i3).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set(-al9Var.S, 0.0f, pm.M(12.0f) + r2, this.m0);
        qg2Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(r5 - pm.M(12.0f), 0.0f, ((al9Var.C + al9Var.T) - rect.left) - rect.right, this.m0);
        qg2Var.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i = this.n0;
        eqe eqeVar = null;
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
        zk9 zk9Var = this.g0;
        if (zk9Var != null && motionEvent.getY() < i4) {
            float l0 = l0();
            motionEvent.offsetLocation(-l0, 0.0f);
            boolean t = zk9Var.t(motionEvent);
            motionEvent.offsetLocation(l0, 0.0f);
            if (t) {
                this.w0 = zk9Var;
                this.x0 = l0;
                this.y0 = 0.0f;
                this.z0 = true;
            }
        }
        if (!this.z0) {
            float x2 = motionEvent.getX();
            float f2 = x2 + this.o0;
            float y = motionEvent.getY() - i4;
            kqe kqeVar = this.d0;
            int childCount = kqeVar.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                eqe e = kqeVar.e(i5);
                if (e.b instanceof zk9) {
                    if (f2 >= e.p && f2 < r13 + e.k) {
                        if (y >= e.q && y < r13 + e.l) {
                            eqeVar = e;
                            break;
                        }
                    }
                }
                i5++;
            }
            if (eqeVar != null) {
                this.w0 = (zk9) eqeVar.b;
                this.x0 = eqeVar.b() - this.o0;
                this.y0 = eqeVar.c() + i4;
                this.w0.V.set(eqeVar.p - eqeVar.b(), eqeVar.q - eqeVar.c(), (eqeVar.p + eqeVar.k) - eqeVar.b(), (eqeVar.q + eqeVar.l) - eqeVar.c());
                motionEvent.offsetLocation(-this.x0, -this.y0);
                this.z0 = this.w0.t(motionEvent);
                motionEvent.offsetLocation(this.x0, this.y0);
            }
        }
        return this.z0 || i > 0;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        zk9 zk9Var = this.g0;
        if (zk9Var != null) {
            zk9Var.c = (l0() + i) - zk9Var.n();
            zk9Var.d = i2;
            zk9Var.e = i3;
        }
        kqe kqeVar = this.d0;
        int childCount = kqeVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            eqe e = kqeVar.e(i4);
            dqe dqeVar = e.b;
            if (dqeVar instanceof zk9) {
                zk9 zk9Var2 = (zk9) dqeVar;
                zk9Var2.c = ((e.b() + i) - this.o0) - zk9Var2.n();
                zk9Var2.d = e.c() + this.h0 + i2;
                zk9Var2.e = i3;
            }
        }
    }

    @Override // jqe
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override // jqe
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override // jqe
    public final Paint getStripPaint() {
        j0();
        return this.s0;
    }

    @Override // jqe
    public final dqe j(dlc dlcVar, int i) {
        if (dlcVar == null) {
            return null;
        }
        int Q = al9.Q(0, 14);
        qrc qrcVar = dlcVar.text;
        al9 al9Var = this.a;
        zk9 zk9Var = new zk9(al9Var, al9Var.l(qrcVar, Q), i, dlcVar.align_right ? Layout.Alignment.ALIGN_OPPOSITE : dlcVar.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
        zk9Var.r = true;
        return zk9Var;
    }

    public final void j0() {
        if (this.p0 == null) {
            Paint paint = new Paint(1);
            this.p0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.p0.setStrokeWidth(pm.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(pm.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        al9 al9Var = this.a;
        int u0 = eve.u0(al9Var.D() ? eve.dl : eve.cl, al9Var.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        this.r0.setColor(eve.u0(al9Var.D() ? eve.bl : eve.al, al9Var.D));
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

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        wj9.m(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i >= arrayList.size()) {
                return;
            }
            zk9 zk9Var = (zk9) arrayList.get(i);
            if (zk9Var != null && (staticLayout = zk9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                    spannableStringBuilder.append(", ");
                }
                spannableStringBuilder.append(staticLayout.getText());
            }
            i++;
        }
    }

    public final int l0() {
        zk9 zk9Var = this.g0;
        if (zk9Var == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = zk9Var.h;
        return Math.round(((i - (i2 - r0)) / 2.0f) - zk9Var.f);
    }

    @Override // wj9
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override // wj9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        kqe kqeVar;
        int i2;
        int i3;
        qg2 qg2Var;
        zk9 zk9Var;
        ln lnVar;
        ln lnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        zk9 zk9Var2 = this.g0;
        if (zk9Var2 == null || (lnVar2 = zk9Var2.I) == null || lnVar2.a.isEmpty()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            pn.drawAnimatedEmojis(canvas, zk9Var2.b, zk9Var2.I, 0.0f, zk9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
            ln lnVar3 = ((zk9) arrayList.get(i4)).I;
            if (lnVar3 == null || lnVar3.a.isEmpty()) {
                i4++;
            } else {
                al9 al9Var = this.a;
                int i5 = al9Var.S;
                qg2 qg2Var2 = al9Var.z;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i5, 0.0f, ((al9Var.C + al9Var.T) - rect.left) - rect.right, this.m0, jq7.d4, 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                kqe kqeVar2 = this.d0;
                int childCount = kqeVar2.getChildCount();
                int i6 = 0;
                while (i6 < childCount) {
                    dqe dqeVar = kqeVar2.e(i6).b;
                    if (!(dqeVar instanceof zk9) || (lnVar = (zk9Var = (zk9) dqeVar).I) == null || lnVar.a.isEmpty()) {
                        i = saveLayerAlpha;
                        kqeVar = kqeVar2;
                        i2 = childCount;
                        i3 = i6;
                        qg2Var = qg2Var2;
                    } else {
                        canvas.save();
                        canvas.translate(r6.b(), r6.c());
                        kqeVar = kqeVar2;
                        i2 = childCount;
                        i3 = i6;
                        qg2Var = qg2Var2;
                        i = saveLayerAlpha;
                        pn.drawAnimatedEmojis(canvas, zk9Var.b, zk9Var.I, 0.0f, zk9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                        canvas.restore();
                    }
                    i6 = i3 + 1;
                    qg2Var2 = qg2Var;
                    kqeVar2 = kqeVar;
                    childCount = i2;
                    saveLayerAlpha = i;
                }
                int i7 = saveLayerAlpha;
                qg2 qg2Var3 = qg2Var2;
                canvas.restore();
                RectF rectF = pm.P;
                rectF.set(-al9Var.S, 0.0f, pm.M(12.0f) + r3, this.m0);
                qg2Var3.l(canvas, rectF, 0, 1.0f);
                rectF.set(r4 - pm.M(12.0f), 0.0f, ((al9Var.C + al9Var.T) - rect.left) - rect.right, this.m0);
                qg2Var3.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i7);
                z2 = true;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override // wj9
    public final void u(Canvas canvas) {
        ok9 ok9Var;
        float f;
        int i;
        kqe kqeVar;
        int i2;
        int i3;
        rj7 rj7Var = this.O;
        if (rj7Var != null && rj7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && rj7Var.d((pj7) arrayList.get(0)) >= 0) {
                float c = rj7Var.c((pj7) arrayList.get(0));
                float f2 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                zk9 zk9Var = this.g0;
                if (zk9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    zk9Var.d(canvas, zk9Var.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                al9 al9Var = this.a;
                int i4 = al9Var.S;
                qg2 qg2Var = al9Var.z;
                float f3 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i4, 0.0f, ((al9Var.C + al9Var.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                kqe kqeVar2 = this.d0;
                int childCount = kqeVar2.getChildCount();
                int i5 = 0;
                int i6 = 0;
                while (i5 < childCount) {
                    float f4 = f3;
                    eqe e = kqeVar2.e(i5);
                    if (i6 >= arrayList.size() || ((ok9) arrayList.get(i6)).b != e) {
                        ok9Var = null;
                    } else {
                        ok9Var = (ok9) arrayList.get(i6);
                        i6++;
                    }
                    int i7 = i6;
                    if (ok9Var == null) {
                        e.a(canvas, this.b0, true);
                    } else if (rj7Var.i(ok9Var)) {
                        if (rj7Var.g(ok9Var)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof zk9) {
                                canvas.save();
                                f = f2;
                                canvas.translate(e.b(), e.c());
                                ((zk9) e.b).m(canvas, rj7Var.g(ok9Var) ? rj7Var.e : -1, rj7Var.g(ok9Var) ? rj7Var.f : f);
                                canvas.restore();
                            } else {
                                f = f2;
                            }
                        } else {
                            f = f2;
                            float c2 = rj7Var.c(ok9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 <= f || e.b == null) {
                                    i = saveLayerAlpha;
                                    kqeVar = kqeVar2;
                                    i2 = childCount;
                                    i3 = i5;
                                    e.a(canvas, this.b0, false);
                                } else {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    kqeVar = kqeVar2;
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
                                kqeVar2 = kqeVar;
                            }
                        }
                        i = saveLayerAlpha;
                        kqeVar = kqeVar2;
                        i2 = childCount;
                        i3 = i5;
                        i5 = i3 + 1;
                        saveLayerAlpha = i;
                        f3 = f4;
                        i6 = i7;
                        f2 = f;
                        childCount = i2;
                        kqeVar2 = kqeVar;
                    } else {
                        e.a(canvas, this.b0, false);
                    }
                    kqeVar = kqeVar2;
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
                    kqeVar2 = kqeVar;
                }
                float f5 = f2;
                int i8 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = pm.P;
                rectF.set(-al9Var.S, f5, pm.M(12.0f) + r3, this.m0);
                qg2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(r3 - pm.M(12.0f), 0.0f, ((al9Var.C + al9Var.T) - rect.left) - rect.right, this.m0);
                qg2Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i8);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override // wj9
    public final boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        Rect rect = this.b;
        zk9 zk9Var = this.g0;
        if (zk9Var != null && zk9Var.o(characterStyle, pj9Var)) {
            pj9Var.e = (l0() + rect.left) - zk9Var.n();
            pj9Var.f = i + rect.top;
            return true;
        }
        kqe kqeVar = this.d0;
        int childCount = kqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            dqe dqeVar = kqeVar.e(i2).b;
            if (dqeVar instanceof zk9) {
                if (((zk9) dqeVar).o(characterStyle, pj9Var)) {
                    pj9Var.e = ((r6.b() + rect.left) - this.o0) - r7.n();
                    pj9Var.f = r6.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jqe
    public final void b(dqe dqeVar, int i) {
    }
}
