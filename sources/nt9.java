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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nt9 extends zs9 {
    public final cu9 Z;
    public final cu9[] a0;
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
    public final vub m0;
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
    public final hd7 y0;

    public nt9(du9 du9Var, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, nt9 nt9Var) {
        super(du9Var, rect, i);
        StaticLayout staticLayout;
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.y0 = new hd7(this, (byte) 20);
        this.b0 = this.c;
        this.s0 = pageblockpreformatted.language;
        String w = du9.w(pageblockpreformatted.text);
        this.q0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.r0 = spannableString;
        int length = w.length();
        int i2 = length > 500 ? 3 : length > 220 ? 2 : length > 80 ? 1 : 0;
        this.t0 = i2;
        if (spannableString.length() > 0) {
            au9 au9Var = new au9(this.a, 8, false);
            au9Var.e = i2;
            spannableString.setSpan(au9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new xs9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (nt9Var != null) {
                CharSequence charSequence = nt9Var.r0;
                if (charSequence instanceof sm2) {
                    sm2 sm2Var = (sm2) charSequence;
                    if (!sm2Var.a) {
                        charSequence = sm2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof sm2) {
                        ((sm2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (au9 au9Var2 : (au9[]) append.getSpans(0, append.length(), au9.class)) {
                        append.removeSpan(au9Var2);
                    }
                    au9 au9Var3 = new au9(this.a, 8, false);
                    au9Var3.e = this.t0;
                    append.setSpan(au9Var3, 0, append.length(), 33);
                    um2[] um2VarArr = (um2[]) append.getSpans(0, append.length(), um2.class);
                    for (int i3 = 0; i3 < um2VarArr.length; i3++) {
                        int spanStart = append.getSpanStart(um2VarArr[i3]);
                        int spanStart2 = append.getSpanStart(um2VarArr[i3]);
                        append.removeSpan(um2VarArr[i3]);
                        append.setSpan(um2VarArr[i3], spanStart, spanStart2, 33);
                    }
                    sm2 sm2Var2 = new sm2(this.r0);
                    sm2Var2.c = append;
                    this.r0 = sm2Var2;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.r0;
                xm2.c(spannableString2, 0, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        cu9 cu9Var = new cu9(du9Var, this.r0, bm.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.Z = cu9Var;
        this.a0 = new cu9[]{cu9Var};
        if (!TextUtils.isEmpty(this.s0)) {
            this.m0 = new vub(this.s0, Math.max(8, hoa.S0 - 4), null);
        }
        int M = bm.M(28.0f) + bm.M(14.0f) + (this.m0 != null ? bm.M(12.0f) + ((int) Math.ceil(r5.c)) : 0);
        int max = Math.max(0, cu9Var.h - cu9Var.f) + (bm.M(14.0f) << 1);
        if (this.m0 == null && (staticLayout = cu9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = e37.e(36.0f, bm.M(14.0f) + (((int) Math.ceil(cu9Var.b.getLineRight(0))) - cu9Var.f), max);
        }
        int max2 = Math.max(M, max);
        this.c0 = max2;
        int max3 = Math.max(0, max2 - this.b0);
        this.d0 = max3;
        if (nt9Var != null) {
            this.e0 = Utilities.j(nt9Var.e0, max3, 0);
        }
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (bm.M(6.0f) << 1) + rect.bottom;
    }

    @Override // zs9
    public final int K() {
        return L();
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.b0, this.c0) + rect.left + rect.right;
    }

    @Override // zs9
    public final rwb[] M() {
        return this.a0;
    }

    @Override // zs9
    public final boolean R() {
        if (this.h0) {
            return true;
        }
        OverScroller overScroller = this.x0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // zs9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // zs9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, bm.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override // zs9
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.Z.b;
        if (staticLayout == null || i < 0 || i >= staticLayout.getLineCount()) {
            X(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, bm.M(6.0f));
        j0(canvas);
        l0(canvas, true, i, f);
        k0(canvas);
        canvas.restore();
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = bm.M(14.0f) - this.e0;
        float o0 = o0() + bm.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - bm.M(6.0f))) {
            this.p0 = true;
            View view2 = this.Y;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            if (!this.p0) {
                cu9 cu9Var = this.Z;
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
                    this.i0 = cu9Var.t(motionEvent);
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
                            cu9Var.t(motionEvent);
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
                        cu9Var.t(obtain);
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
            } else if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - bm.M(6.0f))) {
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
                sd2 sd2Var = this.a.F;
                if (actionMasked == 1 && sd2Var != null) {
                    sd2Var.a2(this.q0, this.s0);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // zs9, fp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // zs9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = (bm.M(14.0f) + i) - this.e0;
        cu9 cu9Var = this.Z;
        cu9Var.c = M - cu9Var.f;
        cu9Var.d = o0() + bm.M(6.0f) + i2;
        cu9Var.e = i3;
    }

    public final void j0(Canvas canvas) {
        du9 du9Var = this.a;
        int u0 = eyb.u0(du9Var.D() ? eyb.hl : eyb.gl, du9Var.D);
        Paint paint = this.k0;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        Canvas canvas2;
        du9 du9Var = this.a;
        int p1 = eyb.p1(0.5f, eyb.u0(du9Var.D() ? eyb.Qc : eyb.Pc, du9Var.D));
        vub vubVar = this.m0;
        if (vubVar != null) {
            vubVar.p = n0() - bm.M(54.0f);
            canvas2 = canvas;
            this.m0.c(bm.M(14.0f), bm.M(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.n0;
        if (drawable == null) {
            drawable = o40.e(a.b, R.drawable.msg_copy);
            this.n0 = drawable;
        }
        if (this.o0 != p1) {
            this.o0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        this.n0.setAlpha(this.p0 ? 128 : sv7.d4);
        int n0 = n0() - bm.M(10.0f);
        int p0 = p0();
        this.n0.setBounds(n0 - bm.M(18.0f), p0, n0, bm.M(18.0f) + p0);
        this.n0.draw(canvas2);
    }

    @Override // zs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        int n0 = n0();
        int m0 = m0();
        int i2 = this.d0;
        boolean z2 = i2 > 0;
        canvas.save();
        this.l0.rewind();
        RectF rectF = bm.P;
        float f2 = n0;
        float f3 = m0;
        rectF.set(0.0f, 0.0f, f2, f3);
        this.l0.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.l0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f2, f3, sv7.d4, 31);
        }
        canvas.save();
        canvas.translate(bm.M(14.0f) - this.e0, o0());
        cu9 cu9Var = this.Z;
        if (z) {
            cu9Var.m(canvas, i, f);
        } else {
            cu9Var.d(canvas, cu9Var.T);
        }
        canvas.restore();
        if (z2) {
            float M = this.m0 != null ? bm.M(30.0f) : 0.0f;
            int i3 = this.e0;
            du9 du9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, M, bm.M(14.0f), f3);
                du9Var.z.q(canvas, rectF, 0, Math.min(1.0f, this.e0 / bm.M(14.0f)));
            }
            if (this.e0 < i2) {
                rectF.set(n0 - bm.M(14.0f), M, f2, f3);
                du9Var.z.q(canvas, rectF, 2, Math.min(1.0f, (i2 - this.e0) / bm.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int m0() {
        return bm.M(12.0f) + this.Z.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        return bm.M(this.m0 != null ? 32.0f : 12.0f);
    }

    public final int p0() {
        cu9 cu9Var;
        StaticLayout staticLayout;
        return (this.m0 != null || (staticLayout = (cu9Var = this.Z).b) == null || staticLayout.getLineCount() == 0) ? bm.M(8.0f) : Math.round(((cu9Var.b.getLineBaseline(0) + o0()) - (bm.M(Math.max(Math.min(10, hoa.S0 - 2), (hoa.S0 - 2) - this.t0)) * 0.36f)) - (bm.M(18.0f) / 2.0f));
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f < n0 - bm.M(38.0f) || f > n0 || f2 < 0.0f) {
            return false;
        }
        return f2 <= ((float) (bm.M(26.0f) + p0()));
    }

    @Override // zs9
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        if (!this.Z.o(characterStyle, rs9Var)) {
            return false;
        }
        Rect rect = this.b;
        rs9Var.e = ((bm.M(14.0f) + rect.left) - this.e0) - r0.f;
        rs9Var.f = o0() + bm.M(6.0f) + i + rect.top;
        return true;
    }

    @Override // zs9
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.s0;
        if (!TextUtils.isEmpty(str)) {
            String b = ya7.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
