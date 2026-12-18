// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m0a extends yz9 {
    public OverScroller A0;
    public final zi7 B0;
    public final c1a c0;
    public final c1a[] d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public int h0;
    public float i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    private final Path o0;
    public final y2c p0;
    public Drawable q0;
    public int r0;
    public boolean s0;
    public final String t0;
    public final SpannableString u0;
    public final String v0;
    public final int w0;
    public int x0;
    public int y0;
    public VelocityTracker z0;

    public m0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, m0a m0aVar) {
        super(d1aVar, rect, i);
        StaticLayout staticLayout;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.B0 = new zi7(this, (byte) 20);
        this.e0 = this.c;
        this.v0 = pageblockpreformatted.language;
        String w = d1a.w(pageblockpreformatted.text);
        this.t0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.u0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.w0 = i2;
        if (spannableString.length() > 0) {
            a1a a1aVar = new a1a(this.a, 8, false);
            a1aVar.e = i2;
            spannableString.setSpan(a1aVar, 0, spannableString.length(), 33);
            spannableString.setSpan(new wz9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (m0aVar != null) {
                CharSequence charSequence = m0aVar.u0;
                if (charSequence instanceof vn2) {
                    vn2 vn2Var = (vn2) charSequence;
                    if (!vn2Var.a) {
                        charSequence = vn2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof vn2) {
                        ((vn2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (a1a a1aVar2 : (a1a[]) append.getSpans(0, append.length(), a1a.class)) {
                        append.removeSpan(a1aVar2);
                    }
                    a1a a1aVar3 = new a1a(this.a, 8, false);
                    a1aVar3.e = this.w0;
                    append.setSpan(a1aVar3, 0, append.length(), 33);
                    xn2[] xn2VarArr = (xn2[]) append.getSpans(0, append.length(), xn2.class);
                    for (int i3 = 0; i3 < xn2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(xn2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(xn2VarArr[i3]);
                        append.removeSpan(xn2VarArr[i3]);
                        append.setSpan(xn2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    vn2 vn2Var2 = new vn2(this.u0);
                    vn2Var2.c = append;
                    this.u0 = vn2Var2;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.u0;
                ao2.c(spannableString2, 0, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        c1a c1aVar = new c1a(d1aVar, this.u0, cm.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.c0 = c1aVar;
        this.d0 = new c1a[]{c1aVar};
        if (!TextUtils.isEmpty(this.v0)) {
            this.p0 = new y2c(this.v0, Math.max(8, hwa.S0 - 4), null);
        }
        int M = cm.M(28.0f) + cm.M(14.0f) + (this.p0 != null ? cm.M(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, c1aVar.h - c1aVar.f) + (cm.M(14.0f) << 1);
        if (this.p0 == null && (staticLayout = c1aVar.b) != null && staticLayout.getLineCount() > 0) {
            max = ny6.c(36.0f, cm.M(14.0f) + (((int) Math.ceil(c1aVar.b.getLineRight(0))) - c1aVar.f), max);
        }
        int max2 = Math.max(M, max);
        this.f0 = max2;
        int max3 = Math.max(0, max2 - this.e0);
        this.g0 = max3;
        if (m0aVar != null) {
            this.h0 = Utilities.j(m0aVar.h0, max3, 0);
        }
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (cm.M(6.0f) << 1) + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        return L();
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.e0, this.f0) + rect.left + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.d0;
    }

    @Override // yz9
    public final boolean Q() {
        if (this.k0) {
            return true;
        }
        OverScroller overScroller = this.A0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // yz9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // yz9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, cm.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override // yz9
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.c0.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            X(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, cm.M(6.0f));
        j0(canvas);
        l0(canvas, true, i, f);
        k0(canvas);
        canvas.restore();
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = cm.M(14.0f) - this.h0;
        float o0 = o0() + cm.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - cm.M(6.0f))) {
            this.s0 = true;
            View view2 = this.b0;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.s0) {
                c1a c1aVar = this.c0;
                if (actionMasked == 0) {
                    if (this.m0 == 0 && (view = this.b0) != null) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                        this.m0 = viewConfiguration.getScaledTouchSlop();
                        this.x0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.y0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    OverScroller overScroller = this.A0;
                    if (overScroller == null && this.b0 != null) {
                        overScroller = new OverScroller(this.b0.getContext());
                        this.A0 = overScroller;
                    }
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.A0.forceFinished(true);
                    }
                    this.i0 = motionEvent.getX();
                    this.j0 = this.h0;
                    this.k0 = false;
                    VelocityTracker velocityTracker2 = this.z0;
                    if (velocityTracker2 == null) {
                        this.z0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.z0.addMovement(motionEvent);
                    motionEvent.offsetLocation(-M, -o0);
                    this.l0 = c1aVar.t(motionEvent);
                    motionEvent.offsetLocation(M, o0);
                    return true;
                }
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.k0;
                        this.k0 = false;
                        if (z) {
                            b0(false);
                            if (actionMasked == 1 && (velocityTracker = this.z0) != null && this.A0 != null && this.b0 != null) {
                                velocityTracker.addMovement(motionEvent);
                                this.z0.computeCurrentVelocity(1000, this.y0);
                                float f = -this.z0.getXVelocity();
                                if (Math.abs(f) > this.x0) {
                                    this.A0.fling(this.h0, 0, (int) f, 0, 0, this.g0, 0, 0);
                                    this.b0.postOnAnimation(this.B0);
                                }
                            }
                        }
                        if (!z && this.l0) {
                            motionEvent.offsetLocation(-M, -o0);
                            c1aVar.t(motionEvent);
                            motionEvent.offsetLocation(M, o0);
                        }
                        this.l0 = false;
                        VelocityTracker velocityTracker3 = this.z0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.z0 = null;
                        }
                        if (z || actionMasked == 1) {
                        }
                    }
                    return false;
                }
                VelocityTracker velocityTracker4 = this.z0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.i0;
                boolean z2 = this.k0;
                int i = this.g0;
                if (!z2 && i > 0 && Math.abs(x) > this.m0) {
                    this.k0 = true;
                    b0(true);
                    if (this.l0) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        obtain.offsetLocation(-M, -o0);
                        c1aVar.t(obtain);
                        obtain.recycle();
                        this.l0 = false;
                    }
                }
                if (!this.k0) {
                    return this.l0;
                }
                int i2 = (int) (this.j0 - x);
                int i3 = i2 >= 0 ? i2 : 0;
                if (i3 <= i) {
                    i = i3;
                }
                if (i != this.h0) {
                    this.h0 = i;
                    a0(this.Y, this.Z, this.a0);
                    View view3 = this.b0;
                    if (view3 != null) {
                        view3.invalidate();
                        return true;
                    }
                }
            } else if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - cm.M(6.0f))) {
                this.s0 = false;
                View view4 = this.b0;
                if (view4 != null) {
                    view4.invalidate();
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.s0 = false;
                View view5 = this.b0;
                if (view5 != null) {
                    view5.invalidate();
                }
                ve2 ve2Var = this.a.F;
                if (actionMasked == 1 && ve2Var != null) {
                    ve2Var.J1(this.t0, this.v0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // yz9, cv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = (cm.M(14.0f) + i) - this.h0;
        c1a c1aVar = this.c0;
        c1aVar.c = M - c1aVar.f;
        c1aVar.d = o0() + cm.M(6.0f) + i2;
        c1aVar.e = i3;
    }

    public final void j0(Canvas canvas) {
        d1a d1aVar = this.a;
        int u0 = j6c.u0(d1aVar.D() ? j6c.hl : j6c.gl, d1aVar.D);
        Paint paint = this.n0;
        paint.setColor(u0);
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        Canvas canvas2;
        d1a d1aVar = this.a;
        int p1 = j6c.p1(0.5f, j6c.u0(d1aVar.D() ? j6c.Qc : j6c.Pc, d1aVar.D));
        y2c y2cVar = this.p0;
        if (y2cVar != null) {
            y2cVar.p = n0() - cm.M(54.0f);
            canvas2 = canvas;
            this.p0.c(cm.M(14.0f), cm.M(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.q0;
        if (drawable == null) {
            drawable = y40.e(a.b, R.drawable.msg_copy);
            this.q0 = drawable;
        }
        if (this.r0 != p1) {
            this.r0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        this.q0.setAlpha(this.s0 ? 128 : v18.d4);
        int n0 = n0() - cm.M(10.0f);
        int p0 = p0();
        this.q0.setBounds(n0 - cm.M(18.0f), p0, n0, cm.M(18.0f) + p0);
        this.q0.draw(canvas2);
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, this.c0, this.d0);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        int n0 = n0();
        int m0 = m0();
        int i2 = this.g0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.o0.rewind();
        RectF rectF = cm.P;
        float f2 = n0;
        float f3 = m0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.o0.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.o0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, v18.d4, 31);
        }
        canvas.save();
        canvas.translate(cm.M(14.0f) - this.h0, o0());
        c1a c1aVar = this.c0;
        if (z) {
            c1aVar.m(canvas, i, f);
        } else {
            c1aVar.d(canvas, c1aVar.W);
        }
        canvas.restore();
        if (z2) {
            float M = this.p0 != null ? cm.M(30.0f) : 0.0f;
            int i3 = this.h0;
            d1a d1aVar = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, M, cm.M(14.0f), f3);
                d1aVar.z.n(canvas, rectF, 0, Math.min(1.0f, this.h0 / cm.M(14.0f)));
            }
            if (this.h0 < i2) {
                rectF.set(n0 - cm.M(14.0f), M, f2, f3);
                d1aVar.z.n(canvas, rectF, 2, Math.min(1.0f, (i2 - this.h0) / cm.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int m0() {
        return cm.M(12.0f) + this.c0.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        return cm.M(this.p0 != null ? 32.0f : 12.0f);
    }

    public final int p0() {
        c1a c1aVar;
        StaticLayout staticLayout;
        return (this.p0 != null || (staticLayout = (c1aVar = this.c0).b) == null || staticLayout.getLineCount() == 0) ? cm.M(8.0f) : Math.round(((c1aVar.b.getLineBaseline(0) + o0()) - (cm.M(Math.max(Math.min(10, hwa.S0 - 2), (hwa.S0 - 2) - this.w0)) * 0.36f)) - (cm.M(18.0f) / 2.0f));
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f < n0 - cm.M(38.0f) || f > n0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (cm.M(26.0f) + p0()));
    }

    @Override // yz9
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        if (!this.c0.o(characterStyle, qz9Var)) {
            return false;
        }
        Rect rect = this.b;
        qz9Var.e = ((cm.M(14.0f) + rect.left) - this.h0) - r0.f;
        qz9Var.f = o0() + cm.M(6.0f) + i + rect.top;
        return true;
    }

    @Override // yz9
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.v0;
        if (!TextUtils.isEmpty(str)) {
            String b = rg7.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
