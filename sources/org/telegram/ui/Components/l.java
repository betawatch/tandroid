package org.telegram.ui.Components;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l extends FrameLayout implements ypd {
    private final Path A0;
    public final Matrix B0;
    public float C0;
    public final Paint D0;
    public final Paint E0;
    public final Paint F0;
    public final RectF G0;
    public final le1 H;
    public eo0 H0;
    public final Drawable I;
    public final RectF I0;
    public final Drawable J;
    public final Paint J0;
    public final k K;
    private final Path K0;
    public boolean L;
    private final Path L0;
    public int M;
    public final go M0;
    public final RectF N;
    public final go N0;
    public final RectF O;
    public final go O0;
    public sje P;
    public int P0;
    public dd Q;
    public final int[] Q0;
    public final int[] R;
    public final int[] R0;
    public final int[] S;
    public xn0 S0;
    public final int[] T;
    public boolean T0;
    public long U;
    public eo0 U0;
    private final Path V;
    public eo0 V0;
    public final float[] W;
    public boolean W0;
    public int X0;
    public final Paint Y0;
    public final Paint Z0;
    public a22 a;
    public final float[] a0;
    public final Paint a1;
    public ls5 b;
    public final go b0;
    private final Path b1;
    public ShapeDrawable c;
    public final int[] c0;
    public final Matrix c1;
    public final Drawable d;
    public final int[] d0;
    public final RectF d1;
    public final String e;
    public final Paint e0;
    public boolean e1;
    public StaticLayout f;
    public final RectF f0;
    public boolean f1;
    public float g0;
    public final eo0[] g1;
    public float h;
    public boolean h0;
    public final tfh h1;
    public final RectF i0;
    public int i1;
    public eo0 j0;
    public int j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public boolean l1;
    public final Paint m0;
    public boolean m1;
    public final TextPaint n;
    public final go n0;
    public final /* synthetic */ ChatActivityEnterView n1;
    public final go o0;
    public final go p0;
    public final go q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    private final Path s0;
    private final Path t0;
    private final Path u0;
    public final Paint v0;
    public final Paint w;
    public final go w0;
    Path x;
    public final go x0;
    public final Paint y;
    public final Paint y0;
    public final Paint z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.n1 = chatActivityEnterView;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new Paint(1);
        this.N = new RectF();
        this.O = new RectF();
        this.R = new int[2];
        this.S = new int[2];
        this.T = new int[2];
        this.V = new Path();
        this.W = new float[]{r4, r4, 0.0f, 0.0f, 0.0f, 0.0f, r4, r4};
        this.a0 = new float[]{0.0f, 0.0f, r2, r2, r2, r2, 0.0f, 0.0f};
        c93 c93Var = c93.h;
        this.b0 = new go(this, 0L, 350L, c93Var);
        this.c0 = new int[2];
        this.d0 = new int[2];
        this.e0 = new Paint(1);
        this.f0 = new RectF();
        this.i0 = new RectF();
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new go(this, 0L, 320L, c93Var);
        this.o0 = new go(this, 0L, 260L, c93.k);
        this.p0 = new go(this, 0L, 60L, c93Var);
        this.q0 = new go(this, 0L, 180L, c93Var);
        this.s0 = new Path();
        this.t0 = new Path();
        this.u0 = new Path();
        this.v0 = new Paint(1);
        this.w0 = new go(this, 0L, 220L, c93Var);
        this.x0 = new go(this, 0L, 220L, c93Var);
        this.y0 = new Paint(1);
        this.z0 = new Paint(1);
        this.A0 = new Path();
        this.B0 = new Matrix();
        this.D0 = new Paint();
        this.E0 = new Paint();
        Paint paint2 = new Paint(1);
        this.F0 = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G0 = new RectF();
        this.I0 = new RectF();
        new TextPaint(1);
        new Paint(1);
        new Paint(1);
        this.J0 = new Paint(1);
        this.K0 = new Path();
        this.L0 = new Path();
        this.M0 = new go(this, 0L, 380L, c93Var);
        this.N0 = new go(this, 0L, 300L, c93Var);
        this.O0 = new go(this, 0L, 180L, c93Var);
        this.P0 = -1;
        this.Q0 = new int[2];
        this.R0 = new int[2];
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Matrix();
        this.d1 = new RectF();
        this.g1 = new eo0[3];
        this.h1 = new tfh((byte) 15);
        k kVar = new k(this, this);
        this.K = kVar;
        dme.l(this, kVar);
        le1 le1Var = new le1(5);
        this.H = le1Var;
        le1Var.setCallback(this);
        le1Var.p = true;
        le1Var.f(1, chatActivityEnterView.S, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(an.O(1.7f));
        Drawable drawable = getResources().getDrawable(R.drawable.lock_round_shadow);
        chatActivityEnterView.M4 = drawable;
        hrd.x(this, drawable, fqd.Me, chatActivityEnterView.N4, PorterDuff.Mode.MULTIPLY);
        this.c = fqd.Z(an.M(5.0f), chatActivityEnterView.M0(fqd.bg));
        textPaint.setTextSize(an.M(14.0f));
        this.d = context.getDrawable(R.drawable.tooltip_arrow);
        this.e = oo6.M0(2131744839, "SlideUpToLock");
        float M = an.M(3.0f);
        float M2 = an.M(3.0f);
        this.I = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.J = getResources().getDrawable(R.drawable.input_video).mutate();
        setWillNotDraw(false);
        updateColors();
    }

    public static float i() {
        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
        return currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f);
    }

    private void setupHintPaint(float f) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.v0;
        wr1.r(paint, style, 1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = fqd.X5;
        float f2 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        paint.setColor(an.B(chatActivityEnterView.M0(i)) < 0.5f ? this.s.getColor() : chatActivityEnterView.M0(fqd.Yf));
        paint.setAlpha((int) (Color.alpha(r4) * f));
    }

    public final void a() {
        if (this.s0.isEmpty()) {
            float O = an.O(0.3f);
            float O2 = an.O(3.9f) + O;
            float f = -an.O(6.2f);
            float O3 = an.O(6.2f);
            float O4 = an.O(4.6f);
            Path path = this.s0;
            path.moveTo(O2 - O4, O3);
            path.lineTo(O2, f);
            path.lineTo(O2 + O4, O3);
            float f2 = O4 * 0.6f;
            path.moveTo(O2 - f2, an.O(2.1f));
            path.lineTo(O2 + f2, an.O(2.1f));
            float f3 = -an.O(0.6f);
            float O5 = O - an.O(2.6f);
            Path path2 = this.t0;
            path2.moveTo(O - an.O(9.2f), f3);
            path2.lineTo(O5, f3);
            path2.moveTo(O5 - an.O(3.2f), f3 - an.O(4.0f));
            path2.lineTo(O5, f3);
            path2.lineTo(O5 - an.O(3.2f), an.O(4.0f) + f3);
            this.u0.moveTo(-an.O(5.0f), an.O(4.0f));
            this.u0.lineTo(0.0f, 0.0f);
            this.u0.lineTo(an.O(5.0f), an.O(4.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        Canvas canvas2;
        float f12;
        int i;
        float f13;
        float f14;
        boolean z;
        float f15;
        RectF rectF;
        float f16;
        int i2;
        float f17;
        Canvas canvas3;
        int D1;
        ChatActivityEnterView chatActivityEnterView;
        int i3;
        int i4;
        boolean z2;
        float i5;
        float f18 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView2 = this.n1;
        float max = Math.max(0.0f, f3) * this.n0.e(chatActivityEnterView2.v0() && !chatActivityEnterView2.l5 && chatActivityEnterView2.g5 == 0.0f && chatActivityEnterView2.x3 && !chatActivityEnterView2.m5);
        RectF rectF2 = this.i0;
        if (max <= 0.01f) {
            rectF2.setEmpty();
            return;
        }
        a();
        go goVar = this.o0;
        goVar.getClass();
        float max2 = Math.max(goVar.f(false, 0.0f), this.q0.e(this.r0));
        float max3 = Math.max(this.p0.f(false, chatActivityEnterView2.z1), this.r0 ? 1.0f : 0.0f);
        float M = an.M(36.0f);
        float f19 = M / 2.0f;
        float V1 = an.V1(an.M(64.0f), M, max3);
        float M2 = an.M(79.0f);
        float M3 = ((an.M(64.0f) - V1) / 2.0f) * 0.70710677f;
        float round = Math.round(f - M2) - M3;
        float round2 = Math.round(((f2 + an.M(170.0f)) - M2) + f4) - M3;
        float f20 = V1 / 2.0f;
        float f21 = round2 - f20;
        float f22 = round2 + f20;
        rectF2.set(round - f20, f21, round + f20, f22);
        float max4 = ((Math.max(0.0f, max2) * 0.08f) + (0.04f * max3) + 1.0f) * ((0.4f * max) + 0.6f);
        canvas.save();
        float M4 = f2 + an.M(170.0f) + f4;
        if (max < 0.999f) {
            f7 = 0.01f;
            f5 = M4;
            f6 = f21;
            f8 = max3;
            f12 = 0.6f;
            f10 = round2;
            f11 = max4;
            canvas2 = canvas;
            f9 = round;
            i = canvas2.saveLayerAlpha(round - V1, round2 - V1, an.M(30.0f) + f, an.M(30.0f) + M4, (int) (max * 255.0f));
        } else {
            f5 = M4;
            f6 = f21;
            f7 = 0.01f;
            f8 = max3;
            f9 = round;
            f10 = round2;
            f11 = max4;
            canvas2 = canvas;
            f12 = 0.6f;
            i = -1;
        }
        canvas2.scale(f11, f11, an.V1(f9, f, f12), an.V1(f10, f5, f12));
        int M0 = chatActivityEnterView2.M0(fqd.Je);
        if (max2 > f7) {
            float f23 = V1 * 0.95f;
            RadialGradient radialGradient = new RadialGradient(f9, f10, f23, new int[]{fqd.q1(0.5f, M0), fqd.q1(0.16f, M0), 0}, new float[]{0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.l0;
            paint.setShader(radialGradient);
            paint.setAlpha((int) (Math.min(1.0f, max2) * 255.0f));
            canvas2.drawCircle(f9, f10, f23, paint);
        }
        boolean z3 = an.B(chatActivityEnterView2.M0(fqd.X5)) < 0.5f;
        RectF rectF3 = an.P;
        float f24 = f9 - f19;
        float f25 = f9 + f19;
        float f26 = f6;
        rectF3.set(f24, f26, f25, f22);
        if (this.T0) {
            float f27 = f9;
            i2 = i;
            f14 = f27;
            f13 = f10;
            z = z3;
            f15 = f25;
            f16 = f26;
            f17 = f19;
            c(canvas, rectF3, f17, -45.0f, f14, f13, g(2));
            canvas3 = canvas;
            rectF = rectF3;
        } else {
            f13 = f10;
            f14 = f9;
            z = z3;
            f15 = f25;
            rectF = rectF3;
            f16 = f26;
            i2 = i;
            f17 = f19;
            canvas3 = canvas;
        }
        if (this.W0) {
            D1 = this.X0;
        } else {
            xn0 xn0Var = this.S0;
            D1 = xn0Var != null ? xn0Var.D1() : 0;
        }
        if (this.T0 || Color.alpha(D1) <= 0) {
            chatActivityEnterView = chatActivityEnterView2;
            i3 = M0;
            i4 = i2;
        } else {
            this.A0.rewind();
            rectF.set(f24, f16, f15, f22);
            i4 = i2;
            this.A0.addRoundRect(rectF, f17, f17, Path.Direction.CW);
            Matrix matrix = this.B0;
            matrix.setRotate(-45.0f, f14, f13);
            this.A0.transform(matrix);
            Paint paint2 = this.z0;
            paint2.setColor(0);
            chatActivityEnterView = chatActivityEnterView2;
            i3 = M0;
            paint2.setShadowLayer(an.O(1.0f), 0.0f, an.O(0.33333334f), D1);
            canvas3.drawPath(this.A0, paint2);
        }
        canvas3.save();
        canvas3.rotate(-45.0f, f14, f13);
        rectF.set(f24, f16, f15, f22);
        if (!this.T0) {
            eo0 eo0Var = this.j0;
            if (eo0Var != null) {
                eo0Var.setBounds((int) (rectF.left - an.O(3.0f)), (int) (rectF.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF.right), (int) (an.O(3.0f) + rectF.bottom));
                this.j0.setAlpha(q28.d4);
                this.j0.draw(canvas3);
            } else {
                canvas3.drawRoundRect(rectF, f17, f17, this.r);
            }
        }
        float i6 = Utilities.i(max2, 1.0f, 0.0f);
        if (i6 > 0.0f) {
            Paint paint3 = this.k0;
            paint3.setColor(i3);
            paint3.setAlpha((int) (Color.alpha(r9) * i6));
            canvas3.drawRoundRect(rectF, f17, f17, paint3);
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint4 = this.y0;
        wr1.r(paint4, style, 0.66f);
        paint4.setColor(z ? 654311423 : 436207616);
        paint4.setAlpha((int) ((1.0f - i6) * Color.alpha(paint4.getColor())));
        rectF.inset(an.O(0.33f), an.O(0.33f));
        canvas3.drawRoundRect(rectF, f17, f17, paint4);
        canvas3.restore();
        float f28 = f20 - f17;
        Paint paint5 = this.m0;
        wr1.r(paint5, style, 1.9f);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(fr2.f(i6, this.s.getColor(), -1));
        canvas3.save();
        canvas3.translate(((f28 - an.O(2.0f)) * (-0.70710677f)) + f14, ((f28 - an.O(2.0f)) * (-0.70710677f)) + f13);
        canvas3.drawPath(this.s0, paint5);
        go goVar2 = this.x0;
        float f29 = f8 * 1.4f;
        float O = an.O(1.5f) * (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * goVar2.c;
        float i7 = (i() + 1.0f) / 2.0f;
        canvas3.translate((3.0f - (i7 * 2.0f)) * i7 * i7 * O, 0.0f);
        paint5.setStrokeWidth(an.O(1.6f));
        canvas3.drawPath(this.t0, paint5);
        paint5.setStrokeWidth(an.O(1.9f));
        canvas3.restore();
        if (!this.r0) {
            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
            if (chatActivityEnterView3.x3 && !chatActivityEnterView3.m5) {
                z2 = true;
                i5 = (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * goVar2.e(z2);
                if (i5 > f7) {
                    setupHintPaint(i5);
                    float i8 = (i() * an.O(2.5f)) + (-(f28 - an.O(3.0f)));
                    canvas3.save();
                    float f30 = i8 * (-0.70710677f);
                    canvas3.translate(f14 + f30, f13 + f30);
                    canvas3.rotate(-45.0f);
                    d(canvas3);
                    canvas3.restore();
                }
                if (i4 >= 0) {
                    canvas3.restoreToCount(i4);
                }
                canvas3.restore();
                invalidate();
            }
        }
        z2 = false;
        i5 = (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * goVar2.e(z2);
        if (i5 > f7) {
        }
        if (i4 >= 0) {
        }
        canvas3.restore();
        invalidate();
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, eo0 eo0Var) {
        float f5;
        int i;
        int i2;
        int i3;
        int i4;
        eo0 eo0Var2;
        byte b;
        int i5 = fqd.X5;
        float f6 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        boolean z = an.B(chatActivityEnterView.M0(i5)) < 0.5f;
        this.b1.rewind();
        this.b1.addRoundRect(rectF, f, f, Path.Direction.CW);
        if (f2 != 0.0f) {
            Matrix matrix = this.c1;
            matrix.setRotate(f2, f3, f4);
            this.b1.transform(matrix);
        }
        if (!this.f1) {
            canvas.save();
            int i6 = Build.VERSION.SDK_INT;
            Path path = this.b1;
            if (i6 >= 26) {
                canvas.clipOutPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            Paint paint = this.a1;
            paint.setColor(-16777216);
            xse xseVar = chatActivityEnterView.u1;
            if (xseVar == null || (!((b = xseVar.c) == 2 || b == 3) || xseVar.Q)) {
                paint.setShadowLayer(an.O(8.0f), 0.0f, an.O(2.0f), fqd.q1((z ? 0.4f : 0.16f) * 1.0f, -16777216));
            } else {
                paint.setShadowLayer(an.O(1.2f), 0.0f, 0.0f, fqd.q1((z ? 0.36f : 0.12f) * 1.0f, -16777216));
            }
            canvas.drawPath(this.b1, paint);
            canvas.restore();
        }
        canvas.save();
        canvas.clipPath(this.b1);
        RectF rectF2 = this.d1;
        if (eo0Var != null) {
            this.b1.computeBounds(rectF2, true);
            f5 = 0.5f;
            eo0Var.setBounds(((int) rectF2.left) - an.M(3.0f), ((int) rectF2.top) - an.M(3.0f), an.M(3.0f) + ((int) rectF2.right), an.M(3.0f) + ((int) rectF2.bottom));
            eo0Var.setAlpha(q28.d4);
            eo0Var.draw(canvas);
        } else {
            f5 = 0.5f;
        }
        if (this.e1) {
            vd2 I0 = chatActivityEnterView.I0();
            wn0 wn0Var = (I0 == null || (eo0Var2 = I0.r) == null) ? null : eo0Var2.w;
            if (wn0Var instanceof c22) {
                wn0Var = ((c22) wn0Var).a;
            }
            int l = wn0Var != null ? wn0Var.l() : z ? -484038096 : -385875969;
            i = fr2.p(l, Math.max(Color.alpha(l), z ? q28.D3 : q28.I3));
        } else {
            i = z ? -1943655888 : -989855745;
        }
        if (chatActivityEnterView.o3()) {
            float f7 = ChatActivityEnterView.s9;
            if (f7 > 0.0f) {
                i = fr2.f(Math.min(1.0f, f7), i, z ? -394624370 : -253104912);
            }
        }
        Paint paint2 = this.Y0;
        paint2.setColor(i);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        boolean z2 = this.e1;
        Paint paint3 = this.Z0;
        if (z2) {
            wr1.r(paint3, Paint.Style.STROKE, 2.0f);
            LinearGradient linearGradient = ChatActivityEnterView.v9;
            if (linearGradient == null || ChatActivityEnterView.w9 != rectF2.top || ChatActivityEnterView.x9 != rectF2.bottom || ChatActivityEnterView.y9 != z) {
                ChatActivityEnterView.w9 = rectF2.top;
                ChatActivityEnterView.x9 = rectF2.bottom;
                ChatActivityEnterView.y9 = z;
                float f8 = rectF2.top;
                float f9 = rectF2.bottom;
                if (z) {
                    i2 = 872415231;
                    i3 = 234881023;
                    i4 = 536870911;
                } else {
                    i2 = 1728053247;
                    i3 = 452984831;
                    i4 = 1090519039;
                }
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f8, 0.0f, f9, new int[]{i2, i3, i4}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
                ChatActivityEnterView.v9 = linearGradient2;
                linearGradient = linearGradient2;
            }
            paint3.setShader(linearGradient);
            paint3.setAlpha(q28.d4);
            canvas.drawPath(this.b1, paint3);
            paint3.setShader(null);
        }
        canvas.restore();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(Math.max(1.0f, an.O(f5)));
        paint3.setColor(z ? 620756991 : 385875968);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.b1, paint3);
    }

    public final void d(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.n1;
        Paint paint = chatActivityEnterView.J8 ? chatActivityEnterView.H8 : null;
        Path path = this.u0;
        Paint paint2 = this.v0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.G0;
        path.computeBounds(rectF, true);
        rectF.inset(-an.M(3.0f), -an.M(3.0f));
        Paint paint3 = this.E0;
        paint3.set(paint);
        int saveLayer = canvas.saveLayer(rectF, paint3);
        canvas.drawPath(this.u0, paint2);
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent) || this.K.f(motionEvent);
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.n1;
        float i = Utilities.i((f4 - 0.55f) / 0.45f, 1.0f, 0.0f) * this.w0.e((!(chatActivityEnterView.H3 == null || chatActivityEnterView.I0 == null || !chatActivityEnterView.C0) || (chatActivityEnterView.W2 && chatActivityEnterView.g1)) && !chatActivityEnterView.m5 && !chatActivityEnterView.A1 && !chatActivityEnterView.l5 && chatActivityEnterView.g5 == 0.0f && chatActivityEnterView.x3);
        this.C0 = i;
        if (i <= 0.01f) {
            return;
        }
        a();
        setupHintPaint(i);
        canvas.save();
        canvas.translate(Math.round(f), ((f2 + f3) - an.M(17.0f)) - (i() * an.O(2.5f)));
        d(canvas);
        canvas.restore();
        invalidate();
    }

    public final void f(Canvas canvas) {
        char c;
        float f;
        Canvas canvas2 = canvas;
        go goVar = this.M0;
        goVar.getClass();
        float f2 = goVar.f(false, 0.0f);
        ChatActivityEnterView chatActivityEnterView = this.n1;
        RectF rectF = chatActivityEnterView.J4;
        float e = this.N0.e(chatActivityEnterView.W1);
        float e2 = this.O0.e(this.P0 >= 0);
        RectF rectF2 = this.I0;
        if (f2 <= 0.0f || rectF.isEmpty()) {
            c = 0;
            rectF2.setEmpty();
        } else {
            float width = rectF.width();
            float measuredWidth = getMeasuredWidth() - rectF.right;
            rectF2.set(measuredWidth, rectF.top, width + measuredWidth, rectF.bottom);
            float V1 = (1.0f - (e2 * 0.06f)) * an.V1(0.6f, 1.0f, f2);
            canvas2.save();
            canvas2.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            float f3 = f2 * 255.0f;
            int i = (int) f3;
            eo0 eo0Var = this.H0;
            if (eo0Var != null) {
                c = 0;
                f = 0.0f;
                eo0Var.setBounds((int) (rectF2.left - an.O(3.0f)), (int) (rectF2.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF2.right), (int) (an.O(3.0f) + rectF2.bottom));
                this.H0.setAlpha(i);
                this.H0.draw(canvas2);
            } else {
                c = 0;
                f = 0.0f;
                Paint paint = this.r;
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f2));
                canvas2.drawRoundRect(rectF2, rectF2.width() / 2.0f, rectF2.width() / 2.0f, paint);
                paint.setAlpha(alpha);
            }
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            if (e < 1.0f) {
                Paint.Style style = Paint.Style.STROKE;
                Paint paint2 = this.J0;
                wr1.r(paint2, style, 1.66f);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStrokeJoin(Paint.Join.ROUND);
                paint2.setColor(this.s.getColor());
                paint2.setAlpha((int) ((1.0f - e) * Color.alpha(r3.getColor()) * f2));
                canvas2.save();
                float V12 = an.V1(1.0f, 0.6f, e);
                canvas2.scale(V12, V12, centerX, centerY);
                float O = an.O(3.6f) + centerX;
                float O2 = centerY - an.O(5.85f);
                float O3 = an.O(5.85f) + centerY;
                float O4 = an.O(4.3f);
                canvas2.drawLine(O - O4, O3, O, O2, paint2);
                canvas.drawLine(O, O2, O + O4, O3, paint2);
                float f4 = O4 * 0.6f;
                canvas.drawLine(O - f4, an.O(1.9f) + centerY, O + f4, an.O(1.9f) + centerY, paint2);
                float O5 = centerY - an.O(0.6f);
                float O6 = centerX - an.O(2.6f);
                canvas.drawLine(centerX - an.O(9.4f), O5, O6, O5, paint2);
                canvas.drawLine(O6 - an.O(2.6f), O5 - an.O(2.6f), O6, O5, paint2);
                canvas2 = canvas;
                canvas2.drawLine(O6 - an.O(2.6f), an.O(2.6f) + O5, O6, O5, paint2);
                canvas2.restore();
            }
            if (e > f) {
                float V13 = an.V1(0.6f, 1.0f, e) * 0.9285f;
                Drawable drawable = this.I;
                int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / 2.0f) * V13);
                int intrinsicHeight = (int) ((drawable.getIntrinsicHeight() / 2.0f) * V13);
                int i2 = (int) centerX;
                int i3 = (int) centerY;
                drawable.setBounds(i2 - intrinsicWidth, i3 - intrinsicHeight, i2 + intrinsicWidth, i3 + intrinsicHeight);
                drawable.setAlpha((int) (f3 * e));
                drawable.draw(canvas2);
                drawable.setAlpha(q28.d4);
            }
            canvas2.restore();
        }
        getLocationInWindow(this.R0);
        chatActivityEnterView.getLocationInWindow(this.Q0);
        chatActivityEnterView.A0(this, canvas2, r0[c], r0[1], -100000.0f, r3[1]);
    }

    public final eo0 g(int i) {
        go0 go0Var = this.n1.N1;
        if (go0Var == null) {
            return null;
        }
        eo0[] eo0VarArr = this.g1;
        if (eo0VarArr[i] == null) {
            eo0 c = go0Var.c(this, this.h1, false);
            eo0VarArr[i] = c;
            c.s(0.0f);
            eo0VarArr[i].a0 = 0.0f;
        }
        return eo0VarArr[i];
    }

    public final void h() {
        a22 a22Var = this.a;
        if (a22Var != null) {
            a22Var.u0 = new u12(this, a22Var, (byte) 1);
            a22Var.f(true);
            this.a = null;
        }
        ls5 ls5Var = this.b;
        if (ls5Var != null) {
            ls5Var.u0 = new v12(this, ls5Var, (byte) 2);
            ls5Var.f(true);
            this.b = null;
        }
    }

    public final int j(float f, float f2) {
        RectF rectF = this.I0;
        if (!rectF.isEmpty() && this.M0.c >= 0.8f) {
            RectF rectF2 = an.P;
            rectF2.set(rectF);
            rectF2.inset(-an.M(6.0f), -an.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void k() {
        h();
        ChatActivityEnterView chatActivityEnterView = this.n1;
        qx1 qx1Var = chatActivityEnterView.H3;
        byte b = 0;
        byte b2 = 1;
        if (!chatActivityEnterView.o3()) {
            a22 a22Var = new a22(getContext());
            this.b = a22Var;
            a22Var.p(1.0f, 0.0f);
            this.b.r(true);
            this.b.o(15.0f, 8.0f, 8.0f, 8.0f);
            if (!chatActivityEnterView.g1) {
                r5 = chatActivityEnterView.S ? 2131742956 : 2131742957;
            } else if (chatActivityEnterView.e3()) {
                r5 = 2131743028;
            }
            this.b.v(an.X2(oo6.M0(r5, null)));
            ls5 ls5Var = this.b;
            ls5Var.h = ls5.a(ls5Var.getText(), this.b.getTextPaint());
            if (chatActivityEnterView.e3()) {
                this.b.m();
            } else {
                wp7.g1().edit().putInt("voiceoncehint", wp7.g1().getInt("voiceoncehint", 0) + 1).apply();
            }
            addView(this.b, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 54.0f, 58.0f));
            ls5 ls5Var2 = this.b;
            ls5Var2.u0 = new v12(this, ls5Var2, b);
            ls5Var2.y();
            return;
        }
        ls5 ls5Var3 = new ls5(getContext(), 3);
        ls5Var3.s(13.0f);
        if (qx1Var == null || an.B(chatActivityEnterView.M0(fqd.X5)) >= 0.5f) {
            chatActivityEnterView.setHintGlass(ls5Var3);
        } else {
            go0 go0Var = qx1Var.P;
            jo0 jo0Var = new jo0(chatActivityEnterView.N4);
            jo0Var.e = new tz1((byte) 1);
            jo0Var.f(872415231, 872415231);
            jo0Var.e(452984831, 452984831);
            jo0Var.d(808661811, 805306368);
            jo0Var.n = an.O(6.0f);
            jo0Var.r = 0.0f;
            jo0Var.f = 1.0f;
            jo0Var.h = 1.0f;
            ls5Var3.l(go0Var, jo0Var);
        }
        ls5Var3.r(true);
        ls5Var3.v(an.X2(oo6.M0(chatActivityEnterView.e3() ? 2131743028 : 2131743029, null)));
        ls5Var3.h = ls5.a(ls5Var3.getText(), ls5Var3.getTextPaint());
        if (chatActivityEnterView.e3()) {
            ls5Var3.m();
        }
        if (!chatActivityEnterView.e3()) {
            wp7.g1().edit().putInt("voiceoncehint", wp7.g1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(ls5Var3, hyg.e(-1, q28.d3, 48));
        this.b = ls5Var3;
        this.L = true;
        ls5Var3.u0 = new v12(this, ls5Var3, b2);
        RectF rectF = this.O;
        m(ls5Var3, rectF.centerX(), rectF.top - an.M(4.0f));
    }

    public final void l(Canvas canvas) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f2;
        float f3;
        zz1 zz1Var = this.n1.j1;
        if (zz1Var != null) {
            qje qjeVar = zz1Var.c0;
            if (zz1Var.a0 && qjeVar.a()) {
                int[] iArr = this.R;
                zz1Var.getLocationInWindow(iArr);
                int[] iArr2 = this.S;
                getLocationInWindow(iArr2);
                int i9 = 0;
                float f4 = iArr[0] - iArr2[0];
                int i10 = 1;
                float f5 = iArr[1] - iArr2[1];
                Paint paint = qjeVar.j;
                RectF rectF = qjeVar.a;
                if (qjeVar.e != null && qjeVar.d != null) {
                    float uptimeMillis = (SystemClock.uptimeMillis() - qjeVar.g) / 1000.0f;
                    float f6 = an.p;
                    float width = rectF.width() / qjeVar.b;
                    float f7 = qjeVar.k;
                    float min = f7 >= 0.0f ? Math.min(f7, rectF.height() / 2.0f) : rectF.height() / 2.0f;
                    int i11 = qjeVar.b * qjeVar.c;
                    boolean z = Build.VERSION.SDK_INT >= 29 || !canvas.isHardwareAccelerated();
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < 6) {
                        int i14 = i12 / 3;
                        int i15 = i12 % 3;
                        int i16 = i13;
                        int i17 = i9;
                        while (i17 < i11) {
                            int i18 = qjeVar.b;
                            int i19 = i10;
                            float f8 = uwb.f(i17 % i18, 0.5f, width, rectF.left);
                            float height = (rectF.height() * (((i17 / i18) + 0.5f) / qjeVar.c)) + rectF.top;
                            float max = Math.max(0.0f, Math.abs(height - ((rectF.height() / 2.0f) + rectF.top)) - ((rectF.height() / 2.0f) - min));
                            float f9 = f5;
                            float sqrt = min - ((float) Math.sqrt(Math.max((min * min) - (max * max), 0.0f)));
                            if (i14 == 0) {
                                sqrt = -sqrt;
                            }
                            RectF rectF2 = rectF;
                            int max2 = (((qjeVar.b * i14) + ((int) Math.max(0.0d, Math.min(qjeVar.b - 1, Math.floor(((sqrt + f8) - rectF.left) / width))))) * 3) + i15;
                            float f10 = qjeVar.e[max2];
                            if (f10 >= -1000000.0f && (i7 = (i6 = qjeVar.d[i17]) >>> 24) >= 3) {
                                int floatToIntBits = ((-1640531535) * i17) ^ Float.floatToIntBits(f10);
                                float b = qje.b(floatToIntBits, i19);
                                float b2 = qje.b(floatToIntBits, 2);
                                float b3 = qje.b(floatToIntBits, 3);
                                float b4 = qje.b(floatToIntBits, 4);
                                float b5 = qje.b(floatToIntBits, 5);
                                float b6 = qje.b(floatToIntBits, 6);
                                float f11 = (0.08f * b) + f10 + 0.012f;
                                float f12 = qjeVar.f[max2];
                                if (f12 < 0.0f || f11 <= f12) {
                                    float f13 = uptimeMillis - f11;
                                    float f14 = 1.0f;
                                    if (f13 < 0.0f) {
                                        f3 = width + 1.0f;
                                        i8 = i6;
                                        f = f4;
                                        f2 = 1.0f;
                                    } else {
                                        float f15 = f13 / (((b2 * 0.6f) + 0.7f) * 0.85f);
                                        if (f15 < 1.0f) {
                                            float f16 = i14 == 0 ? -1.0f : 1.0f;
                                            float f17 = ((b3 * 30.0f) + 4.0f) * f16 * f6;
                                            float f18 = ((46.0f * b5) + 24.0f) * f16 * f6;
                                            i8 = i6;
                                            f8 = (f18 * 0.5f * f13 * f13) + (f17 * f13) + f8 + uwb.C((float) Math.sin((b5 * 6.283f) + (7.0f * f13)), 6.0f, f15, f6);
                                            height = ((-((70.0f * b6) + 40.0f)) * f6 * 0.5f * f13 * f13) + ((-((b4 * 40.0f) + 12.0f)) * f6 * f13) + height + uwb.C((float) Math.cos((6.283f * b6) + (5.0f * f13)), 6.0f, f15, f6);
                                            float A = uwb.A(f15, -0.6999999f, 1.05f, width) * (b > 0.93f ? 1.6f : 1.0f);
                                            f = f4;
                                            f2 = 1.0f;
                                            float j = rw2.j(f15, 0.4f, 0.6f, 1.0f, 0.0f);
                                            f14 = 1.0f - ((3.0f - (j * 2.0f)) * (j * j));
                                            f3 = A;
                                        }
                                    }
                                    int i20 = (int) (i7 * f14 * f2);
                                    if (i20 > 0) {
                                        int i21 = (i20 << 24) | (i8 & 16777215);
                                        if (z) {
                                            i = i11;
                                            float f19 = height;
                                            i2 = i12;
                                            i3 = i17;
                                            float[] fArr = qjeVar.h;
                                            if (fArr == null || fArr.length < (i16 + 1) * 12) {
                                                i4 = 1;
                                                int max3 = Math.max(TLObject.FLAG_12, (i16 + 1) << 1);
                                                float[] fArr2 = new float[max3 * 12];
                                                int[] iArr3 = new int[max3 * 6];
                                                float[] fArr3 = qjeVar.h;
                                                if (fArr3 != null) {
                                                    i5 = 0;
                                                    System.arraycopy(fArr3, 0, fArr2, 0, i16 * 12);
                                                    System.arraycopy(qjeVar.i, 0, iArr3, 0, i16 * 6);
                                                } else {
                                                    i5 = 0;
                                                }
                                                qjeVar.h = fArr2;
                                                qjeVar.i = iArr3;
                                                fArr = fArr2;
                                            } else {
                                                i5 = 0;
                                                i4 = 1;
                                            }
                                            float f20 = f3 / 2.0f;
                                            float f21 = (f8 + f) - f20;
                                            float f22 = (f19 + f9) - f20;
                                            float f23 = f21 + f3;
                                            float f24 = f3 + f22;
                                            int i22 = i16 * 12;
                                            fArr[i22] = f21;
                                            fArr[i22 + 1] = f22;
                                            fArr[i22 + 2] = f23;
                                            fArr[i22 + 3] = f22;
                                            fArr[i22 + 4] = f21;
                                            fArr[i22 + 5] = f24;
                                            fArr[i22 + 6] = f23;
                                            fArr[i22 + 7] = f22;
                                            fArr[i22 + 8] = f21;
                                            fArr[i22 + 9] = f24;
                                            fArr[i22 + 10] = f23;
                                            fArr[i22 + 11] = f24;
                                            int i23 = i16 * 6;
                                            for (int i24 = i5; i24 < 6; i24++) {
                                                qjeVar.i[i23 + i24] = i21;
                                            }
                                            i16++;
                                            i17 = i3 + 1;
                                            int i25 = i5;
                                            i11 = i;
                                            i9 = i25;
                                            i12 = i2;
                                            i10 = i4;
                                            f4 = f;
                                            f5 = f9;
                                            rectF = rectF2;
                                        } else {
                                            paint.setColor(i21);
                                            float f25 = f8 + f;
                                            float f26 = f3 / 2.0f;
                                            float f27 = height + f9;
                                            i3 = i17;
                                            i2 = i12;
                                            i = i11;
                                            canvas.drawRect(f25 - f26, f27 - f26, f25 + f26, f27 + f26, paint);
                                        }
                                    }
                                    i = i11;
                                    i2 = i12;
                                    i3 = i17;
                                } else {
                                    i = i11;
                                    i3 = i17;
                                    f = f4;
                                    i2 = i12;
                                }
                                i5 = 0;
                                i4 = 1;
                                i17 = i3 + 1;
                                int i252 = i5;
                                i11 = i;
                                i9 = i252;
                                i12 = i2;
                                i10 = i4;
                                f4 = f;
                                f5 = f9;
                                rectF = rectF2;
                            }
                            f = f4;
                            i = i11;
                            i2 = i12;
                            i3 = i17;
                            i5 = 0;
                            i4 = 1;
                            i17 = i3 + 1;
                            int i2522 = i5;
                            i11 = i;
                            i9 = i2522;
                            i12 = i2;
                            i10 = i4;
                            f4 = f;
                            f5 = f9;
                            rectF = rectF2;
                        }
                        i12++;
                        i11 = i11;
                        i9 = i9;
                        i13 = i16;
                        f4 = f4;
                    }
                    if (z && i13 > 0) {
                        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i13 * 12, qjeVar.h, 0, null, 0, qjeVar.i, 0, null, 0, 0, paint);
                    }
                }
                invalidate();
            }
        }
    }

    public final void m(ls5 ls5Var, float f, float f2) {
        int max = getMeasuredWidth() > 0 ? Math.max(an.M(2.0f), Math.round((getMeasuredWidth() - f) - an.O(25.0f))) : an.M(8.0f);
        if (ls5Var.getPaddingRight() != max || ls5Var.getPaddingLeft() != an.M(8.0f)) {
            ls5Var.setPadding(an.M(8.0f), 0, max, 0);
        }
        ls5Var.z(f, f2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x0301, code lost:
    
        if (r13.X4 != 0.0f) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0b2d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0bfc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0c6f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0c88  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0d16  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0da8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0db7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0daa  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0d8f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0df9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0c34  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float M;
        float M2;
        float e;
        float f4;
        float f5;
        boolean o3;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        boolean z;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        int i2;
        boolean z2;
        boolean z3;
        float i3;
        float f22;
        float O;
        boolean z4;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        RectF rectF;
        float f28;
        float f29;
        float f30;
        l lVar;
        float f31;
        Paint paint;
        float f32;
        int i4;
        Canvas canvas2;
        a22 a22Var;
        Paint paint2;
        Paint paint3;
        float f33;
        float f34;
        RectF rectF2;
        float f35;
        float f36;
        float f37;
        float f38;
        float f39;
        int i5;
        int saveLayerAlpha;
        float f40;
        float interpolation;
        float i6;
        float f41;
        float interpolation2;
        float f42;
        float f43;
        float f44;
        float f45;
        float f46;
        float f47;
        Drawable drawable;
        float f48;
        ChatActivityEnterView chatActivityEnterView;
        RectF rectF3;
        float f49;
        float f50;
        float M3;
        boolean z5;
        float O2;
        float O3;
        boolean z6;
        int i7;
        sje sjeVar;
        boolean e3;
        lz1 lz1Var;
        float f51;
        float C;
        float f52;
        float f53;
        float interpolation3;
        vd2 I0;
        eo0 eo0Var;
        wn0 wn0Var;
        boolean z7 = this.W0;
        ChatActivityEnterView chatActivityEnterView2 = this.n1;
        if (!z7 && chatActivityEnterView2.N1 != null && (I0 = chatActivityEnterView2.I0()) != null && (eo0Var = I0.r) != null && (wn0Var = eo0Var.w) != null) {
            eo0 c = chatActivityEnterView2.N1.c(this, wn0Var, false);
            this.U0 = c;
            c.s(an.M(18.0f));
            this.U0.r(an.M(3.0f));
            this.U0.a0 = 0.0f;
            eo0 c2 = chatActivityEnterView2.N1.c(this, wn0Var, false);
            this.V0 = c2;
            c2.s(an.M(18.0f));
            this.V0.r(an.M(3.0f));
            this.V0.a0 = 0.0f;
            eo0 c3 = chatActivityEnterView2.N1.c(this, wn0Var, false);
            this.j0 = c3;
            c3.s(0.0f);
            eo0 eo0Var2 = this.j0;
            eo0Var2.a0 = 0.0f;
            eo0Var2.r(an.M(3.0f));
            this.X0 = wn0Var.D1();
            this.W0 = true;
        }
        float f54 = chatActivityEnterView2.Y4;
        float f55 = f54 <= 0.5f ? f54 / 0.5f : f54 <= 0.75f ? 1.0f - (((f54 - 0.5f) / 0.25f) * 0.1f) : (((f54 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
        long currentTimeMillis = System.currentTimeMillis() - this.U;
        this.U = System.currentTimeMillis();
        float f56 = chatActivityEnterView2.c5;
        if (f56 != 10000.0f) {
            float max = Math.max(0.0f, chatActivityEnterView2.b5 - f56);
            float M4 = an.M(5.0f);
            if (max <= M4) {
                f = 0.75f;
                f2 = 0.0f;
            } else {
                f = 0.75f;
                f2 = Math.round(((max - M4) * an.M(57.0f)) / (an.M(57.0f) - M4));
            }
            if (f2 > an.M(57.0f)) {
                f2 = an.M(57.0f);
            }
        } else {
            f = 0.75f;
            f2 = 0.0f;
        }
        float M5 = 1.0f - (f2 / an.M(57.0f));
        int measuredWidth = getMeasuredWidth() - an.N(26.0f);
        if (chatActivityEnterView2.o3()) {
            f3 = 5.0f;
            if (chatActivityEnterView2.m5) {
                i = Math.round(an.M(12.0f) * M5);
                int i8 = measuredWidth - i;
                float measuredHeight = getMeasuredHeight() - an.M(194.0f);
                if (chatActivityEnterView2.m5) {
                    M = an.M(36.0f) + ((int) (an.M(28.0f) * M5));
                    M2 = (((an.M(60.0f) - (an.M(14.0f) * M5)) + measuredHeight) + ((int) ((1.0f - f55) * an.M(30.0f)))) - ((int) f2);
                    e = wr1.e(2.0f, M5, an.O(2.0f) + (((M / 2.0f) + M2) - an.O(8.0f))) - (an.O(10.0f) * M5);
                    f4 = (1.0f - M5) * 9.0f;
                    chatActivityEnterView2.e5 = 0.0f;
                    f5 = 0.0f;
                } else {
                    M = an.M(36.0f);
                    M2 = wr1.e(14.0f, M5, (((1.0f - f55) * an.O(30.0f)) + (an.M(60.0f) + measuredHeight)) - f2);
                    e = an.O(2.0f) + (((M / 2.0f) + M2) - an.O(8.0f));
                    float f57 = M5 > 0.4f ? 1.0f : M5 / 0.4f;
                    float f58 = chatActivityEnterView2.e5;
                    f4 = dd9.d(1.0f, f57, f58 * 15.0f, (1.0f - f58) * (1.0f - M5) * 9.0f);
                    f5 = M5;
                }
                float f59 = f4;
                o3 = chatActivityEnterView2.o3();
                this.e1 = !o3 && an.B(chatActivityEnterView2.M0(fqd.X5)) >= 0.5f;
                this.f1 = !o3 && chatActivityEnterView2.m5;
                if (o3) {
                    int[] iArr = this.c0;
                    if (chatActivityEnterView2.K0(iArr)) {
                        int[] iArr2 = this.d0;
                        getLocationInWindow(iArr2);
                        float f60 = iArr[1] - iArr2[1];
                        float f61 = M2;
                        f10 = chatActivityEnterView2.m5 ? f5 : 0.0f;
                        float f62 = f2;
                        if (chatActivityEnterView2.G7) {
                            interpolation3 = chatActivityEnterView2.L7;
                            f12 = f60;
                            f6 = measuredHeight;
                            f52 = e;
                            f53 = 0.0f;
                        } else {
                            f12 = f60;
                            f6 = measuredHeight;
                            f52 = e;
                            f53 = 0.0f;
                            interpolation3 = c93.j.getInterpolation(Utilities.i(chatActivityEnterView2.g5, 1.0f, 0.0f));
                        }
                        if (chatActivityEnterView2.G7 && interpolation3 > f53 && chatActivityEnterView2.c3(false)) {
                            chatActivityEnterView2.getLocationInWindow(this.T);
                            i8 = Math.round(an.V1(i8, (chatActivityEnterView2.a8.centerX() + r9[0]) - iArr2[0], interpolation3));
                        }
                        float f63 = (M / 2.0f) + f61;
                        float V1 = an.V1(an.V1(M, an.O(44.0f), f10), an.O(40.0f), interpolation3);
                        float V12 = an.V1(an.V1(f63, f12 - f62, f10), an.O(41.0f) + f12, interpolation3);
                        f8 = V12 - (V1 / 2.0f);
                        f9 = an.V1((V12 - f63) + f52, V12 - an.O(6.0f), f10);
                        f7 = V1;
                        f11 = interpolation3;
                        int i9 = i8;
                        z = chatActivityEnterView2.V4;
                        float f64 = f9;
                        RectF rectF4 = this.N;
                        if (z) {
                            f13 = M5;
                            if (System.currentTimeMillis() - chatActivityEnterView2.W4 > 200) {
                                f14 = 0.0f;
                                if (f13 < 0.8f || chatActivityEnterView2.m5 || chatActivityEnterView2.d5 != f14 || chatActivityEnterView2.g5 != f14) {
                                    chatActivityEnterView2.V4 = false;
                                }
                                boolean z8 = chatActivityEnterView2.V4;
                                float f65 = chatActivityEnterView2.X4;
                                if (!z8) {
                                    float f66 = f65 - (currentTimeMillis / 150.0f);
                                    chatActivityEnterView2.X4 = f66;
                                    if (f66 < 0.0f) {
                                        chatActivityEnterView2.X4 = 0.0f;
                                    }
                                } else if (f65 != 1.0f) {
                                    float f67 = (currentTimeMillis / 150.0f) + f65;
                                    chatActivityEnterView2.X4 = f67;
                                    if (f67 >= 1.0f) {
                                        chatActivityEnterView2.X4 = 1.0f;
                                        boolean z9 = pwa.a;
                                        SharedPreferences.Editor edit = wp7.g1().edit();
                                        int i10 = pwa.M + 1;
                                        pwa.M = i10;
                                        edit.putInt("lockRecordAudioVideoHint", i10);
                                        edit.apply();
                                    }
                                }
                                int i11 = (int) (chatActivityEnterView2.X4 * 255.0f);
                                this.c.setAlpha(i11);
                                Drawable drawable2 = this.d;
                                drawable2.setAlpha(i11);
                                this.n.setAlpha(i11);
                                if (this.f != null) {
                                    canvas.save();
                                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.translate((getMeasuredWidth() - this.h) - an.M(44.0f), an.O(16.0f) + f6);
                                    f16 = f7;
                                    f15 = f8;
                                    this.c.setBounds(-an.M(8.0f), -an.M(2.0f), (int) (this.h + an.M(36.0f)), (int) (an.O(4.0f) + this.f.getHeight()));
                                    this.c.draw(canvas);
                                    this.f.draw(canvas);
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(getMeasuredWidth() - an.M(26.0f), ((this.f.getHeight() / 2.0f) + (an.O(17.0f) + f6)) - (an.O(3.0f) * chatActivityEnterView2.f5));
                                    this.x.reset();
                                    this.x.setLastPoint(-an.O(f3), an.O(4.0f));
                                    this.x.lineTo(0.0f, 0.0f);
                                    this.x.lineTo(an.O(f3), an.O(4.0f));
                                    Paint paint4 = this.y;
                                    paint4.setColor(-1);
                                    paint4.setAlpha(i11);
                                    paint4.setStyle(Paint.Style.STROKE);
                                    paint4.setStrokeCap(Paint.Cap.ROUND);
                                    paint4.setStrokeJoin(Paint.Join.ROUND);
                                    paint4.setStrokeWidth(an.O(1.5f));
                                    canvas.drawPath(this.x, paint4);
                                    canvas.restore();
                                    canvas.save();
                                    drawable2.setBounds(i9 - (drawable2.getIntrinsicWidth() / 2), (int) (an.O(20.0f) + this.f.getHeight() + f6), wr1.w(2, i9, drawable2), drawable2.getIntrinsicHeight() + ((int) (an.O(20.0f) + this.f.getHeight() + f6)));
                                    drawable2.draw(canvas);
                                    canvas.restore();
                                    float e2 = this.b0.e(!chatActivityEnterView2.g1 && chatActivityEnterView2.a2 >= 59000);
                                    f17 = chatActivityEnterView2.g5;
                                    if (f17 != 0.0f || chatActivityEnterView2.l1 == null) {
                                        f18 = chatActivityEnterView2.d5;
                                        if (f18 == 0.0f) {
                                            float f68 = f18 > 0.6f ? 1.0f : f18 / 0.6f;
                                            if (!chatActivityEnterView2.k0) {
                                                f18 = rw2.C(f18, 0.6f, 0.4f, 0.0f);
                                            }
                                            c93 c93Var = c93.j;
                                            float interpolation4 = c93Var.getInterpolation(f68);
                                            f19 = c93Var.getInterpolation(f18);
                                            f20 = interpolation4;
                                        } else {
                                            f19 = 0.0f;
                                            f20 = 0.0f;
                                        }
                                    } else {
                                        float f69 = f17 > 0.38f ? 1.0f : f17 / 0.38f;
                                        if (f17 > 0.63f) {
                                            C = 1.0f;
                                            f51 = 0.0f;
                                        } else {
                                            f51 = 0.0f;
                                            C = rw2.C(f17, 0.38f, 0.25f, 0.0f);
                                        }
                                        c93 c93Var2 = c93.j;
                                        float interpolation5 = c93Var2.getInterpolation(f69);
                                        c93Var2.getInterpolation(C);
                                        f19 = f51;
                                        f20 = interpolation5;
                                    }
                                    if (chatActivityEnterView2.o1) {
                                        post(new az1(chatActivityEnterView2, (byte) 29));
                                    }
                                    canvas.save();
                                    float measuredWidth2 = getMeasuredWidth();
                                    int measuredHeight2 = getMeasuredHeight() - chatActivityEnterView2.r2.getMeasuredHeight();
                                    if (chatActivityEnterView2.M1 || !chatActivityEnterView2.d6 || (lz1Var = chatActivityEnterView2.i1) == null || lz1Var.getVisibility() != 0) {
                                        f21 = f19;
                                        i2 = 0;
                                    } else {
                                        f21 = f19;
                                        i2 = w50.d(44.0f, chatActivityEnterView2.q2.getMeasuredHeight(), 0);
                                    }
                                    canvas.clipRect(0.0f, 0.0f, measuredWidth2, (measuredHeight2 + i2) - chatActivityEnterView2.l9);
                                    float f70 = 1.0f - chatActivityEnterView2.Z4;
                                    float f71 = f70 == 0.0f ? f70 : f21 != 0.0f ? f21 : 0.0f;
                                    long uptimeMillis = SystemClock.uptimeMillis();
                                    float min = chatActivityEnterView2.k5 != 0 ? 16.0f : Math.min(48.0f, uptimeMillis - r8);
                                    chatActivityEnterView2.k5 = uptimeMillis;
                                    if (!chatActivityEnterView2.l5) {
                                        float f72 = chatActivityEnterView2.a5;
                                        if (f72 >= 0.65f) {
                                            if (f72 > f) {
                                                chatActivityEnterView2.j5 = true;
                                            }
                                            z2 = false;
                                            z3 = chatActivityEnterView2.j5;
                                            if (!z3) {
                                                chatActivityEnterView2.V4 = z2;
                                            }
                                            i3 = Utilities.i(cz6.c(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                            chatActivityEnterView2.i5 = i3;
                                            chatActivityEnterView2.h5 = uwb.B(i3, 2.0f, 3.0f, i3 * i3);
                                            if (i3 > 0.0f && i3 < 1.0f) {
                                                invalidate();
                                            }
                                            float O4 = an.O(72.0f);
                                            float f73 = O4 * f71;
                                            if (o3) {
                                                O = 0.0f;
                                                f22 = 1.0f;
                                            } else {
                                                f22 = 1.0f;
                                                O = (1.0f - f71) * an.O(24.0f) * f20;
                                            }
                                            float f74 = f73 + O;
                                            float f75 = chatActivityEnterView2.h5;
                                            float z10 = jl4.z(f22, f75, O4, f74);
                                            float f76 = z10 > O4 ? O4 : z10;
                                            float f77 = f22 - e2;
                                            float f78 = f22 - f21;
                                            float f79 = f75 * chatActivityEnterView2.Z4 * f77 * f78;
                                            float f80 = i9;
                                            float f81 = f64 + f76;
                                            canvas.scale(f79, f79, f80, f81);
                                            float V13 = o3 ? an.V1(an.V1(an.O(18.0f), an.O(22.0f), f10), an.O(20.0f), f11) : an.O(18.0f);
                                            float f82 = f80 - V13;
                                            float f83 = f15 + f76;
                                            float f84 = f80 + V13;
                                            rectF4.set(f82, f83, f84, f83 + f16);
                                            z4 = this.T0;
                                            Paint paint5 = this.r;
                                            if (z4) {
                                                f25 = f81;
                                                f24 = f80;
                                                f26 = f83;
                                                f27 = e2;
                                                f23 = f84;
                                                f28 = 0.4f;
                                                f29 = 44.0f;
                                                f30 = 2.0f;
                                                f31 = f79;
                                                paint = paint5;
                                                f32 = f82;
                                                i4 = 2;
                                                c(canvas, rectF4, V13, 0.0f, 0.0f, 0.0f, g(0));
                                                lVar = this;
                                                canvas2 = canvas;
                                                rectF = rectF4;
                                            } else {
                                                f23 = f84;
                                                f24 = f80;
                                                f25 = f81;
                                                f26 = f83;
                                                f27 = e2;
                                                rectF = rectF4;
                                                f28 = 0.4f;
                                                f29 = 44.0f;
                                                f30 = 2.0f;
                                                lVar = this;
                                                f31 = f79;
                                                paint = paint5;
                                                f32 = f82;
                                                i4 = 2;
                                                canvas2 = canvas;
                                                eo0 eo0Var3 = lVar.U0;
                                                if (eo0Var3 != null) {
                                                    eo0Var3.setBounds((int) (rectF.left - an.O(3.0f)), (int) (rectF.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF.right), (int) (an.O(3.0f) + rectF.bottom));
                                                    lVar.U0.draw(canvas2);
                                                } else {
                                                    chatActivityEnterView2.M4.setBounds((int) (rectF.left - an.O(3.0f)), (int) (rectF.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF.right), (int) (an.O(3.0f) + rectF.bottom));
                                                    chatActivityEnterView2.M4.draw(canvas2);
                                                    canvas2.drawRoundRect(rectF, an.O(18.0f), an.O(18.0f), paint);
                                                }
                                            }
                                            chatActivityEnterView2.J4.set(rectF);
                                            RectF rectF5 = chatActivityEnterView2.J4;
                                            float centerX = rectF5.centerX();
                                            float centerY = rectF5.centerY();
                                            rectF5.left = an.V1(centerX, rectF5.left, f31);
                                            rectF5.right = an.V1(centerX, rectF5.right, f31);
                                            rectF5.top = an.V1(centerY, rectF5.top, f31);
                                            rectF5.bottom = an.V1(centerY, rectF5.bottom, f31);
                                            a22Var = lVar.a;
                                            if (a22Var != null) {
                                                a22Var.q(0.0f, rectF.centerY());
                                                lVar.a.invalidate();
                                            }
                                            float f85 = 1.0f - f5;
                                            float f86 = f30;
                                            rectF.set((f24 - an.O(6.0f)) - (an.O(f30) * f85), f25 - (an.O(f30) * f85), wr1.e(f86, f85, an.M(6.0f) + i9), wr1.e(f86, f85, f25 + an.M(12.0f)));
                                            float f87 = rectF.bottom;
                                            float centerX2 = rectF.centerX();
                                            float centerY2 = rectF.centerY();
                                            canvas2.save();
                                            int i12 = i4;
                                            float i13 = Utilities.i(Math.max(chatActivityEnterView2.G7 ? chatActivityEnterView2.L7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f86, 1.0f, 0.0f);
                                            Paint paint6 = lVar.s;
                                            int alpha = paint6.getAlpha();
                                            paint2 = chatActivityEnterView2.J8 ? chatActivityEnterView2.H8 : null;
                                            if (!o3 && f5 >= 1.0f) {
                                                i5 = alpha;
                                                paint3 = paint2;
                                                rectF2 = rectF;
                                                f33 = f86;
                                                f36 = f11;
                                                f37 = f20;
                                                saveLayerAlpha = canvas2.save();
                                                f38 = 1.0f;
                                                f34 = f87;
                                                f35 = centerX2;
                                                f39 = centerY2;
                                            } else if (paint2 != null) {
                                                f33 = f86;
                                                Paint paint7 = lVar.D0;
                                                paint7.set(paint2);
                                                paint7.setAlpha((int) ((alpha / 255.0f) * paint2.getAlpha() * (1.0f - i13)));
                                                paint3 = paint2;
                                                canvas2 = canvas;
                                                rectF2 = rectF;
                                                f37 = f20;
                                                f39 = centerY2;
                                                i5 = alpha;
                                                saveLayerAlpha = canvas2.saveLayer(centerX2 - an.M(24.0f), centerY2 - an.M(24.0f), an.M(24.0f) + centerX2, an.M(24.0f) + centerY2, paint7);
                                                f34 = f87;
                                                f35 = centerX2;
                                                f36 = f11;
                                                f38 = 1.0f;
                                            } else {
                                                paint3 = paint2;
                                                f33 = f86;
                                                f34 = f87;
                                                rectF2 = rectF;
                                                f35 = centerX2;
                                                f36 = f11;
                                                f37 = f20;
                                                f38 = 1.0f;
                                                f39 = centerY2;
                                                i5 = alpha;
                                                canvas2 = canvas;
                                                saveLayerAlpha = canvas2.saveLayerAlpha(centerX2 - an.M(24.0f), centerY2 - an.M(24.0f), centerX2 + an.M(24.0f), centerY2 + an.M(24.0f), (int) ((1.0f - i13) * alpha), 31);
                                            }
                                            Paint paint8 = lVar.w;
                                            paint8.setAlpha(q28.d4);
                                            paint6.setAlpha(q28.d4);
                                            f40 = f38 - f13;
                                            canvas2.translate(0.0f, an.O(f33) * f40);
                                            canvas2.rotate(f59, f35, f39);
                                            interpolation = c93.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                            i6 = Utilities.i(interpolation / f28, f38, 0.0f);
                                            f41 = f5;
                                            interpolation2 = c93.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                            float i14 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                            if (interpolation < f38 || i14 <= 0.0f) {
                                                f42 = interpolation;
                                                f43 = f59;
                                                f44 = interpolation2;
                                                f45 = f13;
                                                f46 = f40;
                                                f47 = 0.0f;
                                            } else {
                                                RectF rectF6 = an.P;
                                                f44 = interpolation2;
                                                rectF6.set(0.0f, 0.0f, an.O(8.0f), an.O(8.0f));
                                                canvas2.save();
                                                float e4 = wr1.e(f33, f40, f76 + f34);
                                                float measuredWidth3 = lVar.getMeasuredWidth();
                                                RectF rectF7 = rectF2;
                                                if (f41 > 0.0f) {
                                                    e4 = Math.min(e4, an.O(0.5f) + rectF7.top);
                                                }
                                                canvas2.clipRect(0.0f, 0.0f, measuredWidth3, e4);
                                                float O5 = an.O(1.75f) * lVar.C0;
                                                float i15 = (i() + 1.0f) / 2.0f;
                                                float f88 = (3.0f - (i15 * 2.0f)) * i15 * i15 * O5;
                                                float f89 = f13;
                                                canvas2.translate(f24 - an.O(4.0f), ((an.O(2.0f) * chatActivityEnterView2.e5) + wr1.e(11.0f, interpolation, (rectF7.top - an.M(6.0f)) - an.V1(an.O(2.0f), an.O(1.5f), f89))) - f88);
                                                if (f59 > 0.0f) {
                                                    canvas2.rotate(f59, an.M(8.0f), an.M(8.0f));
                                                }
                                                paint8.setAlpha((int) (i14 * 255.0f));
                                                f45 = f89;
                                                f46 = f40;
                                                f42 = interpolation;
                                                rectF2 = rectF7;
                                                f43 = f59;
                                                canvas2.drawLine(an.O(8.0f), an.O(4.0f), an.O(8.0f), ((1.0f - interpolation) * an.O(4.0f)) + an.O(6.0f) + f88, paint8);
                                                canvas.drawArc(rectF6, 0.0f, -180.0f, false, paint8);
                                                canvas2 = canvas;
                                                canvas2.drawLine(0.0f, an.O(4.0f), 0.0f, w50.y(an.O(4.0f), chatActivityEnterView2.e5, f46, an.O(4.0f)), paint8);
                                                paint8.setAlpha(q28.d4);
                                                canvas2.restore();
                                                f47 = 0.0f;
                                            }
                                            drawable = i13 > f47 ? chatActivityEnterView2.g1 ? lVar.J : lVar.I : null;
                                            RectF rectF8 = lVar.f0;
                                            Paint paint9 = lVar.e0;
                                            if (o3 || f41 <= 0.0f) {
                                                f48 = f46;
                                                chatActivityEnterView = chatActivityEnterView2;
                                                if (f41 > 0.0f) {
                                                    if (lVar.V0 == null) {
                                                        f49 = 3.0f;
                                                        rectF3 = rectF2;
                                                        canvas2.drawRoundRect(rectF3, an.O(3.0f), an.O(3.0f), paint);
                                                    } else {
                                                        rectF3 = rectF2;
                                                        f49 = 3.0f;
                                                    }
                                                    float O6 = an.O(1.66f) * f44;
                                                    float V14 = an.V1(an.O(f49), an.O(1.5f), f42);
                                                    float O7 = an.O(1.5f) * f44;
                                                    lVar.V.rewind();
                                                    RectF rectF9 = an.P;
                                                    rectF9.set(rectF3);
                                                    rectF9.right = rectF3.centerX() - O6;
                                                    float[] fArr = lVar.W;
                                                    fArr[7] = V14;
                                                    fArr[6] = V14;
                                                    fArr[1] = V14;
                                                    fArr[0] = V14;
                                                    fArr[5] = O7;
                                                    fArr[4] = O7;
                                                    fArr[3] = O7;
                                                    fArr[i12] = O7;
                                                    Path path = lVar.V;
                                                    Path.Direction direction = Path.Direction.CW;
                                                    path.addRoundRect(rectF9, fArr, direction);
                                                    rectF9.set(rectF3);
                                                    rectF9.left = rectF3.centerX() + O6;
                                                    float[] fArr2 = lVar.a0;
                                                    fArr2[5] = V14;
                                                    fArr2[4] = V14;
                                                    fArr2[3] = V14;
                                                    fArr2[i12] = V14;
                                                    fArr2[7] = O7;
                                                    fArr2[6] = O7;
                                                    fArr2[1] = O7;
                                                    fArr2[0] = O7;
                                                    lVar.V.addRoundRect(rectF9, fArr2, direction);
                                                    canvas2.drawPath(lVar.V, paint6);
                                                } else {
                                                    rectF3 = rectF2;
                                                    canvas2.drawRoundRect(rectF3, an.O(3.0f), an.O(3.0f), paint6);
                                                }
                                            } else {
                                                float V15 = an.V1(rectF2.width() / 2.0f, an.O(7.75f), f42);
                                                float V16 = an.V1(an.O(3.0f), an.O(4.0f), f42);
                                                f48 = f46;
                                                paint9.setColor(fr2.f(Math.min(1.0f, f42 * 3.0f), paint6.getColor(), -53931));
                                                chatActivityEnterView = chatActivityEnterView2;
                                                rectF8.set(rectF2.centerX() - V15, rectF2.centerY() - V15, rectF2.centerX() + V15, rectF2.centerY() + V15);
                                                lVar.g0 = V16;
                                                lVar.h0 = true;
                                                rectF3 = rectF2;
                                            }
                                            if (i6 < 1.0f) {
                                                canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), (1.0f - i6) * an.O(2.0f), paint3 != null ? lVar.F0 : paint);
                                            }
                                            int i16 = i5;
                                            paint6.setAlpha(i16);
                                            paint8.setAlpha(i16);
                                            canvas2.restoreToCount(saveLayerAlpha);
                                            if (lVar.h0) {
                                                lVar.h0 = false;
                                                paint9.setAlpha((int) ((1.0f - i13) * 255.0f));
                                                canvas2.save();
                                                canvas2.translate(0.0f, an.O(2.0f) * f48);
                                                canvas2.rotate(f43, f35, f39);
                                                float f90 = lVar.g0;
                                                canvas2.drawRoundRect(rectF8, f90, f90, paint9);
                                                canvas2.restore();
                                            }
                                            if (drawable != null) {
                                                Rect rect = an.Q;
                                                rect.set((int) (rectF3.centerX() - ((drawable.getIntrinsicWidth() / 2) * 0.9285f)), (int) (rectF3.centerY() - ((drawable.getIntrinsicHeight() / 2) * 0.9285f)), (int) (((drawable.getIntrinsicWidth() / 2) * 0.9285f) + rectF3.centerX()), (int) (((drawable.getIntrinsicHeight() / 2) * 0.9285f) + rectF3.centerY()));
                                                drawable.setBounds(rect);
                                                drawable.setAlpha((int) (i13 * 255.0f));
                                                drawable.draw(canvas2);
                                            }
                                            float f91 = f24;
                                            float f92 = f16;
                                            lVar.e(f91, f26, f92, f45, canvas2);
                                            canvas.restore();
                                            canvas.restore();
                                            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
                                            float f93 = f76;
                                            b(f91, f6, f77 * chatActivityEnterView3.Z4 * f78 * chatActivityEnterView3.h5, f93, canvas);
                                            if (o3) {
                                                float f94 = f92 / 2.0f;
                                                f50 = f36;
                                                M3 = (((an.V1(an.O(f29), an.O(40.0f), f50) / 2.0f) + an.V1(an.O(16.0f), an.O(16.0f), f50) + f94) * f27) + an.V1(f12 - an.O(22.0f), (an.O(41.0f) + f12) - f94, f50) + f93;
                                            } else {
                                                f50 = f36;
                                                M3 = (an.M(38.0f) * f27) + an.V1(f15, getMeasuredHeight() - an.M(118.0f), Math.max(chatActivityEnterView3.d5, Math.min(f37, chatActivityEnterView3.h5))) + f93;
                                            }
                                            rectF3.set(f32, M3, f23, M3 + f92);
                                            s12 s12Var = chatActivityEnterView3.R3;
                                            z5 = s12Var == null && (s12Var.D0() || chatActivityEnterView3.d3()) && !chatActivityEnterView3.m0();
                                            chatActivityEnterView3.T = z5;
                                            if (z5) {
                                                if (o3) {
                                                    O2 = an.V1(an.O(16.0f), an.O(16.0f), f50);
                                                    O3 = an.V1(an.O(f29), an.O(40.0f), f50);
                                                } else {
                                                    O2 = an.O(12.0f);
                                                    O3 = an.O(36.0f);
                                                }
                                                float f95 = rectF3.left;
                                                float f96 = rectF3.top;
                                                rectF3.set(f95, (f96 - O3) - O2, rectF3.right, f96 - O2);
                                                ls5 ls5Var = this.b;
                                                if (ls5Var != null && this.L) {
                                                    if (ls5Var != null) {
                                                        ls5 ls5Var2 = this.b;
                                                        if (!(ls5Var2 instanceof a22)) {
                                                            if (ls5Var2.c0) {
                                                                m(ls5Var2, rectF3.centerX(), rectF3.top - an.M(4.0f));
                                                            }
                                                            this.O.set(rectF3);
                                                            canvas.save();
                                                            float f97 = (1.0f - chatActivityEnterView3.d5) * chatActivityEnterView3.Z4 * chatActivityEnterView3.h5 * chatActivityEnterView3.e5;
                                                            canvas.scale(f97, f97, rectF3.centerX(), rectF3.centerY());
                                                            if (!o3) {
                                                                if (this.P == null) {
                                                                    sje sjeVar2 = new sje(this);
                                                                    this.P = sjeVar2;
                                                                    sjeVar2.j(chatActivityEnterView3.M0(fqd.Fl), chatActivityEnterView3.e3());
                                                                    if (getParent() instanceof ViewGroup) {
                                                                        ViewGroup viewGroup = (ViewGroup) getParent();
                                                                        dd ddVar = new dd(this, getContext());
                                                                        this.Q = ddVar;
                                                                        z6 = false;
                                                                        ddVar.setWillNotDraw(false);
                                                                        this.Q.setClickable(false);
                                                                        this.Q.setFocusable(false);
                                                                        this.Q.setImportantForAccessibility(i12);
                                                                        i7 = -1;
                                                                        viewGroup.addView(this.Q, viewGroup.indexOfChild(this) + 1, hyg.c(-1.0f, -1));
                                                                        this.P.b = this.Q;
                                                                        sjeVar = this.P;
                                                                        e3 = chatActivityEnterView3.e3();
                                                                        boolean z11 = an.B(chatActivityEnterView3.M0(fqd.X5)) >= 0.5f ? true : z6;
                                                                        WeakReference weakReference = ChatActivityEnterView.u9;
                                                                        int f98 = fr2.f(ChatActivityEnterView.j3(weakReference != null ? (View) weakReference.get() : null), chatActivityEnterView3.M0(fqd.Fl), !z11 ? i7 : -12566464);
                                                                        if (sjeVar.i() != e3) {
                                                                            if (f97 < 0.01f) {
                                                                                sjeVar.j(f98, e3);
                                                                            } else {
                                                                                sjeVar.l(f98, e3);
                                                                            }
                                                                        }
                                                                        float f99 = sjeVar.F;
                                                                        canvas.save();
                                                                        canvas.scale(f99, f99, rectF3.centerX(), rectF3.centerY());
                                                                        RectF rectF10 = rectF3;
                                                                        c(canvas, rectF10, rectF3.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                                        canvas.restore();
                                                                        sjeVar.c(canvas, rectF10, f98);
                                                                        canvas.restore();
                                                                        f(canvas);
                                                                        l(canvas);
                                                                        return;
                                                                    }
                                                                }
                                                                z6 = false;
                                                                i7 = -1;
                                                                sjeVar = this.P;
                                                                e3 = chatActivityEnterView3.e3();
                                                                if (an.B(chatActivityEnterView3.M0(fqd.X5)) >= 0.5f) {
                                                                }
                                                                WeakReference weakReference2 = ChatActivityEnterView.u9;
                                                                int f982 = fr2.f(ChatActivityEnterView.j3(weakReference2 != null ? (View) weakReference2.get() : null), chatActivityEnterView3.M0(fqd.Fl), !z11 ? i7 : -12566464);
                                                                if (sjeVar.i() != e3) {
                                                                }
                                                                float f992 = sjeVar.F;
                                                                canvas.save();
                                                                canvas.scale(f992, f992, rectF3.centerX(), rectF3.centerY());
                                                                RectF rectF102 = rectF3;
                                                                c(canvas, rectF102, rectF3.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                                canvas.restore();
                                                                sjeVar.c(canvas, rectF102, f982);
                                                                canvas.restore();
                                                                f(canvas);
                                                                l(canvas);
                                                                return;
                                                            }
                                                            RectF rectF11 = rectF3;
                                                            if (this.T0) {
                                                                c(canvas, rectF11, rectF11.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                            } else {
                                                                eo0 eo0Var4 = this.V0;
                                                                if (eo0Var4 != null) {
                                                                    eo0Var4.setBounds((int) (rectF11.left - an.O(3.0f)), (int) (rectF11.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF11.right), (int) (an.O(3.0f) + rectF11.bottom));
                                                                    this.V0.draw(canvas);
                                                                } else {
                                                                    chatActivityEnterView3.M4.setBounds((int) (rectF11.left - an.O(3.0f)), (int) (rectF11.top - an.O(3.0f)), (int) (an.O(3.0f) + rectF11.right), (int) (an.O(3.0f) + rectF11.bottom));
                                                                    chatActivityEnterView3.M4.draw(canvas);
                                                                    canvas.drawRoundRect(rectF11, an.O(18.0f), an.O(18.0f), paint);
                                                                }
                                                            }
                                                            this.H.setBounds((int) rectF11.left, (int) rectF11.top, (int) rectF11.right, (int) rectF11.bottom);
                                                            this.H.draw(canvas);
                                                            canvas.restore();
                                                        }
                                                    }
                                                }
                                                ls5 ls5Var3 = this.b;
                                                if (ls5Var3 != null) {
                                                    ls5Var3.q(0.0f, rectF3.centerY());
                                                    this.b.invalidate();
                                                }
                                                this.O.set(rectF3);
                                                canvas.save();
                                                float f972 = (1.0f - chatActivityEnterView3.d5) * chatActivityEnterView3.Z4 * chatActivityEnterView3.h5 * chatActivityEnterView3.e5;
                                                canvas.scale(f972, f972, rectF3.centerX(), rectF3.centerY());
                                                if (!o3) {
                                                }
                                            }
                                            f(canvas);
                                            l(canvas);
                                            return;
                                        }
                                    }
                                    z2 = false;
                                    chatActivityEnterView2.j5 = false;
                                    z3 = chatActivityEnterView2.j5;
                                    if (!z3) {
                                    }
                                    i3 = Utilities.i(cz6.c(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                    chatActivityEnterView2.i5 = i3;
                                    chatActivityEnterView2.h5 = uwb.B(i3, 2.0f, 3.0f, i3 * i3);
                                    if (i3 > 0.0f) {
                                        invalidate();
                                    }
                                    float O42 = an.O(72.0f);
                                    float f732 = O42 * f71;
                                    if (o3) {
                                    }
                                    float f742 = f732 + O;
                                    float f752 = chatActivityEnterView2.h5;
                                    float z102 = jl4.z(f22, f752, O42, f742);
                                    if (z102 > O42) {
                                    }
                                    float f772 = f22 - e2;
                                    float f782 = f22 - f21;
                                    float f792 = f752 * chatActivityEnterView2.Z4 * f772 * f782;
                                    float f802 = i9;
                                    float f812 = f64 + f76;
                                    canvas.scale(f792, f792, f802, f812);
                                    if (o3) {
                                    }
                                    float f822 = f802 - V13;
                                    float f832 = f15 + f76;
                                    float f842 = f802 + V13;
                                    rectF4.set(f822, f832, f842, f832 + f16);
                                    z4 = this.T0;
                                    Paint paint52 = this.r;
                                    if (z4) {
                                    }
                                    chatActivityEnterView2.J4.set(rectF);
                                    RectF rectF52 = chatActivityEnterView2.J4;
                                    float centerX3 = rectF52.centerX();
                                    float centerY3 = rectF52.centerY();
                                    rectF52.left = an.V1(centerX3, rectF52.left, f31);
                                    rectF52.right = an.V1(centerX3, rectF52.right, f31);
                                    rectF52.top = an.V1(centerY3, rectF52.top, f31);
                                    rectF52.bottom = an.V1(centerY3, rectF52.bottom, f31);
                                    a22Var = lVar.a;
                                    if (a22Var != null) {
                                    }
                                    float f852 = 1.0f - f5;
                                    float f862 = f30;
                                    rectF.set((f24 - an.O(6.0f)) - (an.O(f30) * f852), f25 - (an.O(f30) * f852), wr1.e(f862, f852, an.M(6.0f) + i9), wr1.e(f862, f852, f25 + an.M(12.0f)));
                                    float f872 = rectF.bottom;
                                    float centerX22 = rectF.centerX();
                                    float centerY22 = rectF.centerY();
                                    canvas2.save();
                                    int i122 = i4;
                                    float i132 = Utilities.i(Math.max(chatActivityEnterView2.G7 ? chatActivityEnterView2.L7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f862, 1.0f, 0.0f);
                                    Paint paint62 = lVar.s;
                                    int alpha2 = paint62.getAlpha();
                                    if (chatActivityEnterView2.J8) {
                                    }
                                    if (!o3) {
                                    }
                                    if (paint2 != null) {
                                    }
                                    Paint paint82 = lVar.w;
                                    paint82.setAlpha(q28.d4);
                                    paint62.setAlpha(q28.d4);
                                    f40 = f38 - f13;
                                    canvas2.translate(0.0f, an.O(f33) * f40);
                                    canvas2.rotate(f59, f35, f39);
                                    interpolation = c93.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                    i6 = Utilities.i(interpolation / f28, f38, 0.0f);
                                    f41 = f5;
                                    interpolation2 = c93.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                    float i142 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                    if (interpolation < f38) {
                                    }
                                    f42 = interpolation;
                                    f43 = f59;
                                    f44 = interpolation2;
                                    f45 = f13;
                                    f46 = f40;
                                    f47 = 0.0f;
                                    if (i132 > f47) {
                                    }
                                    RectF rectF82 = lVar.f0;
                                    Paint paint92 = lVar.e0;
                                    if (o3) {
                                    }
                                    f48 = f46;
                                    chatActivityEnterView = chatActivityEnterView2;
                                    if (f41 > 0.0f) {
                                    }
                                    if (i6 < 1.0f) {
                                    }
                                    int i162 = i5;
                                    paint62.setAlpha(i162);
                                    paint82.setAlpha(i162);
                                    canvas2.restoreToCount(saveLayerAlpha);
                                    if (lVar.h0) {
                                    }
                                    if (drawable != null) {
                                    }
                                    float f912 = f24;
                                    float f922 = f16;
                                    lVar.e(f912, f26, f922, f45, canvas2);
                                    canvas.restore();
                                    canvas.restore();
                                    ChatActivityEnterView chatActivityEnterView32 = chatActivityEnterView;
                                    float f932 = f76;
                                    b(f912, f6, f772 * chatActivityEnterView32.Z4 * f782 * chatActivityEnterView32.h5, f932, canvas);
                                    if (o3) {
                                    }
                                    rectF3.set(f32, M3, f23, M3 + f922);
                                    s12 s12Var2 = chatActivityEnterView32.R3;
                                    if (s12Var2 == null) {
                                    }
                                    chatActivityEnterView32.T = z5;
                                    if (z5) {
                                    }
                                    f(canvas);
                                    l(canvas);
                                    return;
                                }
                                f15 = f8;
                                f16 = f7;
                                float e22 = this.b0.e(!chatActivityEnterView2.g1 && chatActivityEnterView2.a2 >= 59000);
                                f17 = chatActivityEnterView2.g5;
                                if (f17 != 0.0f) {
                                }
                                f18 = chatActivityEnterView2.d5;
                                if (f18 == 0.0f) {
                                }
                                if (chatActivityEnterView2.o1) {
                                }
                                canvas.save();
                                float measuredWidth22 = getMeasuredWidth();
                                int measuredHeight22 = getMeasuredHeight() - chatActivityEnterView2.r2.getMeasuredHeight();
                                if (chatActivityEnterView2.M1) {
                                }
                                f21 = f19;
                                i2 = 0;
                                canvas.clipRect(0.0f, 0.0f, measuredWidth22, (measuredHeight22 + i2) - chatActivityEnterView2.l9);
                                float f702 = 1.0f - chatActivityEnterView2.Z4;
                                if (f702 == 0.0f) {
                                }
                                long uptimeMillis2 = SystemClock.uptimeMillis();
                                if (chatActivityEnterView2.k5 != 0) {
                                }
                                chatActivityEnterView2.k5 = uptimeMillis2;
                                if (!chatActivityEnterView2.l5) {
                                }
                                z2 = false;
                                chatActivityEnterView2.j5 = false;
                                z3 = chatActivityEnterView2.j5;
                                if (!z3) {
                                }
                                i3 = Utilities.i(cz6.c(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                chatActivityEnterView2.i5 = i3;
                                chatActivityEnterView2.h5 = uwb.B(i3, 2.0f, 3.0f, i3 * i3);
                                if (i3 > 0.0f) {
                                }
                                float O422 = an.O(72.0f);
                                float f7322 = O422 * f71;
                                if (o3) {
                                }
                                float f7422 = f7322 + O;
                                float f7522 = chatActivityEnterView2.h5;
                                float z1022 = jl4.z(f22, f7522, O422, f7422);
                                if (z1022 > O422) {
                                }
                                float f7722 = f22 - e22;
                                float f7822 = f22 - f21;
                                float f7922 = f7522 * chatActivityEnterView2.Z4 * f7722 * f7822;
                                float f8022 = i9;
                                float f8122 = f64 + f76;
                                canvas.scale(f7922, f7922, f8022, f8122);
                                if (o3) {
                                }
                                float f8222 = f8022 - V13;
                                float f8322 = f15 + f76;
                                float f8422 = f8022 + V13;
                                rectF4.set(f8222, f8322, f8422, f8322 + f16);
                                z4 = this.T0;
                                Paint paint522 = this.r;
                                if (z4) {
                                }
                                chatActivityEnterView2.J4.set(rectF);
                                RectF rectF522 = chatActivityEnterView2.J4;
                                float centerX32 = rectF522.centerX();
                                float centerY32 = rectF522.centerY();
                                rectF522.left = an.V1(centerX32, rectF522.left, f31);
                                rectF522.right = an.V1(centerX32, rectF522.right, f31);
                                rectF522.top = an.V1(centerY32, rectF522.top, f31);
                                rectF522.bottom = an.V1(centerY32, rectF522.bottom, f31);
                                a22Var = lVar.a;
                                if (a22Var != null) {
                                }
                                float f8522 = 1.0f - f5;
                                float f8622 = f30;
                                rectF.set((f24 - an.O(6.0f)) - (an.O(f30) * f8522), f25 - (an.O(f30) * f8522), wr1.e(f8622, f8522, an.M(6.0f) + i9), wr1.e(f8622, f8522, f25 + an.M(12.0f)));
                                float f8722 = rectF.bottom;
                                float centerX222 = rectF.centerX();
                                float centerY222 = rectF.centerY();
                                canvas2.save();
                                int i1222 = i4;
                                float i1322 = Utilities.i(Math.max(chatActivityEnterView2.G7 ? chatActivityEnterView2.L7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f8622, 1.0f, 0.0f);
                                Paint paint622 = lVar.s;
                                int alpha22 = paint622.getAlpha();
                                if (chatActivityEnterView2.J8) {
                                }
                                if (!o3) {
                                }
                                if (paint2 != null) {
                                }
                                Paint paint822 = lVar.w;
                                paint822.setAlpha(q28.d4);
                                paint622.setAlpha(q28.d4);
                                f40 = f38 - f13;
                                canvas2.translate(0.0f, an.O(f33) * f40);
                                canvas2.rotate(f59, f35, f39);
                                interpolation = c93.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                i6 = Utilities.i(interpolation / f28, f38, 0.0f);
                                f41 = f5;
                                interpolation2 = c93.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                float i1422 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                if (interpolation < f38) {
                                }
                                f42 = interpolation;
                                f43 = f59;
                                f44 = interpolation2;
                                f45 = f13;
                                f46 = f40;
                                f47 = 0.0f;
                                if (i1322 > f47) {
                                }
                                RectF rectF822 = lVar.f0;
                                Paint paint922 = lVar.e0;
                                if (o3) {
                                }
                                f48 = f46;
                                chatActivityEnterView = chatActivityEnterView2;
                                if (f41 > 0.0f) {
                                }
                                if (i6 < 1.0f) {
                                }
                                int i1622 = i5;
                                paint622.setAlpha(i1622);
                                paint822.setAlpha(i1622);
                                canvas2.restoreToCount(saveLayerAlpha);
                                if (lVar.h0) {
                                }
                                if (drawable != null) {
                                }
                                float f9122 = f24;
                                float f9222 = f16;
                                lVar.e(f9122, f26, f9222, f45, canvas2);
                                canvas.restore();
                                canvas.restore();
                                ChatActivityEnterView chatActivityEnterView322 = chatActivityEnterView;
                                float f9322 = f76;
                                b(f9122, f6, f7722 * chatActivityEnterView322.Z4 * f7822 * chatActivityEnterView322.h5, f9322, canvas);
                                if (o3) {
                                }
                                rectF3.set(f32, M3, f23, M3 + f9222);
                                s12 s12Var22 = chatActivityEnterView322.R3;
                                if (s12Var22 == null) {
                                }
                                chatActivityEnterView322.T = z5;
                                if (z5) {
                                }
                                f(canvas);
                                l(canvas);
                                return;
                            }
                        } else {
                            f13 = M5;
                        }
                        f14 = 0.0f;
                    }
                }
                f6 = measuredHeight;
                float f100 = e;
                f7 = M;
                f8 = M2;
                f9 = f100;
                f10 = 0.0f;
                f11 = 0.0f;
                f12 = 0.0f;
                int i92 = i8;
                z = chatActivityEnterView2.V4;
                float f642 = f9;
                RectF rectF42 = this.N;
                if (z) {
                }
                f14 = 0.0f;
            }
        } else {
            f3 = 5.0f;
        }
        i = 0;
        int i82 = measuredWidth - i;
        float measuredHeight3 = getMeasuredHeight() - an.M(194.0f);
        if (chatActivityEnterView2.m5) {
        }
        float f592 = f4;
        o3 = chatActivityEnterView2.o3();
        this.e1 = !o3 && an.B(chatActivityEnterView2.M0(fqd.X5)) >= 0.5f;
        this.f1 = !o3 && chatActivityEnterView2.m5;
        if (o3) {
        }
        f6 = measuredHeight3;
        float f1002 = e;
        f7 = M;
        f8 = M2;
        f9 = f1002;
        f10 = 0.0f;
        f11 = 0.0f;
        f12 = 0.0f;
        int i922 = i82;
        z = chatActivityEnterView2.V4;
        float f6422 = f9;
        RectF rectF422 = this.N;
        if (z) {
        }
        f14 = 0.0f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(250.0f);
        if (this.M != size) {
            this.M = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, an.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            this.f = staticLayout;
            int lineCount = staticLayout.getLineCount();
            this.h = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                float lineWidth = this.f.getLineWidth(i3);
                if (lineWidth > this.h) {
                    this.h = lineWidth;
                }
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return super.onSetAlpha(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ChatActivityEnterView chatActivityEnterView = this.n1;
        qx1 qx1Var = chatActivityEnterView.H3;
        RectF rectF = chatActivityEnterView.J4;
        final byte b = 1;
        if (chatActivityEnterView.M1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int j = j(x, y);
                this.P0 = j;
                if (j >= 0) {
                    invalidate();
                    return true;
                }
            } else if (this.P0 >= 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 3) {
                        this.P0 = -1;
                        invalidate();
                        return true;
                    }
                }
                if (j(x, y) >= 0) {
                    chatActivityEnterView.i2(!chatActivityEnterView.W1, true);
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.P0 = -1;
                invalidate();
                return true;
            }
        }
        int action = motionEvent.getAction();
        RectF rectF2 = this.O;
        final byte b2 = 0;
        if (action == 0) {
            if (chatActivityEnterView.m5) {
                RectF rectF3 = an.P;
                rectF3.set(rectF);
                rectF3.inset(-an.M(10.0f), -an.M(10.0f));
                this.m1 = !rectF.isEmpty() && rectF3.contains((float) x, (float) y);
            }
            if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f) {
                RectF rectF4 = an.P;
                rectF4.set(rectF2);
                if (chatActivityEnterView.o3()) {
                    rectF4.inset(-an.M(4.0f), -an.M(4.0f));
                }
                boolean contains = rectF4.contains(x, y);
                this.l1 = contains;
                if (contains && this.P != null && chatActivityEnterView.o3()) {
                    sje sjeVar = this.P;
                    if (!sjeVar.H) {
                        sjeVar.H = true;
                        sjeVar.a.invalidate();
                        dd ddVar = sjeVar.b;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF5 = an.P;
            rectF5.set(rectF);
            rectF5.inset(-an.M(10.0f), -an.M(10.0f));
            if (this.m1 && rectF5.contains(x, y)) {
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    this.l1 = false;
                    this.m1 = false;
                    if (chatActivityEnterView.x3) {
                        if (chatActivityEnterView.T6) {
                            chatActivityEnterView.s0(false, true);
                            chatActivityEnterView.F0().M(true);
                        } else {
                            o02 o02Var = chatActivityEnterView.I0;
                            if (o02Var == null || o02Var.length() == 0) {
                                chatActivityEnterView.q0();
                                return true;
                            }
                            chatActivityEnterView.s0(true, true);
                            mt3 mt3Var = chatActivityEnterView.m1;
                            if (mt3Var != null && mt3Var.s0 && mt3Var.r == 1) {
                                mt3Var.w();
                            }
                        }
                        try {
                            chatActivityEnterView.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                }
                if (chatActivityEnterView.g1) {
                    ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
                    if (slideTextView != null) {
                        slideTextView.setEnabled(false);
                    }
                    if (!chatActivityEnterView.o3() || chatActivityEnterView.H7) {
                        chatActivityEnterView.R3.B0();
                    } else {
                        chatActivityEnterView.T2(true);
                        Choreographer.getInstance().postFrameCallback(new w12(this, (byte) 0));
                    }
                } else {
                    Runnable runnable = new Runnable(this) { // from class: t12
                        public final /* synthetic */ l b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            l lVar = this.b;
                            switch (b3) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.e3() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.c1() || (chatActivityEnterView2.G7 && chatActivityEnterView2.H7)) {
                                            lVar.k();
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        wp7.g1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.l0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    a22 a22Var = this.a;
                    if (a22Var != null && a22Var.c0) {
                        h();
                    }
                    if (chatActivityEnterView.M1) {
                        chatActivityEnterView.i2(false, false);
                        an.r(chatActivityEnterView.Z1);
                        chatActivityEnterView.b2(true);
                    }
                    km9 km9Var = chatActivityEnterView.l1;
                    if (km9Var != null) {
                        km9Var.setPlaying(false);
                    }
                    if (!MediaController.x().J() || (chatActivityEnterView.l1.getAudioLeft() <= 0.01f && chatActivityEnterView.l1.getAudioRight() >= 0.99f)) {
                        runnable.run();
                    } else {
                        u02 u02Var = new u02(this, runnable, (byte) 4);
                        if (wp7.g1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, getContext());
                            String M0 = oo6.M0(2131745912, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = oo6.M0(2131745913, null);
                            alertDialog$Builder.j(oo6.M0(2131747396, null), new te1((Object) u02Var, (byte) 16));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                        } else {
                            u02Var.run();
                        }
                    }
                }
                this.l1 = false;
                this.m1 = false;
                return true;
            }
            boolean z = this.l1;
            long j2 = 0;
            le1 le1Var = this.H;
            if (z && rectF2.contains(x, y) && chatActivityEnterView.o3()) {
                sje sjeVar2 = this.P;
                if (sjeVar2 != null && sjeVar2.H) {
                    sjeVar2.H = false;
                    sjeVar2.a.invalidate();
                    dd ddVar2 = sjeVar2.b;
                    if (ddVar2 != null) {
                        ddVar2.invalidate();
                    }
                }
                if (chatActivityEnterView.d3()) {
                    chatActivityEnterView.w7 = !chatActivityEnterView.w7;
                } else {
                    boolean z2 = !chatActivityEnterView.S;
                    chatActivityEnterView.S = z2;
                    le1Var.f(1, z2, false);
                    c57 e0 = c57.e0(chatActivityEnterView.U);
                    long j3 = chatActivityEnterView.I3;
                    if (qx1Var != null && qx1Var.B4) {
                        j2 = qx1Var.c();
                    }
                    e0.i2(j3, j2, chatActivityEnterView.S);
                }
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                h();
                SharedPreferences g1 = wp7.g1();
                int i = (!chatActivityEnterView.e3() || g1.getInt("vmonceonhint", 0) >= 1) ? 0 : 1;
                g1.edit().putInt("voiceoncehint", Math.max(3, g1.getInt("voiceoncehint", 0))).putInt("vmonceonhint", g1.getInt("vmonceonhint", 0) + i).apply();
                if (i != 0) {
                    an.i3(new Runnable(this) { // from class: t12
                        public final /* synthetic */ l b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            l lVar = this.b;
                            switch (b3) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.e3() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.c1() || (chatActivityEnterView2.G7 && chatActivityEnterView2.H7)) {
                                            lVar.k();
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        wp7.g1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.l0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, 300L);
                }
                invalidate();
                this.l1 = false;
                this.m1 = false;
                return true;
            }
            if (this.l1 && rectF2.contains(x, y)) {
                boolean z3 = !chatActivityEnterView.S;
                chatActivityEnterView.S = z3;
                le1Var.f(1, z3, true);
                c57 e02 = c57.e0(chatActivityEnterView.U);
                long j4 = chatActivityEnterView.I3;
                if (qx1Var != null && qx1Var.B4) {
                    j2 = qx1Var.c();
                }
                e02.i2(j4, j2, chatActivityEnterView.S);
                if (chatActivityEnterView.S) {
                    k();
                } else {
                    h();
                }
                invalidate();
                this.l1 = false;
                this.m1 = false;
                return true;
            }
            this.l1 = false;
            this.m1 = false;
            sje sjeVar3 = this.P;
            if (sjeVar3 != null && sjeVar3.H) {
                sjeVar3.H = false;
                sjeVar3.a.invalidate();
                dd ddVar3 = sjeVar3.b;
                if (ddVar3 != null) {
                    ddVar3.invalidate();
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.l1 = false;
            this.m1 = false;
            sje sjeVar4 = this.P;
            if (sjeVar4 != null && sjeVar4.H) {
                sjeVar4.H = false;
                sjeVar4.a.invalidate();
                dd ddVar4 = sjeVar4.b;
                if (ddVar4 != null) {
                    ddVar4.invalidate();
                }
            }
        }
        return this.m1 || this.l1;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setBlurredBackgroundFactory(go0 go0Var) {
        this.T0 = true;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        chatActivityEnterView.N1 = go0Var;
        xn0 xn0Var = this.S0;
        if (xn0Var == null) {
            xn0Var = new xn0(fqd.Le, chatActivityEnterView.N4);
            this.S0 = xn0Var;
        }
        eo0 c = go0Var.c(this, xn0Var, false);
        this.U0 = c;
        c.s(an.M(18.0f));
        this.U0.r(an.M(3.0f));
        eo0 c2 = go0Var.c(this, this.S0, false);
        this.V0 = c2;
        c2.s(an.M(18.0f));
        this.V0.r(an.M(3.0f));
        eo0 c3 = go0Var.c(this, this.S0, false);
        this.H0 = c3;
        c3.s(an.M(18.0f));
        this.H0.r(an.M(3.0f));
        eo0 c4 = go0Var.c(this, this.S0, false);
        this.j0 = c4;
        c4.s(an.M(18.0f));
        eo0 eo0Var = this.j0;
        eo0Var.a0 = 0.0f;
        eo0Var.r(an.M(3.0f));
        this.W0 = false;
        updateColors();
    }

    @Override // ypd
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        le1 le1Var = this.H;
        if (le1Var == null || (textPaint = this.n) == null || (drawable = this.I) == null || (drawable2 = this.J) == null) {
            return;
        }
        xn0 xn0Var = this.S0;
        if (xn0Var != null) {
            xn0Var.d();
        }
        eo0 eo0Var = this.U0;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.V0;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.H0;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        eo0 eo0Var4 = this.j0;
        if (eo0Var4 != null) {
            eo0Var4.updateColors();
        }
        int i2 = this.T0 ? fqd.Fl : fqd.Ke;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        le1Var.g(chatActivityEnterView.M0(i2), chatActivityEnterView.M0(fqd.Of), -1);
        textPaint.setColor(chatActivityEnterView.M0(fqd.ag));
        ShapeDrawable shapeDrawable = this.c;
        if (shapeDrawable != null) {
            i = fqd.bg;
            fqd.B1(chatActivityEnterView.M0(i), shapeDrawable);
        } else {
            int M = an.M(5.0f);
            i = fqd.bg;
            this.c = fqd.Z(M, chatActivityEnterView.M0(i));
        }
        int M0 = chatActivityEnterView.M0(i);
        Drawable drawable3 = this.d;
        if (drawable3 != null && M0 != this.i1) {
            this.i1 = M0;
            drawable3.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
        }
        this.r.setColor(chatActivityEnterView.M0(fqd.Le));
        this.s.setColor(chatActivityEnterView.M0(this.T0 ? fqd.Fl : fqd.Ke));
        this.w.setColor(chatActivityEnterView.M0(this.T0 ? fqd.Fl : fqd.Ke));
        int M02 = chatActivityEnterView.M0(this.T0 ? fqd.Fl : fqd.Ke);
        if (this.k1 && M02 == this.j1) {
            return;
        }
        this.k1 = true;
        this.j1 = M02;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(M02, mode));
        drawable2.setColorFilter(new PorterDuffColorFilter(M02, mode));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.H || super.verifyDrawable(drawable);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
