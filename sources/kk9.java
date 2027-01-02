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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kk9 extends wj9 {
    public OverScroller A0;
    public final ci6 B0;
    public final zk9 c0;
    public final zk9[] d0;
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
    public final tre p0;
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

    public kk9(al9 al9Var, Rect rect, int i, dkc dkcVar, kk9 kk9Var) {
        super(al9Var, rect, i);
        StaticLayout staticLayout;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.B0 = new ci6(this, (byte) 27);
        this.e0 = this.c;
        this.v0 = dkcVar.language;
        String w = al9.w(dkcVar.text);
        this.t0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.u0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.w0 = i2;
        if (spannableString.length() > 0) {
            xk9 xk9Var = new xk9(this.a, 8, false);
            xk9Var.e = i2;
            spannableString.setSpan(xk9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new uj9(dkcVar.text, 0), 0, spannableString.length(), 33);
            if (kk9Var != null) {
                CharSequence charSequence = kk9Var.u0;
                if (charSequence instanceof sj2) {
                    sj2 sj2Var = (sj2) charSequence;
                    if (!sj2Var.a) {
                        charSequence = sj2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof sj2) {
                        ((sj2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (xk9 xk9Var2 : (xk9[]) append.getSpans(0, append.length(), xk9.class)) {
                        append.removeSpan(xk9Var2);
                    }
                    xk9 xk9Var3 = new xk9(this.a, 8, false);
                    xk9Var3.e = this.w0;
                    append.setSpan(xk9Var3, 0, append.length(), 33);
                    uj2[] uj2VarArr = (uj2[]) append.getSpans(0, append.length(), uj2.class);
                    for (int i3 = 0; i3 < uj2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(uj2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(uj2VarArr[i3]);
                        append.removeSpan(uj2VarArr[i3]);
                        append.setSpan(uj2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    sj2 sj2Var2 = new sj2(this.u0);
                    sj2Var2.c = append;
                    this.u0 = sj2Var2;
                }
            }
            if (!TextUtils.isEmpty(dkcVar.language)) {
                SpannableString spannableString2 = this.u0;
                xj2.c(spannableString2, 0, spannableString2.length(), dkcVar.language);
            }
        }
        zk9 zk9Var = new zk9(al9Var, this.u0, pm.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.c0 = zk9Var;
        this.d0 = new zk9[]{zk9Var};
        if (!TextUtils.isEmpty(this.v0)) {
            this.p0 = new tre(this.v0, Math.max(8, yda.S0 - 4), null);
        }
        int M = pm.M(28.0f) + pm.M(14.0f) + (this.p0 != null ? pm.M(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, zk9Var.h - zk9Var.f) + (pm.M(14.0f) << 1);
        if (this.p0 == null && (staticLayout = zk9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = tm6.g(36.0f, pm.M(14.0f) + (((int) Math.ceil(zk9Var.b.getLineRight(0))) - zk9Var.f), max);
        }
        int max2 = Math.max(M, max);
        this.f0 = max2;
        int max3 = Math.max(0, max2 - this.e0);
        this.g0 = max3;
        if (kk9Var != null) {
            this.h0 = Utilities.j(kk9Var.h0, max3, 0);
        }
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (pm.M(6.0f) << 1) + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        return L();
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.e0, this.f0) + rect.left + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.d0;
    }

    @Override // wj9
    public final boolean Q() {
        if (this.k0) {
            return true;
        }
        OverScroller overScroller = this.A0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // wj9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // wj9
    public final void W() {
        this.c0.f(this.b0);
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, pm.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override // wj9
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.c0.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            X(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, pm.M(6.0f));
        j0(canvas);
        l0(canvas, true, i, f);
        k0(canvas);
        canvas.restore();
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = pm.M(14.0f) - this.h0;
        float o0 = o0() + pm.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - pm.M(6.0f))) {
            this.s0 = true;
            View view2 = this.b0;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.s0) {
                zk9 zk9Var = this.c0;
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
                    this.l0 = zk9Var.t(motionEvent);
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
                            zk9Var.t(motionEvent);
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
                        zk9Var.t(obtain);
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
            } else if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - pm.M(6.0f))) {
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
                gb2 gb2Var = this.a.F;
                if (actionMasked == 1 && gb2Var != null) {
                    gb2Var.A2(this.t0, this.v0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // wj9, pj7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = (pm.M(14.0f) + i) - this.h0;
        zk9 zk9Var = this.c0;
        zk9Var.c = M - zk9Var.f;
        zk9Var.d = o0() + pm.M(6.0f) + i2;
        zk9Var.e = i3;
    }

    public final void j0(Canvas canvas) {
        al9 al9Var = this.a;
        int u0 = eve.u0(al9Var.D() ? eve.hl : eve.gl, al9Var.D);
        Paint paint = this.n0;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        Canvas canvas2;
        al9 al9Var = this.a;
        int q1 = eve.q1(0.5f, eve.u0(al9Var.D() ? eve.Qc : eve.Pc, al9Var.D));
        tre treVar = this.p0;
        if (treVar != null) {
            treVar.p = n0() - pm.M(54.0f);
            canvas2 = canvas;
            this.p0.c(pm.M(14.0f), pm.M(17.0f), 1.0f, q1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.q0;
        if (drawable == null) {
            drawable = b50.e(a.b, R.drawable.msg_copy);
            this.q0 = drawable;
        }
        if (this.r0 != q1) {
            this.r0 = q1;
            drawable.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        }
        this.q0.setAlpha(this.s0 ? 128 : jq7.d4);
        int n0 = n0() - pm.M(10.0f);
        int p0 = p0();
        this.q0.setBounds(n0 - pm.M(18.0f), p0, n0, pm.M(18.0f) + p0);
        this.q0.draw(canvas2);
    }

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wj9.m(spannableStringBuilder, this.c0, this.d0);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        int n0 = n0();
        int m0 = m0();
        int i2 = this.g0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.o0.rewind();
        RectF rectF = pm.P;
        float f2 = n0;
        float f3 = m0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.o0.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.o0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, jq7.d4, 31);
        }
        canvas.save();
        canvas.translate(pm.M(14.0f) - this.h0, o0());
        zk9 zk9Var = this.c0;
        if (z) {
            zk9Var.m(canvas, i, f);
        } else {
            zk9Var.d(canvas, zk9Var.W);
        }
        canvas.restore();
        if (z2) {
            float M = this.p0 != null ? pm.M(30.0f) : 0.0f;
            int i3 = this.h0;
            al9 al9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, M, pm.M(14.0f), f3);
                al9Var.z.l(canvas, rectF, 0, Math.min(1.0f, this.h0 / pm.M(14.0f)));
            }
            if (this.h0 < i2) {
                rectF.set(n0 - pm.M(14.0f), M, f2, f3);
                al9Var.z.l(canvas, rectF, 2, Math.min(1.0f, (i2 - this.h0) / pm.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int m0() {
        return pm.M(12.0f) + this.c0.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        return pm.M(this.p0 != null ? 32.0f : 12.0f);
    }

    public final int p0() {
        zk9 zk9Var;
        StaticLayout staticLayout;
        return (this.p0 != null || (staticLayout = (zk9Var = this.c0).b) == null || staticLayout.getLineCount() == 0) ? pm.M(8.0f) : Math.round(((zk9Var.b.getLineBaseline(0) + o0()) - (pm.M(Math.max(Math.min(10, yda.S0 - 2), (yda.S0 - 2) - this.w0)) * 0.36f)) - (pm.M(18.0f) / 2.0f));
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f < n0 - pm.M(38.0f) || f > n0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (pm.M(26.0f) + p0()));
    }

    @Override // wj9
    public final boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        if (!this.c0.o(characterStyle, pj9Var)) {
            return false;
        }
        Rect rect = this.b;
        pj9Var.e = ((pm.M(14.0f) + rect.left) - this.h0) - r0.f;
        pj9Var.f = o0() + pm.M(6.0f) + i + rect.top;
        return true;
    }

    @Override // wj9
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.v0;
        if (!TextUtils.isEmpty(str)) {
            String b = k57.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
