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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class go9 extends sn9 {
    public final vo9 Z;
    public final vo9[] a0;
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
    public final mob m0;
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
    public final wk7 y0;

    public go9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, go9 go9Var) {
        super(wo9Var, rect, i);
        StaticLayout staticLayout;
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.y0 = new wk7(this, (byte) 19);
        this.b0 = this.c;
        this.s0 = pageblockpreformatted.language;
        String w = wo9.w(pageblockpreformatted.text);
        this.q0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.r0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.t0 = i2;
        if (spannableString.length() > 0) {
            to9 to9Var = new to9(this.a, 8, false);
            to9Var.e = i2;
            spannableString.setSpan(to9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new qn9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (go9Var != null) {
                CharSequence charSequence = go9Var.r0;
                if (charSequence instanceof rk2) {
                    rk2 rk2Var = (rk2) charSequence;
                    if (!rk2Var.a) {
                        charSequence = rk2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof rk2) {
                        ((rk2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (to9 to9Var2 : (to9[]) append.getSpans(0, append.length(), to9.class)) {
                        append.removeSpan(to9Var2);
                    }
                    to9 to9Var3 = new to9(this.a, 8, false);
                    to9Var3.e = this.t0;
                    append.setSpan(to9Var3, 0, append.length(), 33);
                    tk2[] tk2VarArr = (tk2[]) append.getSpans(0, append.length(), tk2.class);
                    for (int i3 = 0; i3 < tk2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(tk2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(tk2VarArr[i3]);
                        append.removeSpan(tk2VarArr[i3]);
                        append.setSpan(tk2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    rk2 rk2Var2 = new rk2(this.r0);
                    rk2Var2.c = append;
                    this.r0 = rk2Var2;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.r0;
                wk2.c(spannableString2, 0, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        vo9 vo9Var = new vo9(wo9Var, this.r0, hl.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.Z = vo9Var;
        this.a0 = new vo9[]{vo9Var};
        if (!TextUtils.isEmpty(this.s0)) {
            this.m0 = new mob(this.s0, Math.max(8, qia.S0 - 4), null);
        }
        int M = hl.M(28.0f) + hl.M(14.0f) + (this.m0 != null ? hl.M(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, vo9Var.h - vo9Var.f) + (hl.M(14.0f) << 1);
        if (this.m0 == null && (staticLayout = vo9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = uv6.e(36.0f, hl.M(14.0f) + (((int) Math.ceil(vo9Var.b.getLineRight(0))) - vo9Var.f), max);
        }
        int max2 = Math.max(M, max);
        this.c0 = max2;
        int max3 = Math.max(0, max2 - this.b0);
        this.d0 = max3;
        if (go9Var != null) {
            this.e0 = Utilities.j(go9Var.e0, max3, 0);
        }
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (hl.M(6.0f) << 1) + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        return L();
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.b0, this.c0) + rect.left + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.a0;
    }

    @Override // sn9
    public final boolean R() {
        if (this.h0) {
            return true;
        }
        OverScroller overScroller = this.x0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // sn9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // sn9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, hl.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override // sn9
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.Z.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            X(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, hl.M(6.0f));
        j0(canvas);
        l0(canvas, true, i, f);
        k0(canvas);
        canvas.restore();
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = hl.M(14.0f) - this.e0;
        float o0 = o0() + hl.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - hl.M(6.0f))) {
            this.p0 = true;
            View view2 = this.Y;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.p0) {
                vo9 vo9Var = this.Z;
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
                    this.i0 = vo9Var.t(motionEvent);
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
                            vo9Var.t(motionEvent);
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
                        vo9Var.t(obtain);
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
            } else if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - hl.M(6.0f))) {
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
                zb2 zb2Var = this.a.F;
                if (actionMasked == 1 && zb2Var != null) {
                    zb2Var.K1(this.q0, this.s0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // sn9, el7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = (hl.M(14.0f) + i) - this.e0;
        vo9 vo9Var = this.Z;
        vo9Var.c = M - vo9Var.f;
        vo9Var.d = o0() + hl.M(6.0f) + i2;
        vo9Var.e = i3;
    }

    public final void j0(Canvas canvas) {
        wo9 wo9Var = this.a;
        int v0 = xrb.v0(wo9Var.D() ? xrb.pl : xrb.ol, wo9Var.D);
        Paint paint = this.k0;
        paint.setColor(v0);
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        Canvas canvas2;
        wo9 wo9Var = this.a;
        int p1 = xrb.p1(0.5f, xrb.v0(wo9Var.D() ? xrb.Wc : xrb.Vc, wo9Var.D));
        mob mobVar = this.m0;
        if (mobVar != null) {
            mobVar.p = n0() - hl.M(54.0f);
            canvas2 = canvas;
            this.m0.c(hl.M(14.0f), hl.M(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.n0;
        if (drawable == null) {
            drawable = b00.e(a.b, R.drawable.msg_copy);
            this.n0 = drawable;
        }
        if (this.o0 != p1) {
            this.o0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        this.n0.setAlpha(this.p0 ? 128 : lq7.d4);
        int n0 = n0() - hl.M(10.0f);
        int p0 = p0();
        this.n0.setBounds(n0 - hl.M(18.0f), p0, n0, hl.M(18.0f) + p0);
        this.n0.draw(canvas2);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        int n0 = n0();
        int m0 = m0();
        int i2 = this.d0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.l0.rewind();
        RectF rectF = hl.P;
        float f2 = n0;
        float f3 = m0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.l0.addRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.l0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, lq7.d4, 31);
        }
        canvas.save();
        canvas.translate(hl.M(14.0f) - this.e0, o0());
        vo9 vo9Var = this.Z;
        if (z) {
            vo9Var.m(canvas, i, f);
        } else {
            vo9Var.d(canvas, vo9Var.T);
        }
        canvas.restore();
        if (z2) {
            float M = this.m0 != null ? hl.M(30.0f) : 0.0f;
            int i3 = this.e0;
            wo9 wo9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, M, hl.M(14.0f), f3);
                wo9Var.z.r(canvas, rectF, 0, Math.min(1.0f, this.e0 / hl.M(14.0f)));
            }
            if (this.e0 < i2) {
                rectF.set(n0 - hl.M(14.0f), M, f2, f3);
                wo9Var.z.r(canvas, rectF, 2, Math.min(1.0f, (i2 - this.e0) / hl.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.Z, this.a0);
    }

    public final int m0() {
        return hl.M(12.0f) + this.Z.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        return hl.M(this.m0 != null ? 32.0f : 12.0f);
    }

    public final int p0() {
        vo9 vo9Var;
        StaticLayout staticLayout;
        return (this.m0 != null || (staticLayout = (vo9Var = this.Z).b) == null || staticLayout.getLineCount() == 0) ? hl.M(8.0f) : Math.round(((vo9Var.b.getLineBaseline(0) + o0()) - (hl.M(Math.max(Math.min(10, qia.S0 - 2), (qia.S0 - 2) - this.t0)) * 0.36f)) - (hl.M(18.0f) / 2.0f));
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f < n0 - hl.M(38.0f) || f > n0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (hl.M(26.0f) + p0()));
    }

    @Override // sn9
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        if (!this.Z.o(characterStyle, kn9Var)) {
            return false;
        }
        Rect rect = this.b;
        kn9Var.e = ((hl.M(14.0f) + rect.left) - this.e0) - r0.f;
        kn9Var.f = o0() + hl.M(6.0f) + i + rect.top;
        return true;
    }

    @Override // sn9
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.s0;
        if (!TextUtils.isEmpty(str)) {
            String b = x67.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
