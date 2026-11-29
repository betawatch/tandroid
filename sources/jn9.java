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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jn9 extends vm9 {
    public final yn9 X;
    public final yn9[] Y;
    public final int Z;
    public final int a0;
    public final int b0;
    public int c0;
    public float d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public final Paint i0;
    private final Path j0;
    public final qnb k0;
    public Drawable l0;
    public int m0;
    public boolean n0;
    public final String o0;
    public final SpannableString p0;
    public final String q0;
    public final int r0;
    public int s0;
    public int t0;
    public VelocityTracker u0;
    public OverScroller v0;
    public final pk7 w0;

    public jn9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, jn9 jn9Var) {
        super(zn9Var, rect, i);
        StaticLayout staticLayout;
        this.i0 = new Paint(1);
        this.j0 = new Path();
        this.w0 = new pk7(this, (byte) 19);
        this.Z = this.c;
        this.q0 = pageblockpreformatted.language;
        String w = zn9.w(pageblockpreformatted.text);
        this.o0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.p0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.r0 = i2;
        if (spannableString.length() > 0) {
            wn9 wn9Var = new wn9(this.a, 8, false);
            wn9Var.e = i2;
            spannableString.setSpan(wn9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new tm9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (jn9Var != null) {
                CharSequence charSequence = jn9Var.p0;
                if (charSequence instanceof ol2) {
                    ol2 ol2Var = (ol2) charSequence;
                    if (!ol2Var.a) {
                        charSequence = ol2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof ol2) {
                        ((ol2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (wn9 wn9Var2 : (wn9[]) append.getSpans(0, append.length(), wn9.class)) {
                        append.removeSpan(wn9Var2);
                    }
                    wn9 wn9Var3 = new wn9(this.a, 8, false);
                    wn9Var3.e = this.r0;
                    append.setSpan(wn9Var3, 0, append.length(), 33);
                    ql2[] ql2VarArr = (ql2[]) append.getSpans(0, append.length(), ql2.class);
                    for (int i3 = 0; i3 < ql2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(ql2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(ql2VarArr[i3]);
                        append.removeSpan(ql2VarArr[i3]);
                        append.setSpan(ql2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    ol2 ol2Var2 = new ol2(this.p0);
                    ol2Var2.c = append;
                    this.p0 = ol2Var2;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.p0;
                tl2.c(spannableString2, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        yn9 yn9Var = new yn9(zn9Var, this.p0, hm.L(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.X = yn9Var;
        this.Y = new yn9[]{yn9Var};
        if (!TextUtils.isEmpty(this.q0)) {
            this.k0 = new qnb(this.q0, Math.max(8, rha.S0 - 4), null);
        }
        int L = hm.L(28.0f) + hm.L(14.0f) + (this.k0 != null ? hm.L(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, yn9Var.h - yn9Var.f) + (hm.L(14.0f) << 1);
        if (this.k0 == null && (staticLayout = yn9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = ow6.e(36.0f, hm.L(14.0f) + (((int) Math.ceil(yn9Var.b.getLineRight(0))) - yn9Var.f), max);
        }
        int max2 = Math.max(L, max);
        this.a0 = max2;
        int max3 = Math.max(0, max2 - this.Z);
        this.b0 = max3;
        if (jn9Var != null) {
            this.c0 = Utilities.j(jn9Var.c0, max3, 0);
        }
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return k0() + rect.top + (hm.L(6.0f) << 1) + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        return J();
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return Math.min(this.Z, this.a0) + rect.left + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.Y;
    }

    @Override // vm9
    public final boolean P() {
        if (this.f0) {
            return true;
        }
        OverScroller overScroller = this.v0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // vm9
    public final void S() {
        this.X.i(this.W);
    }

    @Override // vm9
    public final void U() {
        this.X.f(this.W);
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, hm.L(6.0f));
        h0(canvas);
        j0(canvas, false, 0, 0.0f);
        i0(canvas);
        canvas.restore();
    }

    @Override // vm9
    public final void W(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.X.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            V(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, hm.L(6.0f));
        h0(canvas);
        j0(canvas, true, i, f);
        i0(canvas);
        canvas.restore();
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float L = hm.L(14.0f) - this.c0;
        float m0 = m0() + hm.L(6.0f);
        if (actionMasked == 0 && o0(motionEvent.getX(), motionEvent.getY() - hm.L(6.0f))) {
            this.n0 = true;
            View view2 = this.W;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.n0) {
                yn9 yn9Var = this.X;
                if (actionMasked == 0) {
                    if (this.h0 == 0 && (view = this.W) != null) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                        this.h0 = viewConfiguration.getScaledTouchSlop();
                        this.s0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.t0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    OverScroller overScroller = this.v0;
                    if (overScroller == null && this.W != null) {
                        overScroller = new OverScroller(this.W.getContext());
                        this.v0 = overScroller;
                    }
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.v0.forceFinished(true);
                    }
                    this.d0 = motionEvent.getX();
                    this.e0 = this.c0;
                    this.f0 = false;
                    VelocityTracker velocityTracker2 = this.u0;
                    if (velocityTracker2 == null) {
                        this.u0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.u0.addMovement(motionEvent);
                    motionEvent.offsetLocation(-L, -m0);
                    this.g0 = yn9Var.t(motionEvent);
                    motionEvent.offsetLocation(L, m0);
                    return true;
                }
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.f0;
                        this.f0 = false;
                        if (z) {
                            Z(false);
                            if (actionMasked == 1 && (velocityTracker = this.u0) != null && this.v0 != null && this.W != null) {
                                velocityTracker.addMovement(motionEvent);
                                this.u0.computeCurrentVelocity(1000, this.t0);
                                float f = -this.u0.getXVelocity();
                                if (Math.abs(f) > this.s0) {
                                    this.v0.fling(this.c0, 0, (int) f, 0, 0, this.b0, 0, 0);
                                    this.W.postOnAnimation(this.w0);
                                }
                            }
                        }
                        if (!z && this.g0) {
                            motionEvent.offsetLocation(-L, -m0);
                            yn9Var.t(motionEvent);
                            motionEvent.offsetLocation(L, m0);
                        }
                        this.g0 = false;
                        VelocityTracker velocityTracker3 = this.u0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.u0 = null;
                        }
                        if (z || actionMasked == 1) {
                        }
                    }
                    return false;
                }
                VelocityTracker velocityTracker4 = this.u0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.d0;
                boolean z2 = this.f0;
                int i = this.b0;
                if (!z2 && i > 0 && Math.abs(x) > this.h0) {
                    this.f0 = true;
                    Z(true);
                    if (this.g0) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        obtain.offsetLocation(-L, -m0);
                        yn9Var.t(obtain);
                        obtain.recycle();
                        this.g0 = false;
                    }
                }
                if (!this.f0) {
                    return this.g0;
                }
                int i2 = (int) (this.e0 - x);
                int i3 = i2 >= 0 ? i2 : 0;
                if (i3 <= i) {
                    i = i3;
                }
                if (i != this.c0) {
                    this.c0 = i;
                    Y(this.T, this.U, this.V);
                    View view3 = this.W;
                    if (view3 != null) {
                        view3.invalidate();
                        return true;
                    }
                }
            } else if (actionMasked == 2 && !o0(motionEvent.getX(), motionEvent.getY() - hm.L(6.0f))) {
                this.n0 = false;
                View view4 = this.W;
                if (view4 != null) {
                    view4.invalidate();
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.n0 = false;
                View view5 = this.W;
                if (view5 != null) {
                    view5.invalidate();
                }
                vc2 vc2Var = this.a.F;
                if (actionMasked == 1 && vc2Var != null) {
                    vc2Var.K1(this.o0, this.q0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        int L = (hm.L(14.0f) + i) - this.c0;
        yn9 yn9Var = this.X;
        yn9Var.c = L - yn9Var.f;
        yn9Var.d = m0() + hm.L(6.0f) + i2;
        yn9Var.e = i3;
    }

    @Override // vm9, xk7
    public final Layout a() {
        return this.X.b;
    }

    public final void h0(Canvas canvas) {
        zn9 zn9Var = this.a;
        int v0 = brb.v0(zn9Var.D() ? brb.pl : brb.ol, zn9Var.D);
        Paint paint = this.i0;
        paint.setColor(v0);
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, l0(), k0());
        canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
    }

    public final void i0(Canvas canvas) {
        Canvas canvas2;
        zn9 zn9Var = this.a;
        int p1 = brb.p1(0.5f, brb.v0(zn9Var.D() ? brb.Wc : brb.Vc, zn9Var.D));
        qnb qnbVar = this.k0;
        if (qnbVar != null) {
            qnbVar.p = l0() - hm.L(54.0f);
            canvas2 = canvas;
            this.k0.c(hm.L(14.0f), hm.L(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.l0;
        if (drawable == null) {
            drawable = b10.e(a.b, R.drawable.msg_copy);
            this.l0 = drawable;
        }
        if (this.m0 != p1) {
            this.m0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        this.l0.setAlpha(this.n0 ? 128 : op7.d4);
        int l0 = l0() - hm.L(10.0f);
        int n0 = n0();
        this.l0.setBounds(l0 - hm.L(18.0f), n0, l0, hm.L(18.0f) + n0);
        this.l0.draw(canvas2);
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, this.X, this.Y);
    }

    public final void j0(Canvas canvas, boolean z, int i, float f) {
        int l0 = l0();
        int k0 = k0();
        int i2 = this.b0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.j0.rewind();
        RectF rectF = hm.P;
        float f2 = l0;
        float f3 = k0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.j0.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
        canvas.clipPath(this.j0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, op7.d4, 31);
        }
        canvas.save();
        canvas.translate(hm.L(14.0f) - this.c0, m0());
        yn9 yn9Var = this.X;
        if (z) {
            yn9Var.m(canvas, i, f);
        } else {
            yn9Var.d(canvas, yn9Var.T);
        }
        canvas.restore();
        if (z2) {
            float L = this.k0 != null ? hm.L(30.0f) : 0.0f;
            int i3 = this.c0;
            zn9 zn9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, L, hm.L(14.0f), f3);
                zn9Var.z.r(canvas, rectF, 0, Math.min(1.0f, this.c0 / hm.L(14.0f)));
            }
            if (this.c0 < i2) {
                rectF.set(l0 - hm.L(14.0f), L, f2, f3);
                zn9Var.z.r(canvas, rectF, 2, Math.min(1.0f, (i2 - this.c0) / hm.L(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int k0() {
        return hm.L(12.0f) + this.X.b.getHeight() + m0();
    }

    public final int l0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int m0() {
        return hm.L(this.k0 != null ? 32.0f : 12.0f);
    }

    public final int n0() {
        yn9 yn9Var;
        StaticLayout staticLayout;
        return (this.k0 != null || (staticLayout = (yn9Var = this.X).b) == null || staticLayout.getLineCount() == 0) ? hm.L(8.0f) : Math.round(((yn9Var.b.getLineBaseline(0) + m0()) - (hm.L(Math.max(Math.min(10, rha.S0 - 2), (rha.S0 - 2) - this.r0)) * 0.36f)) - (hm.L(18.0f) / 2.0f));
    }

    public final boolean o0(float f, float f2) {
        int l0 = l0();
        if (f < l0 - hm.L(38.0f) || f > l0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (hm.L(26.0f) + n0()));
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        if (!this.X.o(characterStyle, nm9Var)) {
            return false;
        }
        Rect rect = this.b;
        nm9Var.e = ((hm.L(14.0f) + rect.left) - this.c0) - r0.f;
        nm9Var.f = m0() + hm.L(6.0f) + i + rect.top;
        return true;
    }

    @Override // vm9
    public final CharSequence x() {
        CharSequence x = super.x();
        String str = this.q0;
        if (!TextUtils.isEmpty(str)) {
            String b = p67.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(x, " (", b, ")");
            }
        }
        return x;
    }
}
