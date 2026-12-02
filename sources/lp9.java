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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lp9 extends xo9 {
    public final aq9 Z;
    public final aq9[] a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public int e0;
    public float f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    private final Path l0;
    public final upb m0;
    public Drawable n0;
    public int o0;
    public boolean p0;
    public final String q0;
    public final SpannableString r0;
    public final String s0;
    public final int t0;
    public int u0;
    public int v0;
    public VelocityTracker w0;
    public OverScroller x0;
    public final f87 y0;

    public lp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, lp9 lp9Var) {
        super(bq9Var, rect, i);
        StaticLayout staticLayout;
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.y0 = new f87(this, (byte) 21);
        this.b0 = this.c;
        this.s0 = pageblockpreformatted.language;
        String w = bq9.w(pageblockpreformatted.text);
        this.q0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.r0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.t0 = i2;
        if (spannableString.length() > 0) {
            yp9 yp9Var = new yp9(this.a, 8, false);
            yp9Var.e = i2;
            spannableString.setSpan(yp9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new vo9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (lp9Var != null) {
                CharSequence charSequence = lp9Var.r0;
                if (charSequence instanceof kl2) {
                    kl2 kl2Var = (kl2) charSequence;
                    if (!kl2Var.a) {
                        charSequence = kl2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof kl2) {
                        ((kl2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (yp9 yp9Var2 : (yp9[]) append.getSpans(0, append.length(), yp9.class)) {
                        append.removeSpan(yp9Var2);
                    }
                    yp9 yp9Var3 = new yp9(this.a, 8, false);
                    yp9Var3.e = this.t0;
                    append.setSpan(yp9Var3, 0, append.length(), 33);
                    ml2[] ml2VarArr = (ml2[]) append.getSpans(0, append.length(), ml2.class);
                    for (int i3 = 0; i3 < ml2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(ml2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(ml2VarArr[i3]);
                        append.removeSpan(ml2VarArr[i3]);
                        append.setSpan(ml2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    kl2 kl2Var2 = new kl2(this.r0);
                    kl2Var2.c = append;
                    this.r0 = kl2Var2;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.r0;
                pl2.c(spannableString2, 0, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        aq9 aq9Var = new aq9(bq9Var, this.r0, gl.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.Z = aq9Var;
        this.a0 = new aq9[]{aq9Var};
        if (!TextUtils.isEmpty(this.s0)) {
            this.m0 = new upb(this.s0, Math.max(8, wja.S0 - 4), null);
        }
        int M = gl.M(28.0f) + gl.M(14.0f) + (this.m0 != null ? gl.M(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, aq9Var.h - aq9Var.f) + (gl.M(14.0f) << 1);
        if (this.m0 == null && (staticLayout = aq9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = rw6.e(36.0f, gl.M(14.0f) + (((int) Math.ceil(aq9Var.b.getLineRight(0))) - aq9Var.f), max);
        }
        int max2 = Math.max(M, max);
        this.c0 = max2;
        int max3 = Math.max(0, max2 - this.b0);
        this.d0 = max3;
        if (lp9Var != null) {
            this.e0 = Utilities.j(lp9Var.e0, max3, 0);
        }
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (gl.M(6.0f) << 1) + rect.bottom;
    }

    @Override // xo9
    public final int K() {
        return L();
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.b0, this.c0) + rect.left + rect.right;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.a0;
    }

    @Override // xo9
    public final boolean R() {
        if (this.h0) {
            return true;
        }
        OverScroller overScroller = this.x0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // xo9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // xo9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, gl.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override // xo9
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.Z.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            X(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, gl.M(6.0f));
        j0(canvas);
        l0(canvas, true, i, f);
        k0(canvas);
        canvas.restore();
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = gl.M(14.0f) - this.e0;
        float o0 = o0() + gl.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - gl.M(6.0f))) {
            this.p0 = true;
            View view2 = this.Y;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.p0) {
                aq9 aq9Var = this.Z;
                if (actionMasked == 0) {
                    if (this.j0 == 0 && (view = this.Y) != null) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                        this.j0 = viewConfiguration.getScaledTouchSlop();
                        this.u0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.v0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    OverScroller overScroller = this.x0;
                    if (overScroller == null && this.Y != null) {
                        overScroller = new OverScroller(this.Y.getContext());
                        this.x0 = overScroller;
                    }
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.x0.forceFinished(true);
                    }
                    this.f0 = motionEvent.getX();
                    this.g0 = this.e0;
                    this.h0 = false;
                    VelocityTracker velocityTracker2 = this.w0;
                    if (velocityTracker2 == null) {
                        this.w0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.w0.addMovement(motionEvent);
                    motionEvent.offsetLocation(-M, -o0);
                    this.i0 = aq9Var.t(motionEvent);
                    motionEvent.offsetLocation(M, o0);
                    return true;
                }
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.h0;
                        this.h0 = false;
                        if (z) {
                            b0(false);
                            if (actionMasked == 1 && (velocityTracker = this.w0) != null && this.x0 != null && this.Y != null) {
                                velocityTracker.addMovement(motionEvent);
                                this.w0.computeCurrentVelocity(1000, this.v0);
                                float f = -this.w0.getXVelocity();
                                if (Math.abs(f) > this.u0) {
                                    this.x0.fling(this.e0, 0, (int) f, 0, 0, this.d0, 0, 0);
                                    this.Y.postOnAnimation(this.y0);
                                }
                            }
                        }
                        if (!z && this.i0) {
                            motionEvent.offsetLocation(-M, -o0);
                            aq9Var.t(motionEvent);
                            motionEvent.offsetLocation(M, o0);
                        }
                        this.i0 = false;
                        VelocityTracker velocityTracker3 = this.w0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.w0 = null;
                        }
                        if (z || actionMasked == 1) {
                        }
                    }
                    return false;
                }
                VelocityTracker velocityTracker4 = this.w0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.f0;
                boolean z2 = this.h0;
                int i = this.d0;
                if (!z2 && i > 0 && Math.abs(x) > this.j0) {
                    this.h0 = true;
                    b0(true);
                    if (this.i0) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        obtain.offsetLocation(-M, -o0);
                        aq9Var.t(obtain);
                        obtain.recycle();
                        this.i0 = false;
                    }
                }
                if (!this.h0) {
                    return this.i0;
                }
                int i2 = (int) (this.g0 - x);
                int i3 = i2 >= 0 ? i2 : 0;
                if (i3 <= i) {
                    i = i3;
                }
                if (i != this.e0) {
                    this.e0 = i;
                    a0(this.V, this.W, this.X);
                    View view3 = this.Y;
                    if (view3 != null) {
                        view3.invalidate();
                        return true;
                    }
                }
            } else if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - gl.M(6.0f))) {
                this.p0 = false;
                View view4 = this.Y;
                if (view4 != null) {
                    view4.invalidate();
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.p0 = false;
                View view5 = this.Y;
                if (view5 != null) {
                    view5.invalidate();
                }
                sc2 sc2Var = this.a.F;
                if (actionMasked == 1 && sc2Var != null) {
                    sc2Var.N1(this.q0, this.s0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // xo9, em7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // xo9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = (gl.M(14.0f) + i) - this.e0;
        aq9 aq9Var = this.Z;
        aq9Var.c = M - aq9Var.f;
        aq9Var.d = o0() + gl.M(6.0f) + i2;
        aq9Var.e = i3;
    }

    public final void j0(Canvas canvas) {
        bq9 bq9Var = this.a;
        int v0 = etb.v0(bq9Var.D() ? etb.pl : etb.ol, bq9Var.D);
        Paint paint = this.k0;
        paint.setColor(v0);
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        Canvas canvas2;
        bq9 bq9Var = this.a;
        int p1 = etb.p1(0.5f, etb.v0(bq9Var.D() ? etb.Wc : etb.Vc, bq9Var.D));
        upb upbVar = this.m0;
        if (upbVar != null) {
            upbVar.p = n0() - gl.M(54.0f);
            canvas2 = canvas;
            this.m0.c(gl.M(14.0f), gl.M(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.n0;
        if (drawable == null) {
            drawable = m00.e(a.b, R.drawable.msg_copy);
            this.n0 = drawable;
        }
        if (this.o0 != p1) {
            this.o0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        this.n0.setAlpha(this.p0 ? 128 : or7.d4);
        int n0 = n0() - gl.M(10.0f);
        int p0 = p0();
        this.n0.setBounds(n0 - gl.M(18.0f), p0, n0, gl.M(18.0f) + p0);
        this.n0.draw(canvas2);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        int n0 = n0();
        int m0 = m0();
        int i2 = this.d0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.l0.rewind();
        RectF rectF = gl.P;
        float f2 = n0;
        float f3 = m0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.l0.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.l0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, or7.d4, 31);
        }
        canvas.save();
        canvas.translate(gl.M(14.0f) - this.e0, o0());
        aq9 aq9Var = this.Z;
        if (z) {
            aq9Var.m(canvas, i, f);
        } else {
            aq9Var.d(canvas, aq9Var.T);
        }
        canvas.restore();
        if (z2) {
            float M = this.m0 != null ? gl.M(30.0f) : 0.0f;
            int i3 = this.e0;
            bq9 bq9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, M, gl.M(14.0f), f3);
                bq9Var.z.s(canvas, rectF, 0, Math.min(1.0f, this.e0 / gl.M(14.0f)));
            }
            if (this.e0 < i2) {
                rectF.set(n0 - gl.M(14.0f), M, f2, f3);
                bq9Var.z.s(canvas, rectF, 2, Math.min(1.0f, (i2 - this.e0) / gl.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // xo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.Z, this.a0);
    }

    public final int m0() {
        return gl.M(12.0f) + this.Z.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        return gl.M(this.m0 != null ? 32.0f : 12.0f);
    }

    public final int p0() {
        aq9 aq9Var;
        StaticLayout staticLayout;
        return (this.m0 != null || (staticLayout = (aq9Var = this.Z).b) == null || staticLayout.getLineCount() == 0) ? gl.M(8.0f) : Math.round(((aq9Var.b.getLineBaseline(0) + o0()) - (gl.M(Math.max(Math.min(10, wja.S0 - 2), (wja.S0 - 2) - this.t0)) * 0.36f)) - (gl.M(18.0f) / 2.0f));
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f < n0 - gl.M(38.0f) || f > n0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (gl.M(26.0f) + p0()));
    }

    @Override // xo9
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        if (!this.Z.o(characterStyle, po9Var)) {
            return false;
        }
        Rect rect = this.b;
        po9Var.e = ((gl.M(14.0f) + rect.left) - this.e0) - r0.f;
        po9Var.f = o0() + gl.M(6.0f) + i + rect.top;
        return true;
    }

    @Override // xo9
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.s0;
        if (!TextUtils.isEmpty(str)) {
            String b = w77.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
