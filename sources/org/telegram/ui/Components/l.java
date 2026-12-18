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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l extends FrameLayout implements c6c {
    private final Path A0;
    public final Matrix B0;
    public float C0;
    public final Paint D0;
    public final Paint E0;
    public final Paint F0;
    public final RectF G0;
    public final td1 H;
    public hn0 H0;
    public final Drawable I;
    public final RectF I0;
    public final Drawable J;
    public final Paint J0;
    public final k K;
    private final Path K0;
    public boolean L;
    private final Path L0;
    public int M;
    public final hn M0;
    public final RectF N;
    public final hn N0;
    public final RectF O;
    public final hn O0;
    public rzc P;
    public int P0;
    public dt1 Q;
    public final int[] Q0;
    public final int[] R;
    public final int[] R0;
    public final int[] S;
    public an0 S0;
    public final int[] T;
    public boolean T0;
    public long U;
    public hn0 U0;
    private final Path V;
    public hn0 V0;
    public final float[] W;
    public boolean W0;
    public int X0;
    public final Paint Y0;
    public final Paint Z0;
    public l12 a;
    public final float[] a0;
    public final Paint a1;
    public pr5 b;
    public final hn b0;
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
    public final hn0[] g1;
    public float h;
    public boolean h0;
    public final pvf h1;
    public final RectF i0;
    public int i1;
    public hn0 j0;
    public int j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public boolean l1;
    public final Paint m0;
    public boolean m1;
    public final TextPaint n;
    public final hn n0;
    public final /* synthetic */ ChatActivityEnterView n1;
    public final hn o0;
    public final hn p0;
    public final hn q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    private final Path s0;
    private final Path t0;
    private final Path u0;
    public final Paint v0;
    public final Paint w;
    public final hn w0;
    Path x;
    public final hn x0;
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
        i83 i83Var = i83.h;
        this.b0 = new hn(this, 0L, 350L, i83Var);
        this.c0 = new int[2];
        this.d0 = new int[2];
        this.e0 = new Paint(1);
        this.f0 = new RectF();
        this.i0 = new RectF();
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new hn(this, 0L, 320L, i83Var);
        this.o0 = new hn(this, 0L, 260L, i83.k);
        this.p0 = new hn(this, 0L, 60L, i83Var);
        this.q0 = new hn(this, 0L, 180L, i83Var);
        this.s0 = new Path();
        this.t0 = new Path();
        this.u0 = new Path();
        this.v0 = new Paint(1);
        this.w0 = new hn(this, 0L, 220L, i83Var);
        this.x0 = new hn(this, 0L, 220L, i83Var);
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
        this.M0 = new hn(this, 0L, 380L, i83Var);
        this.N0 = new hn(this, 0L, 300L, i83Var);
        this.O0 = new hn(this, 0L, 180L, i83Var);
        this.P0 = -1;
        this.Q0 = new int[2];
        this.R0 = new int[2];
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        this.a1 = new Paint(1);
        this.b1 = new Path();
        this.c1 = new Matrix();
        this.d1 = new RectF();
        this.g1 = new hn0[3];
        this.h1 = new pvf((byte) 15);
        k kVar = new k(this, this);
        this.K = kVar;
        c2d.l(this, kVar);
        td1 td1Var = new td1(5);
        this.H = td1Var;
        td1Var.setCallback(this);
        td1Var.p = true;
        td1Var.f(1, chatActivityEnterView.S, false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.O(1.7f));
        Drawable drawable = getResources().getDrawable(R.drawable.lock_round_shadow);
        chatActivityEnterView.M4 = drawable;
        m7c.x(this, drawable, j6c.Me, chatActivityEnterView.N4, PorterDuff.Mode.MULTIPLY);
        this.c = j6c.Y(cm.M(5.0f), chatActivityEnterView.L0(j6c.bg));
        textPaint.setTextSize(cm.M(14.0f));
        this.d = context.getDrawable(R.drawable.tooltip_arrow);
        this.e = on6.M0(2131744910, "SlideUpToLock");
        float M = cm.M(3.0f);
        float M2 = cm.M(3.0f);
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
        fr1.r(paint, style, 1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int i = j6c.X5;
        float f2 = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        paint.setColor(cm.B(chatActivityEnterView.L0(i)) < 0.5f ? this.s.getColor() : chatActivityEnterView.L0(j6c.Yf));
        paint.setAlpha((int) (Color.alpha(r4) * f));
    }

    public final void a() {
        if (this.s0.isEmpty()) {
            float O = cm.O(0.3f);
            float O2 = cm.O(3.9f) + O;
            float f = -cm.O(6.2f);
            float O3 = cm.O(6.2f);
            float O4 = cm.O(4.6f);
            Path path = this.s0;
            path.moveTo(O2 - O4, O3);
            path.lineTo(O2, f);
            path.lineTo(O2 + O4, O3);
            float f2 = O4 * 0.6f;
            path.moveTo(O2 - f2, cm.O(2.1f));
            path.lineTo(O2 + f2, cm.O(2.1f));
            float f3 = -cm.O(0.6f);
            float O5 = O - cm.O(2.6f);
            Path path2 = this.t0;
            path2.moveTo(O - cm.O(9.2f), f3);
            path2.lineTo(O5, f3);
            path2.moveTo(O5 - cm.O(3.2f), f3 - cm.O(4.0f));
            path2.lineTo(O5, f3);
            path2.lineTo(O5 - cm.O(3.2f), cm.O(4.0f) + f3);
            this.u0.moveTo(-cm.O(5.0f), cm.O(4.0f));
            this.u0.lineTo(0.0f, 0.0f);
            this.u0.lineTo(cm.O(5.0f), cm.O(4.0f));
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
        int C1;
        ChatActivityEnterView chatActivityEnterView;
        int i3;
        int i4;
        boolean z2;
        float i5;
        float f18 = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView2 = this.n1;
        float max = Math.max(0.0f, f3) * this.n0.d(chatActivityEnterView2.t0() && !chatActivityEnterView2.l5 && chatActivityEnterView2.g5 == 0.0f && chatActivityEnterView2.x3 && !chatActivityEnterView2.m5);
        RectF rectF2 = this.i0;
        if (max <= 0.01f) {
            rectF2.setEmpty();
            return;
        }
        a();
        hn hnVar = this.o0;
        hnVar.getClass();
        float max2 = Math.max(hnVar.e(false, 0.0f), this.q0.d(this.r0));
        float max3 = Math.max(this.p0.e(false, chatActivityEnterView2.z1), this.r0 ? 1.0f : 0.0f);
        float M = cm.M(36.0f);
        float f19 = M / 2.0f;
        float U1 = cm.U1(cm.M(64.0f), M, max3);
        float M2 = cm.M(79.0f);
        float M3 = ((cm.M(64.0f) - U1) / 2.0f) * 0.70710677f;
        float round = Math.round(f - M2) - M3;
        float round2 = Math.round(((f2 + cm.M(170.0f)) - M2) + f4) - M3;
        float f20 = U1 / 2.0f;
        float f21 = round2 - f20;
        float f22 = round2 + f20;
        rectF2.set(round - f20, f21, round + f20, f22);
        float max4 = ((Math.max(0.0f, max2) * 0.08f) + (0.04f * max3) + 1.0f) * ((0.4f * max) + 0.6f);
        canvas.save();
        float M4 = f2 + cm.M(170.0f) + f4;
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
            i = canvas2.saveLayerAlpha(round - U1, round2 - U1, cm.M(30.0f) + f, cm.M(30.0f) + M4, (int) (max * 255.0f));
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
        canvas2.scale(f11, f11, cm.U1(f9, f, f12), cm.U1(f10, f5, f12));
        int L0 = chatActivityEnterView2.L0(j6c.Je);
        if (max2 > f7) {
            float f23 = U1 * 0.95f;
            RadialGradient radialGradient = new RadialGradient(f9, f10, f23, new int[]{j6c.p1(0.5f, L0), j6c.p1(0.16f, L0), 0}, new float[]{0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.l0;
            paint.setShader(radialGradient);
            paint.setAlpha((int) (Math.min(1.0f, max2) * 255.0f));
            canvas2.drawCircle(f9, f10, f23, paint);
        }
        boolean z3 = cm.B(chatActivityEnterView2.L0(j6c.X5)) < 0.5f;
        RectF rectF3 = cm.P;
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
            C1 = this.X0;
        } else {
            an0 an0Var = this.S0;
            C1 = an0Var != null ? an0Var.C1() : 0;
        }
        if (this.T0 || Color.alpha(C1) <= 0) {
            chatActivityEnterView = chatActivityEnterView2;
            i3 = L0;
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
            i3 = L0;
            paint2.setShadowLayer(cm.O(1.0f), 0.0f, cm.O(0.33333334f), C1);
            canvas3.drawPath(this.A0, paint2);
        }
        canvas3.save();
        canvas3.rotate(-45.0f, f14, f13);
        rectF.set(f24, f16, f15, f22);
        if (!this.T0) {
            hn0 hn0Var = this.j0;
            if (hn0Var != null) {
                hn0Var.setBounds((int) (rectF.left - cm.O(3.0f)), (int) (rectF.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF.right), (int) (cm.O(3.0f) + rectF.bottom));
                this.j0.setAlpha(v18.d4);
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
        fr1.r(paint4, style, 0.66f);
        paint4.setColor(z ? 654311423 : 436207616);
        paint4.setAlpha((int) ((1.0f - i6) * Color.alpha(paint4.getColor())));
        rectF.inset(cm.O(0.33f), cm.O(0.33f));
        canvas3.drawRoundRect(rectF, f17, f17, paint4);
        canvas3.restore();
        float f28 = f20 - f17;
        Paint paint5 = this.m0;
        fr1.r(paint5, style, 1.9f);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(lq2.f(i6, this.s.getColor(), -1));
        canvas3.save();
        canvas3.translate(((f28 - cm.O(2.0f)) * (-0.70710677f)) + f14, ((f28 - cm.O(2.0f)) * (-0.70710677f)) + f13);
        canvas3.drawPath(this.s0, paint5);
        hn hnVar2 = this.x0;
        float f29 = f8 * 1.4f;
        float O = cm.O(1.5f) * (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * hnVar2.c;
        float i7 = (i() + 1.0f) / 2.0f;
        canvas3.translate((3.0f - (i7 * 2.0f)) * i7 * i7 * O, 0.0f);
        paint5.setStrokeWidth(cm.O(1.6f));
        canvas3.drawPath(this.t0, paint5);
        paint5.setStrokeWidth(cm.O(1.9f));
        canvas3.restore();
        if (!this.r0) {
            ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView;
            if (chatActivityEnterView3.x3 && !chatActivityEnterView3.m5) {
                z2 = true;
                i5 = (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * hnVar2.d(z2);
                if (i5 > f7) {
                    setupHintPaint(i5);
                    float i8 = (i() * cm.O(2.5f)) + (-(f28 - cm.O(3.0f)));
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
        i5 = (1.0f - Utilities.i(f29, 1.0f, 0.0f)) * hnVar2.d(z2);
        if (i5 > f7) {
        }
        if (i4 >= 0) {
        }
        canvas3.restore();
        invalidate();
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, hn0 hn0Var) {
        float f5;
        int i;
        int i2;
        int i3;
        int i4;
        hn0 hn0Var2;
        byte b;
        int i5 = j6c.X5;
        float f6 = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        boolean z = cm.B(chatActivityEnterView.L0(i5)) < 0.5f;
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
            s8d s8dVar = chatActivityEnterView.u1;
            if (s8dVar == null || (!((b = s8dVar.c) == 2 || b == 3) || s8dVar.Q)) {
                paint.setShadowLayer(cm.O(8.0f), 0.0f, cm.O(2.0f), j6c.p1((z ? 0.4f : 0.16f) * 1.0f, -16777216));
            } else {
                paint.setShadowLayer(cm.O(1.2f), 0.0f, 0.0f, j6c.p1((z ? 0.36f : 0.12f) * 1.0f, -16777216));
            }
            canvas.drawPath(this.b1, paint);
            canvas.restore();
        }
        canvas.save();
        canvas.clipPath(this.b1);
        RectF rectF2 = this.d1;
        if (hn0Var != null) {
            this.b1.computeBounds(rectF2, true);
            f5 = 0.5f;
            hn0Var.setBounds(((int) rectF2.left) - cm.M(3.0f), ((int) rectF2.top) - cm.M(3.0f), cm.M(3.0f) + ((int) rectF2.right), cm.M(3.0f) + ((int) rectF2.bottom));
            hn0Var.setAlpha(v18.d4);
            hn0Var.draw(canvas);
        } else {
            f5 = 0.5f;
        }
        if (this.e1) {
            dd2 H0 = chatActivityEnterView.H0();
            zm0 zm0Var = (H0 == null || (hn0Var2 = H0.r) == null) ? null : hn0Var2.w;
            if (zm0Var instanceof n12) {
                zm0Var = ((n12) zm0Var).a;
            }
            int j = zm0Var != null ? zm0Var.j() : z ? -484038096 : -385875969;
            i = lq2.o(j, Math.max(Color.alpha(j), z ? v18.D3 : v18.H3));
        } else {
            i = z ? -1943655888 : -989855745;
        }
        if (chatActivityEnterView.i3()) {
            float f7 = ChatActivityEnterView.j9;
            if (f7 > 0.0f) {
                i = lq2.f(Math.min(1.0f, f7), i, z ? -394624370 : -253104912);
            }
        }
        Paint paint2 = this.Y0;
        paint2.setColor(i);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas.drawPaint(paint2);
        boolean z2 = this.e1;
        Paint paint3 = this.Z0;
        if (z2) {
            fr1.r(paint3, Paint.Style.STROKE, 2.0f);
            LinearGradient linearGradient = ChatActivityEnterView.m9;
            if (linearGradient == null || ChatActivityEnterView.n9 != rectF2.top || ChatActivityEnterView.o9 != rectF2.bottom || ChatActivityEnterView.p9 != z) {
                ChatActivityEnterView.n9 = rectF2.top;
                ChatActivityEnterView.o9 = rectF2.bottom;
                ChatActivityEnterView.p9 = z;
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
                ChatActivityEnterView.m9 = linearGradient2;
                linearGradient = linearGradient2;
            }
            paint3.setShader(linearGradient);
            paint3.setAlpha(v18.d4);
            canvas.drawPath(this.b1, paint3);
            paint3.setShader(null);
        }
        canvas.restore();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(Math.max(1.0f, cm.O(f5)));
        paint3.setColor(z ? 620756991 : 385875968);
        paint3.setAlpha((int) (Color.alpha(paint3.getColor()) * 1.0f));
        canvas.drawPath(this.b1, paint3);
    }

    public final void d(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.n1;
        Paint paint = chatActivityEnterView.B8 ? chatActivityEnterView.z8 : null;
        Path path = this.u0;
        Paint paint2 = this.v0;
        if (paint == null) {
            canvas.drawPath(path, paint2);
            return;
        }
        RectF rectF = this.G0;
        path.computeBounds(rectF, true);
        rectF.inset(-cm.M(3.0f), -cm.M(3.0f));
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
        float i = Utilities.i((f4 - 0.55f) / 0.45f, 1.0f, 0.0f) * this.w0.d((!(chatActivityEnterView.H3 == null || chatActivityEnterView.I0 == null || !chatActivityEnterView.C0) || (chatActivityEnterView.W2 && chatActivityEnterView.g1)) && !chatActivityEnterView.m5 && !chatActivityEnterView.A1 && !chatActivityEnterView.l5 && chatActivityEnterView.g5 == 0.0f && chatActivityEnterView.x3);
        this.C0 = i;
        if (i <= 0.01f) {
            return;
        }
        a();
        setupHintPaint(i);
        canvas.save();
        canvas.translate(Math.round(f), ((f2 + f3) - cm.M(17.0f)) - (i() * cm.O(2.5f)));
        d(canvas);
        canvas.restore();
        invalidate();
    }

    public final void f(Canvas canvas) {
        char c;
        float f;
        Canvas canvas2 = canvas;
        hn hnVar = this.M0;
        hnVar.getClass();
        float e = hnVar.e(false, 0.0f);
        ChatActivityEnterView chatActivityEnterView = this.n1;
        RectF rectF = chatActivityEnterView.J4;
        float d = this.N0.d(chatActivityEnterView.W1);
        float d2 = this.O0.d(this.P0 >= 0);
        RectF rectF2 = this.I0;
        if (e <= 0.0f || rectF.isEmpty()) {
            c = 0;
            rectF2.setEmpty();
        } else {
            float width = rectF.width();
            float measuredWidth = getMeasuredWidth() - rectF.right;
            rectF2.set(measuredWidth, rectF.top, width + measuredWidth, rectF.bottom);
            float U1 = (1.0f - (d2 * 0.06f)) * cm.U1(0.6f, 1.0f, e);
            canvas2.save();
            canvas2.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            float f2 = e * 255.0f;
            int i = (int) f2;
            hn0 hn0Var = this.H0;
            if (hn0Var != null) {
                c = 0;
                f = 0.0f;
                hn0Var.setBounds((int) (rectF2.left - cm.O(3.0f)), (int) (rectF2.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF2.right), (int) (cm.O(3.0f) + rectF2.bottom));
                this.H0.setAlpha(i);
                this.H0.draw(canvas2);
            } else {
                c = 0;
                f = 0.0f;
                Paint paint = this.r;
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * e));
                canvas2.drawRoundRect(rectF2, rectF2.width() / 2.0f, rectF2.width() / 2.0f, paint);
                paint.setAlpha(alpha);
            }
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            if (d < 1.0f) {
                Paint.Style style = Paint.Style.STROKE;
                Paint paint2 = this.J0;
                fr1.r(paint2, style, 1.66f);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStrokeJoin(Paint.Join.ROUND);
                paint2.setColor(this.s.getColor());
                paint2.setAlpha((int) ((1.0f - d) * Color.alpha(r3.getColor()) * e));
                canvas2.save();
                float U12 = cm.U1(1.0f, 0.6f, d);
                canvas2.scale(U12, U12, centerX, centerY);
                float O = cm.O(3.6f) + centerX;
                float O2 = centerY - cm.O(5.85f);
                float O3 = cm.O(5.85f) + centerY;
                float O4 = cm.O(4.3f);
                canvas2.drawLine(O - O4, O3, O, O2, paint2);
                canvas.drawLine(O, O2, O + O4, O3, paint2);
                float f3 = O4 * 0.6f;
                canvas.drawLine(O - f3, cm.O(1.9f) + centerY, O + f3, cm.O(1.9f) + centerY, paint2);
                float O5 = centerY - cm.O(0.6f);
                float O6 = centerX - cm.O(2.6f);
                canvas.drawLine(centerX - cm.O(9.4f), O5, O6, O5, paint2);
                canvas.drawLine(O6 - cm.O(2.6f), O5 - cm.O(2.6f), O6, O5, paint2);
                canvas2 = canvas;
                canvas2.drawLine(O6 - cm.O(2.6f), cm.O(2.6f) + O5, O6, O5, paint2);
                canvas2.restore();
            }
            if (d > f) {
                float U13 = cm.U1(0.6f, 1.0f, d) * 0.9285f;
                Drawable drawable = this.I;
                int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / 2.0f) * U13);
                int intrinsicHeight = (int) ((drawable.getIntrinsicHeight() / 2.0f) * U13);
                int i2 = (int) centerX;
                int i3 = (int) centerY;
                drawable.setBounds(i2 - intrinsicWidth, i3 - intrinsicHeight, i2 + intrinsicWidth, i3 + intrinsicHeight);
                drawable.setAlpha((int) (f2 * d));
                drawable.draw(canvas2);
                drawable.setAlpha(v18.d4);
            }
            canvas2.restore();
        }
        getLocationInWindow(this.R0);
        chatActivityEnterView.getLocationInWindow(this.Q0);
        chatActivityEnterView.y0(this, canvas2, r0[c], r0[1], -100000.0f, r3[1]);
    }

    public final hn0 g(int i) {
        jn0 jn0Var = this.n1.N1;
        if (jn0Var == null) {
            return null;
        }
        hn0[] hn0VarArr = this.g1;
        if (hn0VarArr[i] == null) {
            hn0 c = jn0Var.c(this, this.h1, false);
            hn0VarArr[i] = c;
            c.s(0.0f);
            hn0VarArr[i].c0 = 0.0f;
        }
        return hn0VarArr[i];
    }

    public final void h() {
        l12 l12Var = this.a;
        if (l12Var != null) {
            l12Var.u0 = new e12(this, l12Var, (byte) 1);
            l12Var.f(true);
            this.a = null;
        }
        pr5 pr5Var = this.b;
        if (pr5Var != null) {
            pr5Var.u0 = new f12(this, pr5Var, (byte) 2);
            pr5Var.f(true);
            this.b = null;
        }
    }

    public final int j(float f, float f2) {
        RectF rectF = this.I0;
        if (!rectF.isEmpty() && this.M0.c >= 0.8f) {
            RectF rectF2 = cm.P;
            rectF2.set(rectF);
            rectF2.inset(-cm.M(6.0f), -cm.M(6.0f));
            if (rectF2.contains(f, f2)) {
                return 0;
            }
        }
        return -1;
    }

    public final void k() {
        h();
        ChatActivityEnterView chatActivityEnterView = this.n1;
        zw1 zw1Var = chatActivityEnterView.H3;
        byte b = 0;
        byte b2 = 1;
        if (!chatActivityEnterView.i3()) {
            l12 l12Var = new l12(getContext());
            this.b = l12Var;
            l12Var.p(1.0f, 0.0f);
            this.b.r(true);
            this.b.o(15.0f, 8.0f, 8.0f, 8.0f);
            if (!chatActivityEnterView.g1) {
                r5 = chatActivityEnterView.S ? 2131743029 : 2131743030;
            } else if (chatActivityEnterView.Y2()) {
                r5 = 2131743101;
            }
            this.b.v(cm.V2(on6.M0(r5, null)));
            pr5 pr5Var = this.b;
            pr5Var.h = pr5.a(pr5Var.getText(), this.b.getTextPaint());
            if (chatActivityEnterView.Y2()) {
                this.b.m();
            } else {
                ep7.e1().edit().putInt("voiceoncehint", ep7.e1().getInt("voiceoncehint", 0) + 1).apply();
            }
            addView(this.b, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 54.0f, 58.0f));
            pr5 pr5Var2 = this.b;
            pr5Var2.u0 = new f12(this, pr5Var2, b);
            pr5Var2.x();
            return;
        }
        pr5 pr5Var3 = new pr5(getContext(), 3);
        pr5Var3.s(13.0f);
        if (zw1Var == null || cm.B(chatActivityEnterView.L0(j6c.X5)) >= 0.5f) {
            chatActivityEnterView.setHintGlass(pr5Var3);
        } else {
            jn0 jn0Var = zw1Var.O;
            nn0 nn0Var = new nn0(chatActivityEnterView.N4);
            nn0Var.e = new dz1((byte) 1);
            nn0Var.d(872415231, 872415231);
            nn0Var.c(452984831, 452984831);
            nn0Var.b(808661811, 805306368);
            nn0Var.n = cm.O(6.0f);
            nn0Var.r = 0.0f;
            nn0Var.f = 1.0f;
            nn0Var.h = 1.0f;
            pr5Var3.l(jn0Var, nn0Var);
        }
        pr5Var3.r(true);
        pr5Var3.v(cm.V2(on6.M0(chatActivityEnterView.Y2() ? 2131743101 : 2131743102, null)));
        pr5Var3.h = pr5.a(pr5Var3.getText(), pr5Var3.getTextPaint());
        if (chatActivityEnterView.Y2()) {
            pr5Var3.m();
        }
        if (!chatActivityEnterView.Y2()) {
            ep7.e1().edit().putInt("voiceoncehint", ep7.e1().getInt("voiceoncehint", 0) + 1).apply();
        }
        addView(pr5Var3, zdf.e(-1, v18.d3, 48));
        this.b = pr5Var3;
        this.L = true;
        pr5Var3.u0 = new f12(this, pr5Var3, b2);
        RectF rectF = this.O;
        m(pr5Var3, rectF.centerX(), rectF.top - cm.M(4.0f));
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
        jz1 jz1Var = this.n1.j1;
        if (jz1Var != null) {
            pzc pzcVar = jz1Var.c0;
            if (jz1Var.a0 && pzcVar.a()) {
                int[] iArr = this.R;
                jz1Var.getLocationInWindow(iArr);
                int[] iArr2 = this.S;
                getLocationInWindow(iArr2);
                int i9 = 0;
                float f4 = iArr[0] - iArr2[0];
                int i10 = 1;
                float f5 = iArr[1] - iArr2[1];
                Paint paint = pzcVar.j;
                RectF rectF = pzcVar.a;
                if (pzcVar.e != null && pzcVar.d != null) {
                    float uptimeMillis = (SystemClock.uptimeMillis() - pzcVar.g) / 1000.0f;
                    float f6 = cm.p;
                    float width = rectF.width() / pzcVar.b;
                    float f7 = pzcVar.k;
                    float min = f7 >= 0.0f ? Math.min(f7, rectF.height() / 2.0f) : rectF.height() / 2.0f;
                    int i11 = pzcVar.b * pzcVar.c;
                    boolean z = Build.VERSION.SDK_INT >= 29 || !canvas.isHardwareAccelerated();
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < 6) {
                        int i14 = i12 / 3;
                        int i15 = i12 % 3;
                        int i16 = i13;
                        int i17 = i9;
                        while (i17 < i11) {
                            int i18 = pzcVar.b;
                            int i19 = i10;
                            float e = cyb.e(i17 % i18, 0.5f, width, rectF.left);
                            float height = (rectF.height() * (((i17 / i18) + 0.5f) / pzcVar.c)) + rectF.top;
                            float max = Math.max(0.0f, Math.abs(height - ((rectF.height() / 2.0f) + rectF.top)) - ((rectF.height() / 2.0f) - min));
                            float f8 = f5;
                            float sqrt = min - ((float) Math.sqrt(Math.max((min * min) - (max * max), 0.0f)));
                            if (i14 == 0) {
                                sqrt = -sqrt;
                            }
                            RectF rectF2 = rectF;
                            int max2 = (((pzcVar.b * i14) + ((int) Math.max(0.0d, Math.min(pzcVar.b - 1, Math.floor(((sqrt + e) - rectF.left) / width))))) * 3) + i15;
                            float f9 = pzcVar.e[max2];
                            if (f9 >= -1000000.0f && (i7 = (i6 = pzcVar.d[i17]) >>> 24) >= 3) {
                                int floatToIntBits = ((-1640531535) * i17) ^ Float.floatToIntBits(f9);
                                float b = pzc.b(floatToIntBits, i19);
                                float b2 = pzc.b(floatToIntBits, 2);
                                float b3 = pzc.b(floatToIntBits, 3);
                                float b4 = pzc.b(floatToIntBits, 4);
                                float b5 = pzc.b(floatToIntBits, 5);
                                float b6 = pzc.b(floatToIntBits, 6);
                                float f10 = (0.08f * b) + f9 + 0.012f;
                                float f11 = pzcVar.f[max2];
                                if (f11 < 0.0f || f10 <= f11) {
                                    float f12 = uptimeMillis - f10;
                                    float f13 = 1.0f;
                                    if (f12 < 0.0f) {
                                        f3 = width + 1.0f;
                                        i8 = i6;
                                        f = f4;
                                        f2 = 1.0f;
                                    } else {
                                        float f14 = f12 / (((b2 * 0.6f) + 0.7f) * 0.85f);
                                        if (f14 < 1.0f) {
                                            float f15 = i14 == 0 ? -1.0f : 1.0f;
                                            float f16 = ((b3 * 30.0f) + 4.0f) * f15 * f6;
                                            float f17 = ((46.0f * b5) + 24.0f) * f15 * f6;
                                            i8 = i6;
                                            e = (f17 * 0.5f * f12 * f12) + (f16 * f12) + e + cyb.C((float) Math.sin((b5 * 6.283f) + (7.0f * f12)), 6.0f, f14, f6);
                                            height = ((-((70.0f * b6) + 40.0f)) * f6 * 0.5f * f12 * f12) + ((-((b4 * 40.0f) + 12.0f)) * f6 * f12) + height + cyb.C((float) Math.cos((6.283f * b6) + (5.0f * f12)), 6.0f, f14, f6);
                                            float A = cyb.A(f14, -0.6999999f, 1.05f, width) * (b > 0.93f ? 1.6f : 1.0f);
                                            f = f4;
                                            f2 = 1.0f;
                                            float j = xv2.j(f14, 0.4f, 0.6f, 1.0f, 0.0f);
                                            f13 = 1.0f - ((3.0f - (j * 2.0f)) * (j * j));
                                            f3 = A;
                                        }
                                    }
                                    int i20 = (int) (i7 * f13 * f2);
                                    if (i20 > 0) {
                                        int i21 = (i20 << 24) | (i8 & 16777215);
                                        if (z) {
                                            i = i11;
                                            float f18 = height;
                                            i2 = i12;
                                            i3 = i17;
                                            float[] fArr = pzcVar.h;
                                            if (fArr == null || fArr.length < (i16 + 1) * 12) {
                                                i4 = 1;
                                                int max3 = Math.max(TLObject.FLAG_12, (i16 + 1) << 1);
                                                float[] fArr2 = new float[max3 * 12];
                                                int[] iArr3 = new int[max3 * 6];
                                                float[] fArr3 = pzcVar.h;
                                                if (fArr3 != null) {
                                                    i5 = 0;
                                                    System.arraycopy(fArr3, 0, fArr2, 0, i16 * 12);
                                                    System.arraycopy(pzcVar.i, 0, iArr3, 0, i16 * 6);
                                                } else {
                                                    i5 = 0;
                                                }
                                                pzcVar.h = fArr2;
                                                pzcVar.i = iArr3;
                                                fArr = fArr2;
                                            } else {
                                                i5 = 0;
                                                i4 = 1;
                                            }
                                            float f19 = f3 / 2.0f;
                                            float f20 = (e + f) - f19;
                                            float f21 = (f18 + f8) - f19;
                                            float f22 = f20 + f3;
                                            float f23 = f3 + f21;
                                            int i22 = i16 * 12;
                                            fArr[i22] = f20;
                                            fArr[i22 + 1] = f21;
                                            fArr[i22 + 2] = f22;
                                            fArr[i22 + 3] = f21;
                                            fArr[i22 + 4] = f20;
                                            fArr[i22 + 5] = f23;
                                            fArr[i22 + 6] = f22;
                                            fArr[i22 + 7] = f21;
                                            fArr[i22 + 8] = f20;
                                            fArr[i22 + 9] = f23;
                                            fArr[i22 + 10] = f22;
                                            fArr[i22 + 11] = f23;
                                            int i23 = i16 * 6;
                                            for (int i24 = i5; i24 < 6; i24++) {
                                                pzcVar.i[i23 + i24] = i21;
                                            }
                                            i16++;
                                            i17 = i3 + 1;
                                            int i25 = i5;
                                            i11 = i;
                                            i9 = i25;
                                            i12 = i2;
                                            i10 = i4;
                                            f4 = f;
                                            f5 = f8;
                                            rectF = rectF2;
                                        } else {
                                            paint.setColor(i21);
                                            float f24 = e + f;
                                            float f25 = f3 / 2.0f;
                                            float f26 = height + f8;
                                            i3 = i17;
                                            i2 = i12;
                                            i = i11;
                                            canvas.drawRect(f24 - f25, f26 - f25, f24 + f25, f26 + f25, paint);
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
                                f5 = f8;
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
                            f5 = f8;
                            rectF = rectF2;
                        }
                        i12++;
                        i11 = i11;
                        i9 = i9;
                        i13 = i16;
                        f4 = f4;
                    }
                    if (z && i13 > 0) {
                        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i13 * 12, pzcVar.h, 0, null, 0, pzcVar.i, 0, null, 0, 0, paint);
                    }
                }
                invalidate();
            }
        }
    }

    public final void m(pr5 pr5Var, float f, float f2) {
        int max = getMeasuredWidth() > 0 ? Math.max(cm.M(2.0f), Math.round((getMeasuredWidth() - f) - cm.O(25.0f))) : cm.M(8.0f);
        if (pr5Var.getPaddingRight() != max || pr5Var.getPaddingLeft() != cm.M(8.0f)) {
            pr5Var.setPadding(cm.M(8.0f), 0, max, 0);
        }
        pr5Var.y(f, f2, true);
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
        boolean i3;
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
        float i4;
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
        int i5;
        Canvas canvas2;
        l12 l12Var;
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
        int i6;
        int saveLayerAlpha;
        float f40;
        float interpolation;
        float i7;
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
        int i8;
        rzc rzcVar;
        boolean Y2;
        vy1 vy1Var;
        float f51;
        float C;
        float f52;
        float f53;
        float interpolation3;
        dd2 H0;
        hn0 hn0Var;
        zm0 zm0Var;
        boolean z7 = this.W0;
        ChatActivityEnterView chatActivityEnterView2 = this.n1;
        if (!z7 && chatActivityEnterView2.N1 != null && (H0 = chatActivityEnterView2.H0()) != null && (hn0Var = H0.r) != null && (zm0Var = hn0Var.w) != null) {
            hn0 c = chatActivityEnterView2.N1.c(this, zm0Var, false);
            this.U0 = c;
            c.s(cm.M(18.0f));
            this.U0.r(cm.M(3.0f));
            this.U0.c0 = 0.0f;
            hn0 c2 = chatActivityEnterView2.N1.c(this, zm0Var, false);
            this.V0 = c2;
            c2.s(cm.M(18.0f));
            this.V0.r(cm.M(3.0f));
            this.V0.c0 = 0.0f;
            hn0 c3 = chatActivityEnterView2.N1.c(this, zm0Var, false);
            this.j0 = c3;
            c3.s(0.0f);
            hn0 hn0Var2 = this.j0;
            hn0Var2.c0 = 0.0f;
            hn0Var2.r(cm.M(3.0f));
            this.X0 = zm0Var.C1();
            this.W0 = true;
        }
        float f54 = chatActivityEnterView2.Y4;
        float f55 = f54 <= 0.5f ? f54 / 0.5f : f54 <= 0.75f ? 1.0f - (((f54 - 0.5f) / 0.25f) * 0.1f) : (((f54 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
        long currentTimeMillis = System.currentTimeMillis() - this.U;
        this.U = System.currentTimeMillis();
        float f56 = chatActivityEnterView2.c5;
        if (f56 != 10000.0f) {
            float max = Math.max(0.0f, chatActivityEnterView2.b5 - f56);
            float M4 = cm.M(5.0f);
            if (max <= M4) {
                f = 0.75f;
                f2 = 0.0f;
            } else {
                f = 0.75f;
                f2 = Math.round(((max - M4) * cm.M(57.0f)) / (cm.M(57.0f) - M4));
            }
            if (f2 > cm.M(57.0f)) {
                f2 = cm.M(57.0f);
            }
        } else {
            f = 0.75f;
            f2 = 0.0f;
        }
        float M5 = 1.0f - (f2 / cm.M(57.0f));
        int measuredWidth = getMeasuredWidth() - cm.N(26.0f);
        if (chatActivityEnterView2.i3()) {
            f3 = 5.0f;
            if (chatActivityEnterView2.m5) {
                i = Math.round(cm.M(12.0f) * M5);
                int i9 = measuredWidth - i;
                float measuredHeight = getMeasuredHeight() - cm.M(194.0f);
                if (chatActivityEnterView2.m5) {
                    M = cm.M(36.0f) + ((int) (cm.M(28.0f) * M5));
                    M2 = (((cm.M(60.0f) - (cm.M(14.0f) * M5)) + measuredHeight) + ((int) ((1.0f - f55) * cm.M(30.0f)))) - ((int) f2);
                    e = fr1.e(2.0f, M5, cm.O(2.0f) + (((M / 2.0f) + M2) - cm.O(8.0f))) - (cm.O(10.0f) * M5);
                    f4 = (1.0f - M5) * 9.0f;
                    chatActivityEnterView2.e5 = 0.0f;
                    f5 = 0.0f;
                } else {
                    M = cm.M(36.0f);
                    M2 = fr1.e(14.0f, M5, (((1.0f - f55) * cm.O(30.0f)) + (cm.M(60.0f) + measuredHeight)) - f2);
                    e = cm.O(2.0f) + (((M / 2.0f) + M2) - cm.O(8.0f));
                    float f57 = M5 > 0.4f ? 1.0f : M5 / 0.4f;
                    float f58 = chatActivityEnterView2.e5;
                    f4 = le9.e(1.0f, f57, f58 * 15.0f, (1.0f - f58) * (1.0f - M5) * 9.0f);
                    f5 = M5;
                }
                float f59 = f4;
                i3 = chatActivityEnterView2.i3();
                this.e1 = !i3 && cm.B(chatActivityEnterView2.L0(j6c.X5)) >= 0.5f;
                this.f1 = !i3 && chatActivityEnterView2.m5;
                if (i3) {
                    int[] iArr = this.c0;
                    if (chatActivityEnterView2.J0(iArr)) {
                        int[] iArr2 = this.d0;
                        getLocationInWindow(iArr2);
                        float f60 = iArr[1] - iArr2[1];
                        float f61 = M2;
                        f10 = chatActivityEnterView2.m5 ? f5 : 0.0f;
                        float f62 = f2;
                        if (chatActivityEnterView2.y7) {
                            interpolation3 = chatActivityEnterView2.D7;
                            f12 = f60;
                            f6 = measuredHeight;
                            f52 = e;
                            f53 = 0.0f;
                        } else {
                            f12 = f60;
                            f6 = measuredHeight;
                            f52 = e;
                            f53 = 0.0f;
                            interpolation3 = i83.j.getInterpolation(Utilities.i(chatActivityEnterView2.g5, 1.0f, 0.0f));
                        }
                        if (chatActivityEnterView2.y7 && interpolation3 > f53 && chatActivityEnterView2.W2(false)) {
                            chatActivityEnterView2.getLocationInWindow(this.T);
                            i9 = Math.round(cm.U1(i9, (chatActivityEnterView2.S7.centerX() + r9[0]) - iArr2[0], interpolation3));
                        }
                        float f63 = (M / 2.0f) + f61;
                        float U1 = cm.U1(cm.U1(M, cm.O(44.0f), f10), cm.O(40.0f), interpolation3);
                        float U12 = cm.U1(cm.U1(f63, f12 - f62, f10), cm.O(41.0f) + f12, interpolation3);
                        f8 = U12 - (U1 / 2.0f);
                        f9 = cm.U1((U12 - f63) + f52, U12 - cm.O(6.0f), f10);
                        f7 = U1;
                        f11 = interpolation3;
                        int i10 = i9;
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
                                        boolean z9 = hwa.a;
                                        SharedPreferences.Editor edit = ep7.e1().edit();
                                        int i11 = hwa.N + 1;
                                        hwa.N = i11;
                                        edit.putInt("lockRecordAudioVideoHint", i11);
                                        edit.apply();
                                    }
                                }
                                int i12 = (int) (chatActivityEnterView2.X4 * 255.0f);
                                this.c.setAlpha(i12);
                                Drawable drawable2 = this.d;
                                drawable2.setAlpha(i12);
                                this.n.setAlpha(i12);
                                if (this.f != null) {
                                    canvas.save();
                                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.translate((getMeasuredWidth() - this.h) - cm.M(44.0f), cm.O(16.0f) + f6);
                                    f16 = f7;
                                    f15 = f8;
                                    this.c.setBounds(-cm.M(8.0f), -cm.M(2.0f), (int) (this.h + cm.M(36.0f)), (int) (cm.O(4.0f) + this.f.getHeight()));
                                    this.c.draw(canvas);
                                    this.f.draw(canvas);
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(getMeasuredWidth() - cm.M(26.0f), ((this.f.getHeight() / 2.0f) + (cm.O(17.0f) + f6)) - (cm.O(3.0f) * chatActivityEnterView2.f5));
                                    this.x.reset();
                                    this.x.setLastPoint(-cm.O(f3), cm.O(4.0f));
                                    this.x.lineTo(0.0f, 0.0f);
                                    this.x.lineTo(cm.O(f3), cm.O(4.0f));
                                    Paint paint4 = this.y;
                                    paint4.setColor(-1);
                                    paint4.setAlpha(i12);
                                    paint4.setStyle(Paint.Style.STROKE);
                                    paint4.setStrokeCap(Paint.Cap.ROUND);
                                    paint4.setStrokeJoin(Paint.Join.ROUND);
                                    paint4.setStrokeWidth(cm.O(1.5f));
                                    canvas.drawPath(this.x, paint4);
                                    canvas.restore();
                                    canvas.save();
                                    drawable2.setBounds(i10 - (drawable2.getIntrinsicWidth() / 2), (int) (cm.O(20.0f) + this.f.getHeight() + f6), fr1.w(2, i10, drawable2), drawable2.getIntrinsicHeight() + ((int) (cm.O(20.0f) + this.f.getHeight() + f6)));
                                    drawable2.draw(canvas);
                                    canvas.restore();
                                    float d = this.b0.d(!chatActivityEnterView2.g1 && chatActivityEnterView2.a2 >= 59000);
                                    f17 = chatActivityEnterView2.g5;
                                    if (f17 != 0.0f || chatActivityEnterView2.l1 == null) {
                                        f18 = chatActivityEnterView2.d5;
                                        if (f18 == 0.0f) {
                                            float f68 = f18 > 0.6f ? 1.0f : f18 / 0.6f;
                                            if (!chatActivityEnterView2.k0) {
                                                f18 = xv2.C(f18, 0.6f, 0.4f, 0.0f);
                                            }
                                            i83 i83Var = i83.j;
                                            float interpolation4 = i83Var.getInterpolation(f68);
                                            f19 = i83Var.getInterpolation(f18);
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
                                            C = xv2.C(f17, 0.38f, 0.25f, 0.0f);
                                        }
                                        i83 i83Var2 = i83.j;
                                        float interpolation5 = i83Var2.getInterpolation(f69);
                                        i83Var2.getInterpolation(C);
                                        f19 = f51;
                                        f20 = interpolation5;
                                    }
                                    if (chatActivityEnterView2.o1) {
                                        post(new iy1(chatActivityEnterView2, (byte) 28));
                                    }
                                    canvas.save();
                                    float measuredWidth2 = getMeasuredWidth();
                                    int measuredHeight2 = getMeasuredHeight() - chatActivityEnterView2.r2.getMeasuredHeight();
                                    if (chatActivityEnterView2.M1 || !chatActivityEnterView2.d6 || (vy1Var = chatActivityEnterView2.i1) == null || vy1Var.getVisibility() != 0) {
                                        f21 = f19;
                                        i2 = 0;
                                    } else {
                                        f21 = f19;
                                        i2 = y40.d(44.0f, chatActivityEnterView2.q2.getMeasuredHeight(), 0);
                                    }
                                    canvas.clipRect(0.0f, 0.0f, measuredWidth2, (measuredHeight2 + i2) - chatActivityEnterView2.c9);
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
                                            i4 = Utilities.i(ny6.b(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                            chatActivityEnterView2.i5 = i4;
                                            chatActivityEnterView2.h5 = cyb.B(i4, 2.0f, 3.0f, i4 * i4);
                                            if (i4 > 0.0f && i4 < 1.0f) {
                                                invalidate();
                                            }
                                            float O4 = cm.O(72.0f);
                                            float f73 = O4 * f71;
                                            if (i3) {
                                                O = 0.0f;
                                                f22 = 1.0f;
                                            } else {
                                                f22 = 1.0f;
                                                O = (1.0f - f71) * cm.O(24.0f) * f20;
                                            }
                                            float f74 = f73 + O;
                                            float f75 = chatActivityEnterView2.h5;
                                            float z10 = nk4.z(f22, f75, O4, f74);
                                            float f76 = z10 > O4 ? O4 : z10;
                                            float f77 = f22 - d;
                                            float f78 = f22 - f21;
                                            float f79 = f75 * chatActivityEnterView2.Z4 * f77 * f78;
                                            float f80 = i10;
                                            float f81 = f64 + f76;
                                            canvas.scale(f79, f79, f80, f81);
                                            float U13 = i3 ? cm.U1(cm.U1(cm.O(18.0f), cm.O(22.0f), f10), cm.O(20.0f), f11) : cm.O(18.0f);
                                            float f82 = f80 - U13;
                                            float f83 = f15 + f76;
                                            float f84 = f80 + U13;
                                            rectF4.set(f82, f83, f84, f83 + f16);
                                            z4 = this.T0;
                                            Paint paint5 = this.r;
                                            if (z4) {
                                                f25 = f81;
                                                f24 = f80;
                                                f26 = f83;
                                                f27 = d;
                                                f23 = f84;
                                                f28 = 0.4f;
                                                f29 = 44.0f;
                                                f30 = 2.0f;
                                                f31 = f79;
                                                paint = paint5;
                                                f32 = f82;
                                                i5 = 2;
                                                c(canvas, rectF4, U13, 0.0f, 0.0f, 0.0f, g(0));
                                                lVar = this;
                                                canvas2 = canvas;
                                                rectF = rectF4;
                                            } else {
                                                f23 = f84;
                                                f24 = f80;
                                                f25 = f81;
                                                f26 = f83;
                                                f27 = d;
                                                rectF = rectF4;
                                                f28 = 0.4f;
                                                f29 = 44.0f;
                                                f30 = 2.0f;
                                                lVar = this;
                                                f31 = f79;
                                                paint = paint5;
                                                f32 = f82;
                                                i5 = 2;
                                                canvas2 = canvas;
                                                hn0 hn0Var3 = lVar.U0;
                                                if (hn0Var3 != null) {
                                                    hn0Var3.setBounds((int) (rectF.left - cm.O(3.0f)), (int) (rectF.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF.right), (int) (cm.O(3.0f) + rectF.bottom));
                                                    lVar.U0.draw(canvas2);
                                                } else {
                                                    chatActivityEnterView2.M4.setBounds((int) (rectF.left - cm.O(3.0f)), (int) (rectF.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF.right), (int) (cm.O(3.0f) + rectF.bottom));
                                                    chatActivityEnterView2.M4.draw(canvas2);
                                                    canvas2.drawRoundRect(rectF, cm.O(18.0f), cm.O(18.0f), paint);
                                                }
                                            }
                                            chatActivityEnterView2.J4.set(rectF);
                                            RectF rectF5 = chatActivityEnterView2.J4;
                                            float centerX = rectF5.centerX();
                                            float centerY = rectF5.centerY();
                                            rectF5.left = cm.U1(centerX, rectF5.left, f31);
                                            rectF5.right = cm.U1(centerX, rectF5.right, f31);
                                            rectF5.top = cm.U1(centerY, rectF5.top, f31);
                                            rectF5.bottom = cm.U1(centerY, rectF5.bottom, f31);
                                            l12Var = lVar.a;
                                            if (l12Var != null) {
                                                l12Var.q(0.0f, rectF.centerY());
                                                lVar.a.invalidate();
                                            }
                                            float f85 = 1.0f - f5;
                                            float f86 = f30;
                                            rectF.set((f24 - cm.O(6.0f)) - (cm.O(f30) * f85), f25 - (cm.O(f30) * f85), fr1.e(f86, f85, cm.M(6.0f) + i10), fr1.e(f86, f85, f25 + cm.M(12.0f)));
                                            float f87 = rectF.bottom;
                                            float centerX2 = rectF.centerX();
                                            float centerY2 = rectF.centerY();
                                            canvas2.save();
                                            int i13 = i5;
                                            float i14 = Utilities.i(Math.max(chatActivityEnterView2.y7 ? chatActivityEnterView2.D7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f86, 1.0f, 0.0f);
                                            Paint paint6 = lVar.s;
                                            int alpha = paint6.getAlpha();
                                            paint2 = chatActivityEnterView2.B8 ? chatActivityEnterView2.z8 : null;
                                            if (!i3 && f5 >= 1.0f) {
                                                i6 = alpha;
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
                                                paint7.setAlpha((int) ((alpha / 255.0f) * paint2.getAlpha() * (1.0f - i14)));
                                                paint3 = paint2;
                                                canvas2 = canvas;
                                                rectF2 = rectF;
                                                f37 = f20;
                                                f39 = centerY2;
                                                i6 = alpha;
                                                saveLayerAlpha = canvas2.saveLayer(centerX2 - cm.M(24.0f), centerY2 - cm.M(24.0f), cm.M(24.0f) + centerX2, cm.M(24.0f) + centerY2, paint7);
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
                                                i6 = alpha;
                                                canvas2 = canvas;
                                                saveLayerAlpha = canvas2.saveLayerAlpha(centerX2 - cm.M(24.0f), centerY2 - cm.M(24.0f), centerX2 + cm.M(24.0f), centerY2 + cm.M(24.0f), (int) ((1.0f - i14) * alpha), 31);
                                            }
                                            Paint paint8 = lVar.w;
                                            paint8.setAlpha(v18.d4);
                                            paint6.setAlpha(v18.d4);
                                            f40 = f38 - f13;
                                            canvas2.translate(0.0f, cm.O(f33) * f40);
                                            canvas2.rotate(f59, f35, f39);
                                            interpolation = i83.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                            i7 = Utilities.i(interpolation / f28, f38, 0.0f);
                                            f41 = f5;
                                            interpolation2 = i83.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                            float i15 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                            if (interpolation < f38 || i15 <= 0.0f) {
                                                f42 = interpolation;
                                                f43 = f59;
                                                f44 = interpolation2;
                                                f45 = f13;
                                                f46 = f40;
                                                f47 = 0.0f;
                                            } else {
                                                RectF rectF6 = cm.P;
                                                f44 = interpolation2;
                                                rectF6.set(0.0f, 0.0f, cm.O(8.0f), cm.O(8.0f));
                                                canvas2.save();
                                                float e2 = fr1.e(f33, f40, f76 + f34);
                                                float measuredWidth3 = lVar.getMeasuredWidth();
                                                RectF rectF7 = rectF2;
                                                if (f41 > 0.0f) {
                                                    e2 = Math.min(e2, cm.O(0.5f) + rectF7.top);
                                                }
                                                canvas2.clipRect(0.0f, 0.0f, measuredWidth3, e2);
                                                float O5 = cm.O(1.75f) * lVar.C0;
                                                float i16 = (i() + 1.0f) / 2.0f;
                                                float f88 = (3.0f - (i16 * 2.0f)) * i16 * i16 * O5;
                                                float f89 = f13;
                                                canvas2.translate(f24 - cm.O(4.0f), ((cm.O(2.0f) * chatActivityEnterView2.e5) + fr1.e(11.0f, interpolation, (rectF7.top - cm.M(6.0f)) - cm.U1(cm.O(2.0f), cm.O(1.5f), f89))) - f88);
                                                if (f59 > 0.0f) {
                                                    canvas2.rotate(f59, cm.M(8.0f), cm.M(8.0f));
                                                }
                                                paint8.setAlpha((int) (i15 * 255.0f));
                                                f45 = f89;
                                                f46 = f40;
                                                f42 = interpolation;
                                                rectF2 = rectF7;
                                                f43 = f59;
                                                canvas2.drawLine(cm.O(8.0f), cm.O(4.0f), cm.O(8.0f), ((1.0f - interpolation) * cm.O(4.0f)) + cm.O(6.0f) + f88, paint8);
                                                canvas.drawArc(rectF6, 0.0f, -180.0f, false, paint8);
                                                canvas2 = canvas;
                                                canvas2.drawLine(0.0f, cm.O(4.0f), 0.0f, y40.y(cm.O(4.0f), chatActivityEnterView2.e5, f46, cm.O(4.0f)), paint8);
                                                paint8.setAlpha(v18.d4);
                                                canvas2.restore();
                                                f47 = 0.0f;
                                            }
                                            drawable = i14 > f47 ? chatActivityEnterView2.g1 ? lVar.J : lVar.I : null;
                                            RectF rectF8 = lVar.f0;
                                            Paint paint9 = lVar.e0;
                                            if (i3 || f41 <= 0.0f) {
                                                f48 = f46;
                                                chatActivityEnterView = chatActivityEnterView2;
                                                if (f41 > 0.0f) {
                                                    if (lVar.V0 == null) {
                                                        f49 = 3.0f;
                                                        rectF3 = rectF2;
                                                        canvas2.drawRoundRect(rectF3, cm.O(3.0f), cm.O(3.0f), paint);
                                                    } else {
                                                        rectF3 = rectF2;
                                                        f49 = 3.0f;
                                                    }
                                                    float O6 = cm.O(1.66f) * f44;
                                                    float U14 = cm.U1(cm.O(f49), cm.O(1.5f), f42);
                                                    float O7 = cm.O(1.5f) * f44;
                                                    lVar.V.rewind();
                                                    RectF rectF9 = cm.P;
                                                    rectF9.set(rectF3);
                                                    rectF9.right = rectF3.centerX() - O6;
                                                    float[] fArr = lVar.W;
                                                    fArr[7] = U14;
                                                    fArr[6] = U14;
                                                    fArr[1] = U14;
                                                    fArr[0] = U14;
                                                    fArr[5] = O7;
                                                    fArr[4] = O7;
                                                    fArr[3] = O7;
                                                    fArr[i13] = O7;
                                                    Path path = lVar.V;
                                                    Path.Direction direction = Path.Direction.CW;
                                                    path.addRoundRect(rectF9, fArr, direction);
                                                    rectF9.set(rectF3);
                                                    rectF9.left = rectF3.centerX() + O6;
                                                    float[] fArr2 = lVar.a0;
                                                    fArr2[5] = U14;
                                                    fArr2[4] = U14;
                                                    fArr2[3] = U14;
                                                    fArr2[i13] = U14;
                                                    fArr2[7] = O7;
                                                    fArr2[6] = O7;
                                                    fArr2[1] = O7;
                                                    fArr2[0] = O7;
                                                    lVar.V.addRoundRect(rectF9, fArr2, direction);
                                                    canvas2.drawPath(lVar.V, paint6);
                                                } else {
                                                    rectF3 = rectF2;
                                                    canvas2.drawRoundRect(rectF3, cm.O(3.0f), cm.O(3.0f), paint6);
                                                }
                                            } else {
                                                float U15 = cm.U1(rectF2.width() / 2.0f, cm.O(7.75f), f42);
                                                float U16 = cm.U1(cm.O(3.0f), cm.O(4.0f), f42);
                                                f48 = f46;
                                                paint9.setColor(lq2.f(Math.min(1.0f, f42 * 3.0f), paint6.getColor(), -53931));
                                                chatActivityEnterView = chatActivityEnterView2;
                                                rectF8.set(rectF2.centerX() - U15, rectF2.centerY() - U15, rectF2.centerX() + U15, rectF2.centerY() + U15);
                                                lVar.g0 = U16;
                                                lVar.h0 = true;
                                                rectF3 = rectF2;
                                            }
                                            if (i7 < 1.0f) {
                                                canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), (1.0f - i7) * cm.O(2.0f), paint3 != null ? lVar.F0 : paint);
                                            }
                                            int i17 = i6;
                                            paint6.setAlpha(i17);
                                            paint8.setAlpha(i17);
                                            canvas2.restoreToCount(saveLayerAlpha);
                                            if (lVar.h0) {
                                                lVar.h0 = false;
                                                paint9.setAlpha((int) ((1.0f - i14) * 255.0f));
                                                canvas2.save();
                                                canvas2.translate(0.0f, cm.O(2.0f) * f48);
                                                canvas2.rotate(f43, f35, f39);
                                                float f90 = lVar.g0;
                                                canvas2.drawRoundRect(rectF8, f90, f90, paint9);
                                                canvas2.restore();
                                            }
                                            if (drawable != null) {
                                                Rect rect = cm.Q;
                                                rect.set((int) (rectF3.centerX() - ((drawable.getIntrinsicWidth() / 2) * 0.9285f)), (int) (rectF3.centerY() - ((drawable.getIntrinsicHeight() / 2) * 0.9285f)), (int) (((drawable.getIntrinsicWidth() / 2) * 0.9285f) + rectF3.centerX()), (int) (((drawable.getIntrinsicHeight() / 2) * 0.9285f) + rectF3.centerY()));
                                                drawable.setBounds(rect);
                                                drawable.setAlpha((int) (i14 * 255.0f));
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
                                            if (i3) {
                                                float f94 = f92 / 2.0f;
                                                f50 = f36;
                                                M3 = (((cm.U1(cm.O(f29), cm.O(40.0f), f50) / 2.0f) + cm.U1(cm.O(16.0f), cm.O(16.0f), f50) + f94) * f27) + cm.U1(f12 - cm.O(22.0f), (cm.O(41.0f) + f12) - f94, f50) + f93;
                                            } else {
                                                f50 = f36;
                                                M3 = (cm.M(38.0f) * f27) + cm.U1(f15, getMeasuredHeight() - cm.M(118.0f), Math.max(chatActivityEnterView3.d5, Math.min(f37, chatActivityEnterView3.h5))) + f93;
                                            }
                                            rectF3.set(f32, M3, f23, M3 + f92);
                                            c12 c12Var = chatActivityEnterView3.R3;
                                            z5 = c12Var == null && (c12Var.F0() || chatActivityEnterView3.X2()) && !chatActivityEnterView3.k0();
                                            chatActivityEnterView3.T = z5;
                                            if (z5) {
                                                if (i3) {
                                                    O2 = cm.U1(cm.O(16.0f), cm.O(16.0f), f50);
                                                    O3 = cm.U1(cm.O(f29), cm.O(40.0f), f50);
                                                } else {
                                                    O2 = cm.O(12.0f);
                                                    O3 = cm.O(36.0f);
                                                }
                                                float f95 = rectF3.left;
                                                float f96 = rectF3.top;
                                                rectF3.set(f95, (f96 - O3) - O2, rectF3.right, f96 - O2);
                                                pr5 pr5Var = this.b;
                                                if (pr5Var != null && this.L) {
                                                    if (pr5Var != null) {
                                                        pr5 pr5Var2 = this.b;
                                                        if (!(pr5Var2 instanceof l12)) {
                                                            if (pr5Var2.c0) {
                                                                m(pr5Var2, rectF3.centerX(), rectF3.top - cm.M(4.0f));
                                                            }
                                                            this.O.set(rectF3);
                                                            canvas.save();
                                                            float f97 = (1.0f - chatActivityEnterView3.d5) * chatActivityEnterView3.Z4 * chatActivityEnterView3.h5 * chatActivityEnterView3.e5;
                                                            canvas.scale(f97, f97, rectF3.centerX(), rectF3.centerY());
                                                            if (!i3) {
                                                                if (this.P == null) {
                                                                    rzc rzcVar2 = new rzc(this);
                                                                    this.P = rzcVar2;
                                                                    rzcVar2.j(chatActivityEnterView3.L0(j6c.Fl), chatActivityEnterView3.Y2());
                                                                    if (getParent() instanceof ViewGroup) {
                                                                        ViewGroup viewGroup = (ViewGroup) getParent();
                                                                        dt1 dt1Var = new dt1(this, getContext());
                                                                        this.Q = dt1Var;
                                                                        z6 = false;
                                                                        dt1Var.setWillNotDraw(false);
                                                                        this.Q.setClickable(false);
                                                                        this.Q.setFocusable(false);
                                                                        this.Q.setImportantForAccessibility(i13);
                                                                        i8 = -1;
                                                                        viewGroup.addView(this.Q, viewGroup.indexOfChild(this) + 1, zdf.c(-1.0f, -1));
                                                                        this.P.b = this.Q;
                                                                        rzcVar = this.P;
                                                                        Y2 = chatActivityEnterView3.Y2();
                                                                        boolean z11 = cm.B(chatActivityEnterView3.L0(j6c.X5)) >= 0.5f ? true : z6;
                                                                        WeakReference weakReference = ChatActivityEnterView.l9;
                                                                        int f98 = lq2.f(ChatActivityEnterView.d3(weakReference != null ? (View) weakReference.get() : null), chatActivityEnterView3.L0(j6c.Fl), !z11 ? i8 : -12566464);
                                                                        if (rzcVar.i() != Y2) {
                                                                            if (f97 < 0.01f) {
                                                                                rzcVar.j(f98, Y2);
                                                                            } else {
                                                                                rzcVar.l(f98, Y2);
                                                                            }
                                                                        }
                                                                        float f99 = rzcVar.F;
                                                                        canvas.save();
                                                                        canvas.scale(f99, f99, rectF3.centerX(), rectF3.centerY());
                                                                        RectF rectF10 = rectF3;
                                                                        c(canvas, rectF10, rectF3.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                                        canvas.restore();
                                                                        rzcVar.c(canvas, rectF10, f98);
                                                                        canvas.restore();
                                                                        f(canvas);
                                                                        l(canvas);
                                                                        return;
                                                                    }
                                                                }
                                                                z6 = false;
                                                                i8 = -1;
                                                                rzcVar = this.P;
                                                                Y2 = chatActivityEnterView3.Y2();
                                                                if (cm.B(chatActivityEnterView3.L0(j6c.X5)) >= 0.5f) {
                                                                }
                                                                WeakReference weakReference2 = ChatActivityEnterView.l9;
                                                                int f982 = lq2.f(ChatActivityEnterView.d3(weakReference2 != null ? (View) weakReference2.get() : null), chatActivityEnterView3.L0(j6c.Fl), !z11 ? i8 : -12566464);
                                                                if (rzcVar.i() != Y2) {
                                                                }
                                                                float f992 = rzcVar.F;
                                                                canvas.save();
                                                                canvas.scale(f992, f992, rectF3.centerX(), rectF3.centerY());
                                                                RectF rectF102 = rectF3;
                                                                c(canvas, rectF102, rectF3.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                                canvas.restore();
                                                                rzcVar.c(canvas, rectF102, f982);
                                                                canvas.restore();
                                                                f(canvas);
                                                                l(canvas);
                                                                return;
                                                            }
                                                            RectF rectF11 = rectF3;
                                                            if (this.T0) {
                                                                c(canvas, rectF11, rectF11.width() / 2.0f, 0.0f, 0.0f, 0.0f, g(1));
                                                            } else {
                                                                hn0 hn0Var4 = this.V0;
                                                                if (hn0Var4 != null) {
                                                                    hn0Var4.setBounds((int) (rectF11.left - cm.O(3.0f)), (int) (rectF11.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF11.right), (int) (cm.O(3.0f) + rectF11.bottom));
                                                                    this.V0.draw(canvas);
                                                                } else {
                                                                    chatActivityEnterView3.M4.setBounds((int) (rectF11.left - cm.O(3.0f)), (int) (rectF11.top - cm.O(3.0f)), (int) (cm.O(3.0f) + rectF11.right), (int) (cm.O(3.0f) + rectF11.bottom));
                                                                    chatActivityEnterView3.M4.draw(canvas);
                                                                    canvas.drawRoundRect(rectF11, cm.O(18.0f), cm.O(18.0f), paint);
                                                                }
                                                            }
                                                            this.H.setBounds((int) rectF11.left, (int) rectF11.top, (int) rectF11.right, (int) rectF11.bottom);
                                                            this.H.draw(canvas);
                                                            canvas.restore();
                                                        }
                                                    }
                                                }
                                                pr5 pr5Var3 = this.b;
                                                if (pr5Var3 != null) {
                                                    pr5Var3.q(0.0f, rectF3.centerY());
                                                    this.b.invalidate();
                                                }
                                                this.O.set(rectF3);
                                                canvas.save();
                                                float f972 = (1.0f - chatActivityEnterView3.d5) * chatActivityEnterView3.Z4 * chatActivityEnterView3.h5 * chatActivityEnterView3.e5;
                                                canvas.scale(f972, f972, rectF3.centerX(), rectF3.centerY());
                                                if (!i3) {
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
                                    i4 = Utilities.i(ny6.b(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                    chatActivityEnterView2.i5 = i4;
                                    chatActivityEnterView2.h5 = cyb.B(i4, 2.0f, 3.0f, i4 * i4);
                                    if (i4 > 0.0f) {
                                        invalidate();
                                    }
                                    float O42 = cm.O(72.0f);
                                    float f732 = O42 * f71;
                                    if (i3) {
                                    }
                                    float f742 = f732 + O;
                                    float f752 = chatActivityEnterView2.h5;
                                    float z102 = nk4.z(f22, f752, O42, f742);
                                    if (z102 > O42) {
                                    }
                                    float f772 = f22 - d;
                                    float f782 = f22 - f21;
                                    float f792 = f752 * chatActivityEnterView2.Z4 * f772 * f782;
                                    float f802 = i10;
                                    float f812 = f64 + f76;
                                    canvas.scale(f792, f792, f802, f812);
                                    if (i3) {
                                    }
                                    float f822 = f802 - U13;
                                    float f832 = f15 + f76;
                                    float f842 = f802 + U13;
                                    rectF4.set(f822, f832, f842, f832 + f16);
                                    z4 = this.T0;
                                    Paint paint52 = this.r;
                                    if (z4) {
                                    }
                                    chatActivityEnterView2.J4.set(rectF);
                                    RectF rectF52 = chatActivityEnterView2.J4;
                                    float centerX3 = rectF52.centerX();
                                    float centerY3 = rectF52.centerY();
                                    rectF52.left = cm.U1(centerX3, rectF52.left, f31);
                                    rectF52.right = cm.U1(centerX3, rectF52.right, f31);
                                    rectF52.top = cm.U1(centerY3, rectF52.top, f31);
                                    rectF52.bottom = cm.U1(centerY3, rectF52.bottom, f31);
                                    l12Var = lVar.a;
                                    if (l12Var != null) {
                                    }
                                    float f852 = 1.0f - f5;
                                    float f862 = f30;
                                    rectF.set((f24 - cm.O(6.0f)) - (cm.O(f30) * f852), f25 - (cm.O(f30) * f852), fr1.e(f862, f852, cm.M(6.0f) + i10), fr1.e(f862, f852, f25 + cm.M(12.0f)));
                                    float f872 = rectF.bottom;
                                    float centerX22 = rectF.centerX();
                                    float centerY22 = rectF.centerY();
                                    canvas2.save();
                                    int i132 = i5;
                                    float i142 = Utilities.i(Math.max(chatActivityEnterView2.y7 ? chatActivityEnterView2.D7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f862, 1.0f, 0.0f);
                                    Paint paint62 = lVar.s;
                                    int alpha2 = paint62.getAlpha();
                                    if (chatActivityEnterView2.B8) {
                                    }
                                    if (!i3) {
                                    }
                                    if (paint2 != null) {
                                    }
                                    Paint paint82 = lVar.w;
                                    paint82.setAlpha(v18.d4);
                                    paint62.setAlpha(v18.d4);
                                    f40 = f38 - f13;
                                    canvas2.translate(0.0f, cm.O(f33) * f40);
                                    canvas2.rotate(f59, f35, f39);
                                    interpolation = i83.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                    i7 = Utilities.i(interpolation / f28, f38, 0.0f);
                                    f41 = f5;
                                    interpolation2 = i83.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                    float i152 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                    if (interpolation < f38) {
                                    }
                                    f42 = interpolation;
                                    f43 = f59;
                                    f44 = interpolation2;
                                    f45 = f13;
                                    f46 = f40;
                                    f47 = 0.0f;
                                    if (i142 > f47) {
                                    }
                                    RectF rectF82 = lVar.f0;
                                    Paint paint92 = lVar.e0;
                                    if (i3) {
                                    }
                                    f48 = f46;
                                    chatActivityEnterView = chatActivityEnterView2;
                                    if (f41 > 0.0f) {
                                    }
                                    if (i7 < 1.0f) {
                                    }
                                    int i172 = i6;
                                    paint62.setAlpha(i172);
                                    paint82.setAlpha(i172);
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
                                    if (i3) {
                                    }
                                    rectF3.set(f32, M3, f23, M3 + f922);
                                    c12 c12Var2 = chatActivityEnterView32.R3;
                                    if (c12Var2 == null) {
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
                                float d2 = this.b0.d(!chatActivityEnterView2.g1 && chatActivityEnterView2.a2 >= 59000);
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
                                canvas.clipRect(0.0f, 0.0f, measuredWidth22, (measuredHeight22 + i2) - chatActivityEnterView2.c9);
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
                                i4 = Utilities.i(ny6.b(z3 ? 1.0f : -1.0f, min, 240.0f, chatActivityEnterView2.i5), 1.0f, 0.0f);
                                chatActivityEnterView2.i5 = i4;
                                chatActivityEnterView2.h5 = cyb.B(i4, 2.0f, 3.0f, i4 * i4);
                                if (i4 > 0.0f) {
                                }
                                float O422 = cm.O(72.0f);
                                float f7322 = O422 * f71;
                                if (i3) {
                                }
                                float f7422 = f7322 + O;
                                float f7522 = chatActivityEnterView2.h5;
                                float z1022 = nk4.z(f22, f7522, O422, f7422);
                                if (z1022 > O422) {
                                }
                                float f7722 = f22 - d2;
                                float f7822 = f22 - f21;
                                float f7922 = f7522 * chatActivityEnterView2.Z4 * f7722 * f7822;
                                float f8022 = i10;
                                float f8122 = f64 + f76;
                                canvas.scale(f7922, f7922, f8022, f8122);
                                if (i3) {
                                }
                                float f8222 = f8022 - U13;
                                float f8322 = f15 + f76;
                                float f8422 = f8022 + U13;
                                rectF4.set(f8222, f8322, f8422, f8322 + f16);
                                z4 = this.T0;
                                Paint paint522 = this.r;
                                if (z4) {
                                }
                                chatActivityEnterView2.J4.set(rectF);
                                RectF rectF522 = chatActivityEnterView2.J4;
                                float centerX32 = rectF522.centerX();
                                float centerY32 = rectF522.centerY();
                                rectF522.left = cm.U1(centerX32, rectF522.left, f31);
                                rectF522.right = cm.U1(centerX32, rectF522.right, f31);
                                rectF522.top = cm.U1(centerY32, rectF522.top, f31);
                                rectF522.bottom = cm.U1(centerY32, rectF522.bottom, f31);
                                l12Var = lVar.a;
                                if (l12Var != null) {
                                }
                                float f8522 = 1.0f - f5;
                                float f8622 = f30;
                                rectF.set((f24 - cm.O(6.0f)) - (cm.O(f30) * f8522), f25 - (cm.O(f30) * f8522), fr1.e(f8622, f8522, cm.M(6.0f) + i10), fr1.e(f8622, f8522, f25 + cm.M(12.0f)));
                                float f8722 = rectF.bottom;
                                float centerX222 = rectF.centerX();
                                float centerY222 = rectF.centerY();
                                canvas2.save();
                                int i1322 = i5;
                                float i1422 = Utilities.i(Math.max(chatActivityEnterView2.y7 ? chatActivityEnterView2.D7 : chatActivityEnterView2.g5, chatActivityEnterView2.U6) * f8622, 1.0f, 0.0f);
                                Paint paint622 = lVar.s;
                                int alpha22 = paint622.getAlpha();
                                if (chatActivityEnterView2.B8) {
                                }
                                if (!i3) {
                                }
                                if (paint2 != null) {
                                }
                                Paint paint822 = lVar.w;
                                paint822.setAlpha(v18.d4);
                                paint622.setAlpha(v18.d4);
                                f40 = f38 - f13;
                                canvas2.translate(0.0f, cm.O(f33) * f40);
                                canvas2.rotate(f59, f35, f39);
                                interpolation = i83.j.getInterpolation(Utilities.i(f5, f38, 0.0f));
                                i7 = Utilities.i(interpolation / f28, f38, 0.0f);
                                f41 = f5;
                                interpolation2 = i83.g.getInterpolation(Utilities.i((interpolation - 0.3f) / 0.7f, f38, 0.0f));
                                float i1522 = f38 - Utilities.i((interpolation - 0.15f) / 0.7f, f38, 0.0f);
                                if (interpolation < f38) {
                                }
                                f42 = interpolation;
                                f43 = f59;
                                f44 = interpolation2;
                                f45 = f13;
                                f46 = f40;
                                f47 = 0.0f;
                                if (i1422 > f47) {
                                }
                                RectF rectF822 = lVar.f0;
                                Paint paint922 = lVar.e0;
                                if (i3) {
                                }
                                f48 = f46;
                                chatActivityEnterView = chatActivityEnterView2;
                                if (f41 > 0.0f) {
                                }
                                if (i7 < 1.0f) {
                                }
                                int i1722 = i6;
                                paint622.setAlpha(i1722);
                                paint822.setAlpha(i1722);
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
                                if (i3) {
                                }
                                rectF3.set(f32, M3, f23, M3 + f9222);
                                c12 c12Var22 = chatActivityEnterView322.R3;
                                if (c12Var22 == null) {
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
                int i102 = i9;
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
        int i92 = measuredWidth - i;
        float measuredHeight3 = getMeasuredHeight() - cm.M(194.0f);
        if (chatActivityEnterView2.m5) {
        }
        float f592 = f4;
        i3 = chatActivityEnterView2.i3();
        this.e1 = !i3 && cm.B(chatActivityEnterView2.L0(j6c.X5)) >= 0.5f;
        this.f1 = !i3 && chatActivityEnterView2.m5;
        if (i3) {
        }
        f6 = measuredHeight3;
        float f1002 = e;
        f7 = M;
        f8 = M2;
        f9 = f1002;
        f10 = 0.0f;
        f11 = 0.0f;
        f12 = 0.0f;
        int i1022 = i92;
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
        int M = cm.M(250.0f);
        if (this.M != size) {
            this.M = size;
            StaticLayout staticLayout = new StaticLayout(this.e, this.n, cm.M(220.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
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
        zw1 zw1Var = chatActivityEnterView.H3;
        RectF rectF = chatActivityEnterView.J4;
        byte b = 3;
        final byte b2 = 1;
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
                    chatActivityEnterView.e2(!chatActivityEnterView.W1, true);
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
        final byte b3 = 0;
        if (action == 0) {
            if (chatActivityEnterView.m5) {
                RectF rectF3 = cm.P;
                rectF3.set(rectF);
                rectF3.inset(-cm.M(10.0f), -cm.M(10.0f));
                this.m1 = !rectF.isEmpty() && rectF3.contains((float) x, (float) y);
            }
            if (chatActivityEnterView.T && chatActivityEnterView.F2 != null && chatActivityEnterView.e5 > 0.1f) {
                RectF rectF4 = cm.P;
                rectF4.set(rectF2);
                if (chatActivityEnterView.i3()) {
                    rectF4.inset(-cm.M(4.0f), -cm.M(4.0f));
                }
                boolean contains = rectF4.contains(x, y);
                this.l1 = contains;
                if (contains && this.P != null && chatActivityEnterView.i3()) {
                    rzc rzcVar = this.P;
                    if (!rzcVar.H) {
                        rzcVar.H = true;
                        rzcVar.a.invalidate();
                        dt1 dt1Var = rzcVar.b;
                        if (dt1Var != null) {
                            dt1Var.invalidate();
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            RectF rectF5 = cm.P;
            rectF5.set(rectF);
            rectF5.inset(-cm.M(10.0f), -cm.M(10.0f));
            if (this.m1 && rectF5.contains(x, y)) {
                if (chatActivityEnterView.o1 && !chatActivityEnterView.g1) {
                    this.l1 = false;
                    this.m1 = false;
                    if (chatActivityEnterView.x3) {
                        if (chatActivityEnterView.T6) {
                            chatActivityEnterView.q0(false, true);
                            chatActivityEnterView.E0().M(true);
                        } else {
                            yz1 yz1Var = chatActivityEnterView.I0;
                            if (yz1Var == null || yz1Var.length() == 0) {
                                chatActivityEnterView.o0();
                                return true;
                            }
                            chatActivityEnterView.q0(true, true);
                            ns3 ns3Var = chatActivityEnterView.m1;
                            if (ns3Var != null && ns3Var.s0 && ns3Var.r == 1) {
                                ns3Var.w();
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
                    if (!chatActivityEnterView.i3() || chatActivityEnterView.z7) {
                        chatActivityEnterView.R3.E0();
                    } else {
                        chatActivityEnterView.N2(true);
                        Choreographer.getInstance().postFrameCallback(new g12(this, (byte) 0));
                    }
                } else {
                    Runnable runnable = new Runnable(this) { // from class: d12
                        public final /* synthetic */ l b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            l lVar = this.b;
                            switch (b4) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.Y2() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.Z0() || (chatActivityEnterView2.y7 && chatActivityEnterView2.z7)) {
                                            lVar.k();
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        ep7.e1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.s0(0);
                                    ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView3.c2;
                                    if (slideTextView2 != null) {
                                        slideTextView2.setEnabled(false);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    l12 l12Var = this.a;
                    if (l12Var != null && l12Var.c0) {
                        h();
                    }
                    if (chatActivityEnterView.M1) {
                        chatActivityEnterView.e2(false, false);
                        cm.r(chatActivityEnterView.Z1);
                        chatActivityEnterView.X1(true);
                    }
                    vl9 vl9Var = chatActivityEnterView.l1;
                    if (vl9Var != null) {
                        vl9Var.setPlaying(false);
                    }
                    if (!MediaController.x().J() || (chatActivityEnterView.l1.getAudioLeft() <= 0.01f && chatActivityEnterView.l1.getAudioRight() >= 0.99f)) {
                        runnable.run();
                    } else {
                        e02 e02Var = new e02(this, runnable, b);
                        if (ep7.e1().getBoolean("trimvoicehint", true)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, getContext());
                            String M0 = on6.M0(2131745954, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131745955, null);
                            alertDialog$Builder.j(on6.M0(2131747437, null), new wf1((Object) e02Var, (byte) 14));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } else {
                            e02Var.run();
                        }
                    }
                }
                this.l1 = false;
                this.m1 = false;
                return true;
            }
            boolean z = this.l1;
            long j2 = 0;
            td1 td1Var = this.H;
            if (z && rectF2.contains(x, y) && chatActivityEnterView.i3()) {
                rzc rzcVar2 = this.P;
                if (rzcVar2 != null && rzcVar2.H) {
                    rzcVar2.H = false;
                    rzcVar2.a.invalidate();
                    dt1 dt1Var2 = rzcVar2.b;
                    if (dt1Var2 != null) {
                        dt1Var2.invalidate();
                    }
                }
                if (chatActivityEnterView.X2()) {
                    chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                } else {
                    boolean z2 = !chatActivityEnterView.S;
                    chatActivityEnterView.S = z2;
                    td1Var.f(1, z2, false);
                    l47 d0 = l47.d0(chatActivityEnterView.U);
                    long j3 = chatActivityEnterView.I3;
                    if (zw1Var != null && zw1Var.A4) {
                        j2 = zw1Var.c();
                    }
                    d0.h2(j3, j2, chatActivityEnterView.S);
                }
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                h();
                SharedPreferences e1 = ep7.e1();
                int i = (!chatActivityEnterView.Y2() || e1.getInt("vmonceonhint", 0) >= 1) ? 0 : 1;
                e1.edit().putInt("voiceoncehint", Math.max(3, e1.getInt("voiceoncehint", 0))).putInt("vmonceonhint", e1.getInt("vmonceonhint", 0) + i).apply();
                if (i != 0) {
                    cm.g3(new Runnable(this) { // from class: d12
                        public final /* synthetic */ l b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            l lVar = this.b;
                            switch (b4) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                                    if (chatActivityEnterView2.Y2() && chatActivityEnterView2.T) {
                                        if (chatActivityEnterView2.Z0() || (chatActivityEnterView2.y7 && chatActivityEnterView2.z7)) {
                                            lVar.k();
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lVar.n1;
                                    if (!MediaController.x().J()) {
                                        ep7.e1().edit().putInt("voicepausehint", 3).apply();
                                    }
                                    if (chatActivityEnterView3.m5) {
                                        chatActivityEnterView3.A4 = true;
                                    }
                                    MediaController.x().B0(chatActivityEnterView3.S);
                                    chatActivityEnterView3.R3.s0(0);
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
                td1Var.f(1, z3, true);
                l47 d02 = l47.d0(chatActivityEnterView.U);
                long j4 = chatActivityEnterView.I3;
                if (zw1Var != null && zw1Var.A4) {
                    j2 = zw1Var.c();
                }
                d02.h2(j4, j2, chatActivityEnterView.S);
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
            rzc rzcVar3 = this.P;
            if (rzcVar3 != null && rzcVar3.H) {
                rzcVar3.H = false;
                rzcVar3.a.invalidate();
                dt1 dt1Var3 = rzcVar3.b;
                if (dt1Var3 != null) {
                    dt1Var3.invalidate();
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.l1 = false;
            this.m1 = false;
            rzc rzcVar4 = this.P;
            if (rzcVar4 != null && rzcVar4.H) {
                rzcVar4.H = false;
                rzcVar4.a.invalidate();
                dt1 dt1Var4 = rzcVar4.b;
                if (dt1Var4 != null) {
                    dt1Var4.invalidate();
                }
            }
        }
        return this.m1 || this.l1;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setBlurredBackgroundFactory(jn0 jn0Var) {
        this.T0 = true;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        chatActivityEnterView.N1 = jn0Var;
        an0 an0Var = this.S0;
        if (an0Var == null) {
            an0Var = new an0(j6c.Le, chatActivityEnterView.N4);
            this.S0 = an0Var;
        }
        hn0 c = jn0Var.c(this, an0Var, false);
        this.U0 = c;
        c.s(cm.M(18.0f));
        this.U0.r(cm.M(3.0f));
        hn0 c2 = jn0Var.c(this, this.S0, false);
        this.V0 = c2;
        c2.s(cm.M(18.0f));
        this.V0.r(cm.M(3.0f));
        hn0 c3 = jn0Var.c(this, this.S0, false);
        this.H0 = c3;
        c3.s(cm.M(18.0f));
        this.H0.r(cm.M(3.0f));
        hn0 c4 = jn0Var.c(this, this.S0, false);
        this.j0 = c4;
        c4.s(cm.M(18.0f));
        hn0 hn0Var = this.j0;
        hn0Var.c0 = 0.0f;
        hn0Var.r(cm.M(3.0f));
        this.W0 = false;
        updateColors();
    }

    @Override // c6c
    public final void updateColors() {
        TextPaint textPaint;
        Drawable drawable;
        Drawable drawable2;
        int i;
        td1 td1Var = this.H;
        if (td1Var == null || (textPaint = this.n) == null || (drawable = this.I) == null || (drawable2 = this.J) == null) {
            return;
        }
        an0 an0Var = this.S0;
        if (an0Var != null) {
            an0Var.d();
        }
        hn0 hn0Var = this.U0;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.V0;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        hn0 hn0Var3 = this.H0;
        if (hn0Var3 != null) {
            hn0Var3.updateColors();
        }
        hn0 hn0Var4 = this.j0;
        if (hn0Var4 != null) {
            hn0Var4.updateColors();
        }
        int i2 = this.T0 ? j6c.Fl : j6c.Ke;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.n1;
        td1Var.g(chatActivityEnterView.L0(i2), chatActivityEnterView.L0(j6c.Of), -1);
        textPaint.setColor(chatActivityEnterView.L0(j6c.ag));
        ShapeDrawable shapeDrawable = this.c;
        if (shapeDrawable != null) {
            i = j6c.bg;
            j6c.A1(chatActivityEnterView.L0(i), shapeDrawable);
        } else {
            int M = cm.M(5.0f);
            i = j6c.bg;
            this.c = j6c.Y(M, chatActivityEnterView.L0(i));
        }
        int L0 = chatActivityEnterView.L0(i);
        Drawable drawable3 = this.d;
        if (drawable3 != null && L0 != this.i1) {
            this.i1 = L0;
            drawable3.setColorFilter(new PorterDuffColorFilter(L0, PorterDuff.Mode.SRC_IN));
        }
        this.r.setColor(chatActivityEnterView.L0(j6c.Le));
        this.s.setColor(chatActivityEnterView.L0(this.T0 ? j6c.Fl : j6c.Ke));
        this.w.setColor(chatActivityEnterView.L0(this.T0 ? j6c.Fl : j6c.Ke));
        int L02 = chatActivityEnterView.L0(this.T0 ? j6c.Fl : j6c.Ke);
        if (this.k1 && L02 == this.j1) {
            return;
        }
        this.k1 = true;
        this.j1 = L02;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(L02, mode));
        drawable2.setColorFilter(new PorterDuffColorFilter(L02, mode));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.H || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
