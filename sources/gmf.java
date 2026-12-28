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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gmf implements o8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public xxa F;
    public ValueAnimator G;
    public boolean H;
    public final dmf I;
    public final sn J;
    public final sn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final sn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final l61 Y;
    public xxa Z;
    public final wh2 a;
    public float a0;
    public final wie b;
    public xxa b0;
    public float c0;
    public emf d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final qof k;
    public qo1 k0;
    public final pa9 l;
    public ucc l0;
    public fmf m;
    public boolean m0;
    public boolean n;
    public qfe n0;
    public boolean o;
    public qfe o0;
    public float p;
    public qfe p0;
    public float q;
    public qfe q0;
    public float r;
    public boolean r0;
    public float s;
    public vh2 s0;
    public float t;
    public int t0;
    public final fm u0;
    public long v;
    public int v0;
    public final sn w0;
    public final bmf x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final prf u = new prf();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public gmf(wh2 wh2Var, wie wieVar) {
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
        this.u0 = new fm(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new bmf();
        this.a = wh2Var;
        this.b = wieVar;
        this.i = wh2Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = wh2Var.getContext();
        qof qofVar = qof.K;
        if (qofVar == null) {
            qofVar = new qof(context.getApplicationContext());
            qof.K = qofVar;
        }
        this.k = qofVar;
        pa9 pa9Var = new pa9(R.raw.wallet_diamond_white, nm.M(42.0f), nm.M(42.0f), false, null);
        this.l = pa9Var;
        pa9Var.N(wh2Var);
        pa9Var.G(0);
        byte b = 2;
        wh2Var.addOnAttachStateChangeListener(new vn0(this, wh2Var, b));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(nm.O(1.0f));
        vh2 vh2Var = new vh2(wh2Var, b);
        h63 h63Var = h63.h;
        this.Q = new sn(1.0f, vh2Var, 0L, 180L, h63Var);
        this.K = new sn(new vh2(wh2Var, b), 320L, h63Var, 0);
        this.J = new sn(new vh2(wh2Var, b), 320L, h63Var, 0);
        dmf dmfVar = new dmf(wh2Var, wh2Var);
        this.I = dmfVar;
        dmfVar.y = -1;
        t45.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(nm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(nm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, nm.M(48.0f), nm.M(48.0f), new int[]{16777215, aje.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-nm.M(10.0f), 0.0f, nm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        l61 l61Var = new l61(wh2Var);
        this.Y = l61Var;
        l61Var.f = new cmf(this, (byte) 0);
        this.w0 = new sn(1.0f, new vh2(wh2Var, b), 0L, 400L, h63Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            xxa xxaVar = new xxa(new op4(this.C));
            this.F = xxaVar;
            yxa yxaVar = new yxa(f);
            yxaVar.a(0.55f);
            yxaVar.b(280.0f);
            xxaVar.m = yxaVar;
            this.F.f(0.001f);
            this.F.b(new amf(this, (byte) 0));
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
    @Override // o8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        float f2;
        Path.Direction direction;
        pa9 pa9Var;
        prf prfVar;
        boolean z;
        qfe qfeVar;
        Canvas canvas2;
        emf emfVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        float f6;
        long j;
        float f7;
        dmf dmfVar;
        fmf fmfVar;
        canvas.save();
        l61 l61Var = this.Y;
        float A = emb.A(this.c0, 0.012f, 1.0f, l61Var.a(0.025f) * this.a0);
        float B = emb.B(this.c0, 0.04f, 1.0f, l61Var.a(0.025f) * this.a0);
        float M = nm.M(4.0f) * this.c0;
        m(canvas, 0.0f, 0.0f);
        float M2 = nm.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, getWidth() - M2, nm.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        wh2 wh2Var = this.a;
        qof qofVar = this.k;
        if (!quickReject) {
            Handler handler = qofVar.d;
            Sensor sensor = qofVar.b;
            if (sensor != null && wh2Var.isAttachedToWindow() && wh2Var.isShown() && wh2Var.getWindowVisibility() == 0) {
                f2 = 4.0f;
                qofVar.e.put(wh2Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!qofVar.r) {
                    qofVar.s = false;
                    boolean registerListener = qofVar.a.registerListener(qofVar, sensor, 1, handler);
                    qofVar.r = registerListener;
                    if (registerListener) {
                        f = A;
                        handler.postDelayed(qofVar.J, 250L);
                        this.j.rewind();
                        Path path = this.j;
                        float M3 = nm.M(16.0f);
                        float M4 = nm.M(16.0f);
                        direction = Path.Direction.CW;
                        path.addRoundRect(rectF, M3, M4, direction);
                        canvas.save();
                        canvas.clipPath(this.j);
                        canvas.translate((nm.M(10.0f) * qofVar.H) + rectF.centerX(), (nm.M(8.0f) * qofVar.I) + rectF.centerY());
                        w();
                        canvas.rotate((qofVar.I * 6.0f) + (qofVar.H * 14.0f) + this.R);
                        float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + nm.M(16.0f);
                        Drawable drawable = this.i;
                        int max = Math.max(1, drawable.getIntrinsicWidth());
                        int max2 = Math.max(1, drawable.getIntrinsicHeight());
                        float min = hypot / Math.min(max, max2);
                        int ceil = (int) Math.ceil(max * min);
                        int ceil2 = (int) Math.ceil(max2 * min);
                        float f8 = this.w0.f(false, 1.0f);
                        drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                        drawable.draw(canvas);
                        this.t0 = f8 < 1.0f ? ro2.f(f8, -10624001, -10624001) : -10624001;
                        canvas.restore();
                        int M5 = nm.M(42.0f);
                        float f9 = M5 / 2.0f;
                        int round = Math.round(rectF.centerX() - f9);
                        float j2 = du2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                        float M6 = rectF.top + nm.M(8.0f);
                        int round2 = Math.round((((rectF.centerY() - f9) - M6) * j2) + M6);
                        int i = round + M5;
                        int i2 = M5 + round2;
                        pa9Var = this.l;
                        pa9Var.setBounds(round, round2, i, i2);
                        boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                        Rect bounds = pa9Var.getBounds();
                        Rect rect = this.w;
                        rect.set(bounds);
                        prfVar = this.u;
                        if (prfVar.d()) {
                            canvas.save();
                            canvas.clipPath(this.j);
                            canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                            prfVar.c(canvas);
                            canvas.restore();
                            wh2Var.postInvalidateOnAnimation();
                        }
                        v();
                        if (this.m != null) {
                            float exactCenterX = ((rect.exactCenterX() - (getWidth() / 2.0f)) * f) + (getWidth() / 2.0f);
                            float z3 = rh4.z(rect.exactCenterY(), nm.M(70.0f), B, M + nm.M(70.0f));
                            this.m.setTranslationX((this.p + exactCenterX) - f9);
                            this.m.setTranslationY((this.q + z3) - f9);
                            this.m.setScaleX(this.C * f);
                            this.m.setScaleY(B * this.C);
                        }
                        z = quickReject2 && (fmfVar = this.m) != null && fmfVar.n;
                        if (z) {
                            pa9Var.stop();
                            this.H = false;
                        } else if (!this.H && !quickReject2) {
                            this.H = true;
                            pa9Var.P(true, 0.0f);
                            pa9Var.start();
                        }
                        if (!z && !this.E) {
                            pa9Var.draw(canvas);
                        }
                        qfeVar = this.n0;
                        if (qfeVar != null) {
                            float j3 = qfeVar.j();
                            float width = rectF.width() - nm.M(16.0f);
                            float f10 = j3 > width ? width / j3 : 1.0f;
                            float M7 = rectF.top + nm.M(55.0f) + (this.n0.h() / 2.0f);
                            canvas.save();
                            canvas.scale(f10, f10, rectF.centerX(), M7);
                            this.n0.c(rectF.centerX() - (j3 / 2.0f), M7, 1.0f, -1, canvas);
                            canvas.restore();
                        }
                        if (this.o0 != null) {
                            float width2 = (getWidth() - this.o0.j()) / 2.0f;
                            float M8 = (rectF.bottom - nm.M(7.0f)) - this.o0.h();
                            qfe qfeVar2 = this.p0;
                            if (qfeVar2 != null) {
                                qfeVar2.c((getWidth() - this.p0.j()) / 2.0f, (M8 - nm.M(f2)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                            }
                            this.o0.c(width2, M8 + nm.M(1.0f), 1.0f, 268435455, canvas);
                            this.o0.c(width2, M8, 1.0f, f8 < 1.0f ? ro2.f(f8, -16693808, -16693808) : -16693808, canvas);
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                        }
                        emfVar = this.d0;
                        if (emfVar != null && !emfVar.c()) {
                            if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                                this.d0.a();
                                this.f0 = true;
                            }
                            float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                            RectF rectF2 = this.g;
                            rectF2.set(rectF);
                            rectF2.inset(strokeWidth, strokeWidth);
                            float max3 = Math.max(0.0f, nm.M(16.0f) - strokeWidth);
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
                        sn snVar = this.K;
                        f3 = snVar.f(false, f11);
                        z2 = this.h0;
                        wie wieVar = this.b;
                        if (!z2 || this.i0 || z4) {
                            f4 = 255.0f;
                        } else {
                            boolean z5 = this.y0;
                            sn snVar2 = this.J;
                            if (z5) {
                                f6 = 1.0f;
                                if (snVar2.c >= 1.0f) {
                                    this.U = aje.u0(aje.k7, wieVar);
                                }
                            } else {
                                f6 = 1.0f;
                            }
                            float f12 = snVar2.f(false, f6);
                            int f13 = f12 >= f6 ? this.U : ro2.f(f12, this.T, this.U);
                            this.V = f13;
                            dmf dmfVar2 = this.I;
                            dmfVar2.f(f13);
                            f4 = 255.0f;
                            dmfVar2.setBounds(((int) rectF.right) - nm.M(46.0f), ((int) rectF.top) - nm.M(2.0f), nm.M(2.0f) + ((int) rectF.right), nm.M(46.0f) + ((int) rectF.top));
                            canvas2.save();
                            if (f3 < 1.0f) {
                                float exactCenterX2 = dmfVar2.getBounds().exactCenterX();
                                f7 = 48.0f;
                                float exactCenterY = dmfVar2.getBounds().exactCenterY();
                                float M9 = nm.M(48.0f) * 0.70710677f * f3;
                                canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                                j = 0;
                                canvas2.clipRect(exactCenterX2 - M9, exactCenterY - nm.M(48.0f), M9 + exactCenterX2, nm.M(48.0f) + exactCenterY);
                                canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                            } else {
                                j = 0;
                                f7 = 48.0f;
                            }
                            dmfVar2.draw(canvas2);
                            float f14 = this.U == -15352320 ? f12 : this.T == -15352320 ? 1.0f - f12 : 0.0f;
                            if (f14 > 0.0f) {
                                Rect bounds2 = dmfVar2.getBounds();
                                canvas2.save();
                                canvas2.translate(bounds2.right - nm.M(f7), bounds2.top);
                                canvas2.clipPath(this.W);
                                Paint paint = this.X;
                                paint.setAlpha((int) (f14 * 255.0f));
                                canvas2.drawPath(this.W, paint);
                                canvas2.restore();
                            }
                            if (f3 < 1.0f || snVar.i) {
                                this.M = true;
                                this.N = 0L;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (this.M) {
                                    this.M = false;
                                    dmfVar = dmfVar2;
                                    this.N = elapsedRealtime + 500;
                                    wh2Var.postInvalidateDelayed(500L);
                                } else {
                                    dmfVar = dmfVar2;
                                }
                                long j4 = this.N;
                                if (j4 != j && elapsedRealtime >= j4) {
                                    float f15 = (elapsedRealtime - j4) / 600.0f;
                                    if (f15 >= 1.0f) {
                                        this.N = j;
                                    } else {
                                        Rect bounds3 = dmfVar.getBounds();
                                        canvas2.save();
                                        canvas2.translate(bounds3.right - nm.M(f7), bounds3.top);
                                        canvas2.clipPath(this.W);
                                        canvas2.rotate(45.0f);
                                        float M10 = nm.M(10.0f);
                                        float f16 = -M10;
                                        canvas2.translate(mq1.g(M10, 2.0f, nm.M(f7) * 1.4142135f, f15, f16), 0.0f);
                                        canvas2.drawRect(f16, -nm.M(f7), M10, nm.M(f7), this.L);
                                        canvas2.restore();
                                        wh2Var.postInvalidateOnAnimation();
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
                            float O = rectF.right - nm.O(15.5f);
                            float O2 = nm.O(15.5f) + rectF.top;
                            canvas2.drawCircle(O, O2, nm.O(5.0f), paint2);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                            float f17 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                            canvas2.save();
                            canvas2.rotate(f17, O, O2);
                            canvas2.drawLine(O, O2, O, O2 - nm.O(f2), paint2);
                            canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f17, O, O2);
                            canvas2.drawLine(O, O2, nm.O(2.5f) + O, O2, paint2);
                            canvas2.restore();
                            wh2Var.postInvalidateOnAnimation();
                        }
                        if (this.q0 != null) {
                            int u0 = aje.h1(wieVar) ? aje.u0(aje.za, wieVar) : -1;
                            ucc uccVar = this.l0;
                            if ((uccVar.comment_encrypted || uccVar.comment_encrypted_preparing) && !this.m0) {
                                canvas2.save();
                                canvas2.translate((getWidth() - this.q0.j()) / 2.0f, nm.M(143.0f));
                                ArrayList arrayList = this.c;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    pxa pxaVar = (pxa) obj;
                                    pxaVar.h(u0);
                                    pxaVar.draw(canvas2);
                                }
                                canvas2.restore();
                            } else {
                                this.q0.c((getWidth() - this.q0.j()) / 2.0f, nm.M(143.0f), 1.0f, u0, canvas);
                            }
                        }
                        canvas.restore();
                    }
                }
                f = A;
                this.j.rewind();
                Path path2 = this.j;
                float M32 = nm.M(16.0f);
                float M42 = nm.M(16.0f);
                direction = Path.Direction.CW;
                path2.addRoundRect(rectF, M32, M42, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((nm.M(10.0f) * qofVar.H) + rectF.centerX(), (nm.M(8.0f) * qofVar.I) + rectF.centerY());
                w();
                canvas.rotate((qofVar.I * 6.0f) + (qofVar.H * 14.0f) + this.R);
                float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + nm.M(16.0f);
                Drawable drawable2 = this.i;
                int max4 = Math.max(1, drawable2.getIntrinsicWidth());
                int max22 = Math.max(1, drawable2.getIntrinsicHeight());
                float min2 = hypot2 / Math.min(max4, max22);
                int ceil3 = (int) Math.ceil(max4 * min2);
                int ceil22 = (int) Math.ceil(max22 * min2);
                float f82 = this.w0.f(false, 1.0f);
                drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
                drawable2.draw(canvas);
                this.t0 = f82 < 1.0f ? ro2.f(f82, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M52 = nm.M(42.0f);
                float f92 = M52 / 2.0f;
                int round4 = Math.round(rectF.centerX() - f92);
                float j22 = du2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M62 = rectF.top + nm.M(8.0f);
                int round22 = Math.round((((rectF.centerY() - f92) - M62) * j22) + M62);
                int i4 = round4 + M52;
                int i22 = M52 + round22;
                pa9Var = this.l;
                pa9Var.setBounds(round4, round22, i4, i22);
                boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
                Rect bounds4 = pa9Var.getBounds();
                Rect rect2 = this.w;
                rect2.set(bounds4);
                prfVar = this.u;
                if (prfVar.d()) {
                }
                v();
                if (this.m != null) {
                }
                if (quickReject22) {
                }
                if (z) {
                }
                if (!z) {
                    pa9Var.draw(canvas);
                }
                qfeVar = this.n0;
                if (qfeVar != null) {
                }
                if (this.o0 != null) {
                }
                emfVar = this.d0;
                if (emfVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = true;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, nm.M(16.0f) - strokeWidth2);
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
                sn snVar3 = this.K;
                f3 = snVar3.f(false, f11);
                z2 = this.h0;
                wie wieVar2 = this.b;
                if (z2) {
                }
                f4 = 255.0f;
                f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - f3) * f5 * f4);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - nm.O(15.5f);
                    float O22 = nm.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, nm.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f172 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f172, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - nm.O(f2), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f172, O3, O22);
                    canvas2.drawLine(O3, O22, nm.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    wh2Var.postInvalidateOnAnimation();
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
        float M322 = nm.M(16.0f);
        float M422 = nm.M(16.0f);
        direction = Path.Direction.CW;
        path22.addRoundRect(rectF, M322, M422, direction);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((nm.M(10.0f) * qofVar.H) + rectF.centerX(), (nm.M(8.0f) * qofVar.I) + rectF.centerY());
        w();
        canvas.rotate((qofVar.I * 6.0f) + (qofVar.H * 14.0f) + this.R);
        float hypot22 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + nm.M(16.0f);
        Drawable drawable22 = this.i;
        int max42 = Math.max(1, drawable22.getIntrinsicWidth());
        int max222 = Math.max(1, drawable22.getIntrinsicHeight());
        float min22 = hypot22 / Math.min(max42, max222);
        int ceil32 = (int) Math.ceil(max42 * min22);
        int ceil222 = (int) Math.ceil(max222 * min22);
        float f822 = this.w0.f(false, 1.0f);
        drawable22.setBounds(-ceil32, -ceil222, ceil32, ceil222);
        drawable22.draw(canvas);
        this.t0 = f822 < 1.0f ? ro2.f(f822, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M522 = nm.M(42.0f);
        float f922 = M522 / 2.0f;
        int round42 = Math.round(rectF.centerX() - f922);
        float j222 = du2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M622 = rectF.top + nm.M(8.0f);
        int round222 = Math.round((((rectF.centerY() - f922) - M622) * j222) + M622);
        int i42 = round42 + M522;
        int i222 = M522 + round222;
        pa9Var = this.l;
        pa9Var.setBounds(round42, round222, i42, i222);
        boolean quickReject222 = canvas.quickReject(round42, round222, i42, i222, edgeType);
        Rect bounds42 = pa9Var.getBounds();
        Rect rect22 = this.w;
        rect22.set(bounds42);
        prfVar = this.u;
        if (prfVar.d()) {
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
        qfeVar = this.n0;
        if (qfeVar != null) {
        }
        if (this.o0 != null) {
        }
        emfVar = this.d0;
        if (emfVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 == null) {
        }
        if (this.h0) {
        }
        sn snVar32 = this.K;
        f3 = snVar32.f(false, f11);
        z2 = this.h0;
        wie wieVar22 = this.b;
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

    @Override // o8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // o8
    public final float f(int i) {
        return nm.M(11.0f) + i;
    }

    @Override // o8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        vh2 vh2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        l61 l61Var = this.Y;
        wh2 wh2Var = this.a;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            fmf fmfVar = this.m;
            if (fmfVar != null && fmfVar.n) {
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
                    l61Var.c(false);
                    if (wh2Var.getParent() != null) {
                        wh2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / nm.p;
                    this.A = rh4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = rh4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    wh2Var.invalidate();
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
        float M = nm.M(4.0f);
        boolean z2 = x >= M && x <= getWidth() - M && y >= M && y <= ((float) nm.M(140.0f)) - M;
        qfe qfeVar = this.q0;
        ArrayList arrayList = this.c;
        if (qfeVar != null) {
            ucc uccVar = this.l0;
            if ((uccVar.comment_encrypted || uccVar.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - nm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((pxa) obj).getBounds().contains((int) width, (int) M2)) {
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
            l61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                l61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z4 = this.r0;
            boolean z5 = motionEvent.getAction() == 1 && z4 && z3;
            this.r0 = false;
            l61Var.c(false);
            if (z5 && z) {
                ucc uccVar2 = this.l0;
                if (uccVar2.comment_encrypted_preparing) {
                    this.m0 = true;
                    qfe qfeVar2 = this.q0;
                    qfeVar2.p(nz3.m(uccVar2.comment, qfeVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    wh2Var.requestLayout();
                    wh2Var.invalidate();
                    return z4;
                }
            }
            if (z5 && (vh2Var = this.s0) != null) {
                vh2Var.run();
            }
            return z4;
        }
        return this.r0;
    }

    @Override // o8
    public final float getHeight() {
        return this.q0 == null ? nm.M(140.0f) : nm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override // o8
    public final float getWidth() {
        return nm.M(206.0f);
    }

    @Override // o8
    public final boolean i() {
        return false;
    }

    @Override // o8
    public final int j() {
        return nm.M(8.0f);
    }

    @Override // o8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        wh2 wh2Var = this.a;
        if (wh2Var.isShown()) {
            nm.c4(wh2Var);
        }
        xxa xxaVar = this.Z;
        if (xxaVar != null) {
            xxaVar.d();
        }
        xxa xxaVar2 = new xxa(new op4(this.a0));
        this.Z = xxaVar2;
        yxa yxaVar = new yxa(1.0f);
        yxaVar.a(0.55f);
        yxaVar.b(280.0f);
        xxaVar2.m = yxaVar;
        this.Z.f(0.001f);
        xxa xxaVar3 = this.Z;
        xxaVar3.a = -3.0f;
        xxaVar3.b(new amf(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, nm.M(4.0f) * this.c0);
        l61 l61Var = this.Y;
        canvas.scale(emb.A(this.c0, 0.012f, 1.0f, l61Var.a(0.025f) * this.a0), emb.B(this.c0, 0.04f, 1.0f, l61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + nm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        emf emfVar = new emf(this, this.b);
        this.d0 = emfVar;
        emfVar.h(4969977, aje.q1(0.125f, -11807239), 4969977, aje.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(nm.O(2.0f));
        emf emfVar2 = this.d0;
        emfVar2.t = 2.0f;
        emfVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            sn snVar = this.K;
            if (snVar.i) {
                this.M = false;
                this.N = 0L;
            }
            snVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            qo1 qo1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (qo1Var != null) {
                nm.i3(qo1Var, 1L);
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
        fmf fmfVar = this.m;
        if (fmfVar != null) {
            fmfVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        wh2 wh2Var = this.a;
        if (wh2Var.getParent() != null) {
            wh2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(h63.h);
        this.G.addUpdateListener(new iz1(this, IEEEremainder, IEEEremainder2, (byte) 9));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            wh2 wh2Var = this.a;
            if (wh2Var.getParent() != null) {
                wh2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        xxa xxaVar = this.F;
        if (xxaVar != null) {
            xxaVar.d();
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
        fmf fmfVar = this.m;
        if (fmfVar != null) {
            fmfVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        xxa xxaVar = this.b0;
        if (xxaVar != null) {
            xxaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        wh2 wh2Var = this.a;
        wh2Var.invalidate();
        if (wh2Var.getParent() instanceof View) {
            ((View) wh2Var.getParent()).invalidate();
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
            ((pxa) obj).invalidateSelf();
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
        fmf fmfVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        fmfVar.r = f;
        fmfVar.s = f2;
        fmfVar.w = z;
        fmfVar.x = z2;
    }

    public final void w() {
        if (!this.h0 || this.S == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.R = ((((elapsedRealtime - this.S) * 360.0f) / 4000.0f) + this.R) % 360.0f;
        this.S = elapsedRealtime;
    }

    @Override // o8
    public final void c() {
    }

    @Override // o8
    public final void h() {
    }

    @Override // o8
    public final void e(Canvas canvas) {
    }
}
