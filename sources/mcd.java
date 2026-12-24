// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mcd implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public g9b F;
    public ValueAnimator G;
    public boolean H;
    public final jcd I;
    public final io J;
    public final io K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final io Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v71 Y;
    public g9b Z;
    public final sk2 a;
    public float a0;
    public final h8c b;
    public g9b b0;
    public float c0;
    public kcd d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final xed k;
    public hq1 k0;
    public final vj9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public lcd m;
    public boolean m0;
    public boolean n;
    public z4c n0;
    public boolean o;
    public z4c o0;
    public float p;
    public z4c p0;
    public float q;
    public z4c q0;
    public float r;
    public boolean r0;
    public float s;
    public rk2 s0;
    public float t;
    public int t0;
    public final um u0;
    public long v;
    public int v0;
    public final io w0;
    public final hcd x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final vhd u = new vhd();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public mcd(sk2 sk2Var, h8c h8cVar) {
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        Path path = new Path();
        this.W = path;
        Paint paint3 = new Paint(1);
        this.X = paint3;
        this.a0 = 1.0f;
        this.t0 = -10624001;
        this.u0 = new um(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new hcd();
        this.a = sk2Var;
        this.b = h8cVar;
        this.i = sk2Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = sk2Var.getContext();
        xed xedVar = xed.K;
        if (xedVar == null) {
            xedVar = new xed(context.getApplicationContext());
            xed.K = xedVar;
        }
        this.k = xedVar;
        vj9 vj9Var = new vj9(R.raw.wallet_diamond_white, cn.M(42.0f), cn.M(42.0f), false, null);
        this.l = vj9Var;
        vj9Var.N(sk2Var);
        vj9Var.G(0);
        byte b = 2;
        sk2Var.addOnAttachStateChangeListener(new vo0(this, sk2Var, b));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cn.O(1.0f));
        rk2 rk2Var = new rk2(sk2Var, b);
        m93 m93Var = m93.h;
        this.Q = new io(1.0f, rk2Var, 0L, 180L, m93Var);
        this.K = new io(new rk2(sk2Var, b), 320L, m93Var, 0);
        this.J = new io(new rk2(sk2Var, b), 320L, m93Var, 0);
        jcd jcdVar = new jcd(sk2Var, sk2Var);
        this.I = jcdVar;
        jcdVar.y = -1;
        z85.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cn.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(cn.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(48.0f), cn.M(48.0f), new int[]{16777215, l8c.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-cn.M(10.0f), 0.0f, cn.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v71 v71Var = new v71(sk2Var);
        this.Y = v71Var;
        v71Var.f = new icd(this, (byte) 0);
        this.w0 = new io(1.0f, new rk2(sk2Var, b), 0L, 400L, m93Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            g9b g9bVar = new g9b(new tt4(this.C));
            this.F = g9bVar;
            h9b h9bVar = new h9b(f);
            h9bVar.a(0.55f);
            h9bVar.b(280.0f);
            g9bVar.m = h9bVar;
            this.F.f(0.001f);
            this.F.b(new gcd(this, (byte) 0));
        }
        this.F.c(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03c5  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        float f2;
        Path.Direction direction;
        vj9 vj9Var;
        vhd vhdVar;
        boolean z;
        z4c z4cVar;
        Canvas canvas2;
        kcd kcdVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        float f6;
        long j;
        float f7;
        jcd jcdVar;
        lcd lcdVar;
        canvas.save();
        v71 v71Var = this.Y;
        float A = xyb.A(this.c0, 0.012f, 1.0f, v71Var.a(0.025f) * this.a0);
        float B = xyb.B(this.c0, 0.04f, 1.0f, v71Var.a(0.025f) * this.a0);
        float M = cn.M(4.0f) * this.c0;
        m(canvas, 0.0f, 0.0f);
        float M2 = cn.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, getWidth() - M2, cn.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        sk2 sk2Var = this.a;
        xed xedVar = this.k;
        if (!quickReject) {
            Handler handler = xedVar.d;
            Sensor sensor = xedVar.b;
            if (sensor != null && sk2Var.isAttachedToWindow() && sk2Var.isShown() && sk2Var.getWindowVisibility() == 0) {
                f2 = 4.0f;
                xedVar.e.put(sk2Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!xedVar.r) {
                    xedVar.s = false;
                    boolean registerListener = xedVar.a.registerListener(xedVar, sensor, 1, handler);
                    xedVar.r = registerListener;
                    if (registerListener) {
                        f = A;
                        handler.postDelayed(xedVar.J, 250L);
                        this.j.rewind();
                        Path path = this.j;
                        float M3 = cn.M(16.0f);
                        float M4 = cn.M(16.0f);
                        direction = Path.Direction.CW;
                        path.addRoundRect(rectF, M3, M4, direction);
                        canvas.save();
                        canvas.clipPath(this.j);
                        canvas.translate((cn.M(10.0f) * xedVar.H) + rectF.centerX(), (cn.M(8.0f) * xedVar.I) + rectF.centerY());
                        w();
                        canvas.rotate((xedVar.I * 6.0f) + (xedVar.H * 14.0f) + this.R);
                        float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cn.M(16.0f);
                        Drawable drawable = this.i;
                        int max = Math.max(1, drawable.getIntrinsicWidth());
                        int max2 = Math.max(1, drawable.getIntrinsicHeight());
                        float min = hypot / Math.min(max, max2);
                        int ceil = (int) Math.ceil(max * min);
                        int ceil2 = (int) Math.ceil(max2 * min);
                        float f8 = this.w0.f(false, 1.0f);
                        drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                        drawable.draw(canvas);
                        this.t0 = f8 < 1.0f ? or2.f(f8, -10624001, -10624001) : -10624001;
                        canvas.restore();
                        int M5 = cn.M(42.0f);
                        float f9 = M5 / 2.0f;
                        int round = Math.round(rectF.centerX() - f9);
                        float j2 = ax2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                        float M6 = rectF.top + cn.M(8.0f);
                        int round2 = Math.round((((rectF.centerY() - f9) - M6) * j2) + M6);
                        int i = round + M5;
                        int i2 = M5 + round2;
                        vj9Var = this.l;
                        vj9Var.setBounds(round, round2, i, i2);
                        boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                        Rect bounds = vj9Var.getBounds();
                        Rect rect = this.w;
                        rect.set(bounds);
                        vhdVar = this.u;
                        if (vhdVar.d()) {
                            canvas.save();
                            canvas.clipPath(this.j);
                            canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                            vhdVar.c(canvas);
                            canvas.restore();
                            sk2Var.postInvalidateOnAnimation();
                        }
                        v();
                        if (this.m != null) {
                            float exactCenterX = ((rect.exactCenterX() - (getWidth() / 2.0f)) * f) + (getWidth() / 2.0f);
                            float z3 = rl4.z(rect.exactCenterY(), cn.M(70.0f), B, M + cn.M(70.0f));
                            this.m.setTranslationX((this.p + exactCenterX) - f9);
                            this.m.setTranslationY((this.q + z3) - f9);
                            this.m.setScaleX(this.C * f);
                            this.m.setScaleY(B * this.C);
                        }
                        z = quickReject2 && (lcdVar = this.m) != null && lcdVar.n;
                        if (z) {
                            vj9Var.stop();
                            this.H = false;
                        } else if (!this.H && !quickReject2) {
                            this.H = true;
                            vj9Var.P(true, 0.0f);
                            vj9Var.start();
                        }
                        if (!z && !this.E) {
                            vj9Var.draw(canvas);
                        }
                        z4cVar = this.n0;
                        if (z4cVar != null) {
                            float j3 = z4cVar.j();
                            float width = rectF.width() - cn.M(16.0f);
                            float f10 = j3 > width ? width / j3 : 1.0f;
                            float M7 = rectF.top + cn.M(55.0f) + (this.n0.h() / 2.0f);
                            canvas.save();
                            canvas.scale(f10, f10, rectF.centerX(), M7);
                            this.n0.c(rectF.centerX() - (j3 / 2.0f), M7, 1.0f, -1, canvas);
                            canvas.restore();
                        }
                        if (this.o0 != null) {
                            float width2 = (getWidth() - this.o0.j()) / 2.0f;
                            float M8 = (rectF.bottom - cn.M(7.0f)) - this.o0.h();
                            z4c z4cVar2 = this.p0;
                            if (z4cVar2 != null) {
                                z4cVar2.c((getWidth() - this.p0.j()) / 2.0f, (M8 - cn.M(f2)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                            }
                            this.o0.c(width2, M8 + cn.M(1.0f), 1.0f, 268435455, canvas);
                            this.o0.c(width2, M8, 1.0f, f8 < 1.0f ? or2.f(f8, -16693808, -16693808) : -16693808, canvas);
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                        }
                        kcdVar = this.d0;
                        if (kcdVar != null && !kcdVar.c()) {
                            if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                                this.d0.a();
                                this.f0 = true;
                            }
                            float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                            RectF rectF2 = this.g;
                            rectF2.set(rectF);
                            rectF2.inset(strokeWidth, strokeWidth);
                            float max3 = Math.max(0.0f, cn.M(16.0f) - strokeWidth);
                            this.h.rewind();
                            this.h.addRoundRect(rectF2, max3, max3, direction);
                            this.d0.f(rectF);
                            this.d0.draw(canvas2);
                            if (this.e0 != 0 && this.d0.c()) {
                                this.e0 = 0L;
                            }
                        }
                        ValueAnimator valueAnimator = this.j0;
                        boolean z4 = valueAnimator == null && valueAnimator.getCurrentPlayTime() < 1000;
                        float f11 = (!this.h0 || this.i0 || z4) ? 0.0f : 1.0f;
                        io ioVar = this.K;
                        f3 = ioVar.f(false, f11);
                        z2 = this.h0;
                        h8c h8cVar = this.b;
                        if (!z2 || this.i0 || z4) {
                            f4 = 255.0f;
                        } else {
                            boolean z5 = this.y0;
                            io ioVar2 = this.J;
                            if (z5) {
                                f6 = 1.0f;
                                if (ioVar2.c >= 1.0f) {
                                    this.U = l8c.u0(l8c.k7, h8cVar);
                                }
                            } else {
                                f6 = 1.0f;
                            }
                            float f12 = ioVar2.f(false, f6);
                            int f13 = f12 >= f6 ? this.U : or2.f(f12, this.T, this.U);
                            this.V = f13;
                            jcd jcdVar2 = this.I;
                            jcdVar2.f(f13);
                            f4 = 255.0f;
                            jcdVar2.setBounds(((int) rectF.right) - cn.M(46.0f), ((int) rectF.top) - cn.M(2.0f), cn.M(2.0f) + ((int) rectF.right), cn.M(46.0f) + ((int) rectF.top));
                            canvas2.save();
                            if (f3 < 1.0f) {
                                float exactCenterX2 = jcdVar2.getBounds().exactCenterX();
                                f7 = 48.0f;
                                float exactCenterY = jcdVar2.getBounds().exactCenterY();
                                float M9 = cn.M(48.0f) * 0.70710677f * f3;
                                canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                                j = 0;
                                canvas2.clipRect(exactCenterX2 - M9, exactCenterY - cn.M(48.0f), M9 + exactCenterX2, cn.M(48.0f) + exactCenterY);
                                canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                            } else {
                                j = 0;
                                f7 = 48.0f;
                            }
                            jcdVar2.draw(canvas2);
                            float f14 = this.U == -15352320 ? f12 : this.T == -15352320 ? 1.0f - f12 : 0.0f;
                            if (f14 > 0.0f) {
                                Rect bounds2 = jcdVar2.getBounds();
                                canvas2.save();
                                canvas2.translate(bounds2.right - cn.M(f7), bounds2.top);
                                canvas2.clipPath(this.W);
                                Paint paint = this.X;
                                paint.setAlpha((int) (f14 * 255.0f));
                                canvas2.drawPath(this.W, paint);
                                canvas2.restore();
                            }
                            if (f3 < 1.0f || ioVar.i) {
                                this.M = true;
                                this.N = 0L;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (this.M) {
                                    this.M = false;
                                    jcdVar = jcdVar2;
                                    this.N = elapsedRealtime + 500;
                                    sk2Var.postInvalidateDelayed(500L);
                                } else {
                                    jcdVar = jcdVar2;
                                }
                                long j4 = this.N;
                                if (j4 != j && elapsedRealtime >= j4) {
                                    float f15 = (elapsedRealtime - j4) / 600.0f;
                                    if (f15 >= 1.0f) {
                                        this.N = j;
                                    } else {
                                        Rect bounds3 = jcdVar.getBounds();
                                        canvas2.save();
                                        canvas2.translate(bounds3.right - cn.M(f7), bounds3.top);
                                        canvas2.clipPath(this.W);
                                        canvas2.rotate(45.0f);
                                        float M10 = cn.M(10.0f);
                                        float f16 = -M10;
                                        canvas2.translate(ds1.g(M10, 2.0f, cn.M(f7) * 1.4142135f, f15, f16), 0.0f);
                                        canvas2.drawRect(f16, -cn.M(f7), M10, cn.M(f7), this.L);
                                        canvas2.restore();
                                        sk2Var.postInvalidateOnAnimation();
                                    }
                                }
                            }
                            canvas2.restore();
                        }
                        f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                        if (this.g0 && !this.E && f3 < 1.0f && f5 > 0.0f) {
                            int round3 = Math.round((1.0f - f3) * f5 * f4);
                            Paint paint2 = this.O;
                            paint2.setAlpha(round3);
                            float O = rectF.right - cn.O(15.5f);
                            float O2 = cn.O(15.5f) + rectF.top;
                            canvas2.drawCircle(O, O2, cn.O(5.0f), paint2);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                            float f17 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                            canvas2.save();
                            canvas2.rotate(f17, O, O2);
                            canvas2.drawLine(O, O2, O, O2 - cn.O(f2), paint2);
                            canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f17, O, O2);
                            canvas2.drawLine(O, O2, cn.O(2.5f) + O, O2, paint2);
                            canvas2.restore();
                            sk2Var.postInvalidateOnAnimation();
                        }
                        if (this.q0 != null) {
                            int u0 = l8c.h1(h8cVar) ? l8c.u0(l8c.za, h8cVar) : -1;
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                                canvas2.save();
                                canvas2.translate((getWidth() - this.q0.j()) / 2.0f, cn.M(143.0f));
                                ArrayList arrayList = this.c;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    y8b y8bVar = (y8b) obj;
                                    y8bVar.h(u0);
                                    y8bVar.draw(canvas2);
                                }
                                canvas2.restore();
                            } else {
                                this.q0.c((getWidth() - this.q0.j()) / 2.0f, cn.M(143.0f), 1.0f, u0, canvas);
                            }
                        }
                        canvas.restore();
                    }
                }
                f = A;
                this.j.rewind();
                Path path2 = this.j;
                float M32 = cn.M(16.0f);
                float M42 = cn.M(16.0f);
                direction = Path.Direction.CW;
                path2.addRoundRect(rectF, M32, M42, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((cn.M(10.0f) * xedVar.H) + rectF.centerX(), (cn.M(8.0f) * xedVar.I) + rectF.centerY());
                w();
                canvas.rotate((xedVar.I * 6.0f) + (xedVar.H * 14.0f) + this.R);
                float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cn.M(16.0f);
                Drawable drawable2 = this.i;
                int max4 = Math.max(1, drawable2.getIntrinsicWidth());
                int max22 = Math.max(1, drawable2.getIntrinsicHeight());
                float min2 = hypot2 / Math.min(max4, max22);
                int ceil3 = (int) Math.ceil(max4 * min2);
                int ceil22 = (int) Math.ceil(max22 * min2);
                float f82 = this.w0.f(false, 1.0f);
                drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
                drawable2.draw(canvas);
                this.t0 = f82 < 1.0f ? or2.f(f82, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M52 = cn.M(42.0f);
                float f92 = M52 / 2.0f;
                int round4 = Math.round(rectF.centerX() - f92);
                float j22 = ax2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M62 = rectF.top + cn.M(8.0f);
                int round22 = Math.round((((rectF.centerY() - f92) - M62) * j22) + M62);
                int i4 = round4 + M52;
                int i22 = M52 + round22;
                vj9Var = this.l;
                vj9Var.setBounds(round4, round22, i4, i22);
                boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
                Rect bounds4 = vj9Var.getBounds();
                Rect rect2 = this.w;
                rect2.set(bounds4);
                vhdVar = this.u;
                if (vhdVar.d()) {
                }
                v();
                if (this.m != null) {
                }
                if (quickReject22) {
                }
                if (z) {
                }
                if (!z) {
                    vj9Var.draw(canvas);
                }
                z4cVar = this.n0;
                if (z4cVar != null) {
                }
                if (this.o0 != null) {
                }
                kcdVar = this.d0;
                if (kcdVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = true;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, cn.M(16.0f) - strokeWidth2);
                    this.h.rewind();
                    this.h.addRoundRect(rectF22, max32, max32, direction);
                    this.d0.f(rectF);
                    this.d0.draw(canvas2);
                    if (this.e0 != 0) {
                        this.e0 = 0L;
                    }
                }
                ValueAnimator valueAnimator2 = this.j0;
                if (valueAnimator2 == null) {
                }
                if (this.h0) {
                }
                io ioVar3 = this.K;
                f3 = ioVar3.f(false, f11);
                z2 = this.h0;
                h8c h8cVar2 = this.b;
                if (z2) {
                }
                f4 = 255.0f;
                f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - f3) * f5 * f4);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - cn.O(15.5f);
                    float O22 = cn.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, cn.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f172 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f172, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - cn.O(f2), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f172, O3, O22);
                    canvas2.drawLine(O3, O22, cn.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    sk2Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f = A;
        f2 = 4.0f;
        this.j.rewind();
        Path path22 = this.j;
        float M322 = cn.M(16.0f);
        float M422 = cn.M(16.0f);
        direction = Path.Direction.CW;
        path22.addRoundRect(rectF, M322, M422, direction);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((cn.M(10.0f) * xedVar.H) + rectF.centerX(), (cn.M(8.0f) * xedVar.I) + rectF.centerY());
        w();
        canvas.rotate((xedVar.I * 6.0f) + (xedVar.H * 14.0f) + this.R);
        float hypot22 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cn.M(16.0f);
        Drawable drawable22 = this.i;
        int max42 = Math.max(1, drawable22.getIntrinsicWidth());
        int max222 = Math.max(1, drawable22.getIntrinsicHeight());
        float min22 = hypot22 / Math.min(max42, max222);
        int ceil32 = (int) Math.ceil(max42 * min22);
        int ceil222 = (int) Math.ceil(max222 * min22);
        float f822 = this.w0.f(false, 1.0f);
        drawable22.setBounds(-ceil32, -ceil222, ceil32, ceil222);
        drawable22.draw(canvas);
        this.t0 = f822 < 1.0f ? or2.f(f822, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M522 = cn.M(42.0f);
        float f922 = M522 / 2.0f;
        int round42 = Math.round(rectF.centerX() - f922);
        float j222 = ax2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M622 = rectF.top + cn.M(8.0f);
        int round222 = Math.round((((rectF.centerY() - f922) - M622) * j222) + M622);
        int i42 = round42 + M522;
        int i222 = M522 + round222;
        vj9Var = this.l;
        vj9Var.setBounds(round42, round222, i42, i222);
        boolean quickReject222 = canvas.quickReject(round42, round222, i42, i222, edgeType);
        Rect bounds42 = vj9Var.getBounds();
        Rect rect22 = this.w;
        rect22.set(bounds42);
        vhdVar = this.u;
        if (vhdVar.d()) {
        }
        v();
        if (this.m != null) {
        }
        if (quickReject222) {
        }
        if (z) {
        }
        if (!z) {
        }
        z4cVar = this.n0;
        if (z4cVar != null) {
        }
        if (this.o0 != null) {
        }
        kcdVar = this.d0;
        if (kcdVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 == null) {
        }
        if (this.h0) {
        }
        io ioVar32 = this.K;
        f3 = ioVar32.f(false, f11);
        z2 = this.h0;
        h8c h8cVar22 = this.b;
        if (z2) {
        }
        f4 = 255.0f;
        f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
        if (this.g0) {
        }
        if (this.q0 != null) {
        }
        canvas.restore();
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // q8
    public final float f(int i) {
        return cn.M(11.0f) + i;
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        rk2 rk2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        v71 v71Var = this.Y;
        sk2 sk2Var = this.a;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            lcd lcdVar = this.m;
            if (lcdVar != null && lcdVar.n) {
                if (this.w.contains((int) x2, (int) y2)) {
                    if (!this.D && this.C <= 1.001f) {
                        this.A = p();
                        this.B = this.k.I * 0.14f;
                    }
                    ValueAnimator valueAnimator = this.G;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.G = null;
                    }
                    this.D = false;
                    this.x = motionEvent.getPointerId(0);
                    this.y = motionEvent.getX();
                    this.z = motionEvent.getY();
                    this.r0 = false;
                    v71Var.c(false);
                    if (sk2Var.getParent() != null) {
                        sk2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    a(3.0f);
                    return true;
                }
            }
        } else if (this.x != -1) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 1) {
                if (actionMasked2 == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.x);
                    if (findPointerIndex < 0) {
                        r();
                        return true;
                    }
                    float f3 = 0.013962634f / cn.p;
                    this.A = rl4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = rl4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    sk2Var.invalidate();
                    return true;
                }
                if (actionMasked2 != 3) {
                    if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.x) {
                        int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                        this.x = motionEvent.getPointerId(i);
                        this.y = motionEvent.getX(i);
                        this.z = motionEvent.getY(i);
                    }
                    return true;
                }
            }
            r();
            return true;
        }
        float M = cn.M(4.0f);
        boolean z2 = x >= M && x <= getWidth() - M && y >= M && y <= ((float) cn.M(140.0f)) - M;
        z4c z4cVar = this.q0;
        ArrayList arrayList = this.c;
        if (z4cVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - cn.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((y8b) obj).getBounds().contains((int) width, (int) M2)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        z = false;
        boolean z3 = z2 || z;
        if (motionEvent.getAction() == 0) {
            this.r0 = z3;
            v71Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                v71Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z4 = this.r0;
            boolean z5 = motionEvent.getAction() == 1 && z4 && z3;
            this.r0 = false;
            v71Var.c(false);
            if (z5 && z) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    z4c z4cVar2 = this.q0;
                    z4cVar2.p(u24.m(tL_messageActionGramTransfer2.comment, z4cVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    sk2Var.requestLayout();
                    sk2Var.invalidate();
                    return z4;
                }
            }
            if (z5 && (rk2Var = this.s0) != null) {
                rk2Var.run();
            }
            return z4;
        }
        return this.r0;
    }

    @Override // q8
    public final float getHeight() {
        return this.q0 == null ? cn.M(140.0f) : cn.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override // q8
    public final float getWidth() {
        return cn.M(206.0f);
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return cn.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        sk2 sk2Var = this.a;
        if (sk2Var.isShown()) {
            cn.b4(sk2Var);
        }
        g9b g9bVar = this.Z;
        if (g9bVar != null) {
            g9bVar.d();
        }
        g9b g9bVar2 = new g9b(new tt4(this.a0));
        this.Z = g9bVar2;
        h9b h9bVar = new h9b(1.0f);
        h9bVar.a(0.55f);
        h9bVar.b(280.0f);
        g9bVar2.m = h9bVar;
        this.Z.f(0.001f);
        g9b g9bVar3 = this.Z;
        g9bVar3.a = -3.0f;
        g9bVar3.b(new gcd(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, cn.M(4.0f) * this.c0);
        v71 v71Var = this.Y;
        canvas.scale(xyb.A(this.c0, 0.012f, 1.0f, v71Var.a(0.025f) * this.a0), xyb.B(this.c0, 0.04f, 1.0f, v71Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + cn.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        kcd kcdVar = new kcd(this, this.b);
        this.d0 = kcdVar;
        kcdVar.h(4969977, l8c.q1(0.125f, -11807239), 4969977, l8c.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(cn.O(2.0f));
        kcd kcdVar2 = this.d0;
        kcdVar2.t = 2.0f;
        kcdVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            io ioVar = this.K;
            if (ioVar.i) {
                this.M = false;
                this.N = 0L;
            }
            ioVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            hq1 hq1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (hq1Var != null) {
                cn.h3(hq1Var, 1L);
            }
        }
    }

    public final float p() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.v != 0) {
            float min = Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
            float f = this.h0 ? 1.7883515f : 0.0f;
            float f2 = -min;
            float exp = (float) Math.exp(f2 / 0.2f);
            float f3 = (min * f) + this.r;
            float f4 = this.s - f;
            this.r = (((1.0f - exp) * (0.2f * f4)) + f3) % 6.2831855f;
            this.s = (f4 * exp) + f;
            float exp2 = (float) Math.exp(f2 / 0.75f);
            float f5 = this.r;
            float f6 = this.t;
            this.r = (((1.0f - exp2) * (0.75f * f6)) + f5) % 6.2831855f;
            float f7 = f6 * exp2;
            this.t = f7;
            if (f7 < 0.001f) {
                this.t = 0.0f;
            }
        }
        this.v = uptimeMillis;
        return (this.k.H * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void q(boolean z) {
        if (z) {
            this.Q.f(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        lcd lcdVar = this.m;
        if (lcdVar != null) {
            lcdVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        sk2 sk2Var = this.a;
        if (sk2Var.getParent() != null) {
            sk2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(m93.h);
        this.G.addUpdateListener(new k12(this, IEEEremainder, IEEEremainder2, (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            sk2 sk2Var = this.a;
            if (sk2Var.getParent() != null) {
                sk2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        g9b g9bVar = this.F;
        if (g9bVar != null) {
            g9bVar.d();
            this.F = null;
        }
        this.D = false;
        this.C = 1.0f;
        this.B = 0.0f;
        this.v = 0L;
        this.t = 0.0f;
        this.s = 0.0f;
        this.r = 0.0f;
        this.u.a.clear();
        lcd lcdVar = this.m;
        if (lcdVar != null) {
            lcdVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        g9b g9bVar = this.b0;
        if (g9bVar != null) {
            g9bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        sk2 sk2Var = this.a;
        sk2Var.invalidate();
        if (sk2Var.getParent() instanceof View) {
            ((View) sk2Var.getParent()).invalidate();
        }
    }

    public final void u(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y8b) obj).invalidateSelf();
        }
    }

    public final void v() {
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = p();
            this.B = this.k.I * 0.14f;
        }
        boolean z = true;
        boolean z2 = this.x != -1 || this.D || this.C > 1.001f;
        lcd lcdVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        lcdVar.r = f;
        lcdVar.s = f2;
        lcdVar.w = z;
        lcdVar.x = z2;
    }

    public final void w() {
        if (!this.h0 || this.S == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.R = ((((elapsedRealtime - this.S) * 360.0f) / 4000.0f) + this.R) % 360.0f;
        this.S = elapsedRealtime;
    }

    @Override // q8
    public final void c() {
    }

    @Override // q8
    public final void h() {
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
