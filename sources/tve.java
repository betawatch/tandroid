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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tve implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public z8b F;
    public ValueAnimator G;
    public boolean H;
    public final qve I;
    public final go J;
    public final go K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final go Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final p71 Y;
    public z8b Z;
    public final jk2 a;
    public float a0;
    public final krd b;
    public z8b b0;
    public float c0;
    public rve d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final eye k;
    public bq1 k0;
    public final qj9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public sve m;
    public boolean m0;
    public boolean n;
    public eod n0;
    public boolean o;
    public eod o0;
    public float p;
    public eod p0;
    public float q;
    public eod q0;
    public float r;
    public boolean r0;
    public float s;
    public ik2 s0;
    public float t;
    public int t0;
    public final sm u0;
    public long v;
    public int v0;
    public final go w0;
    public final ove x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final e1f u = new e1f();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public tve(jk2 jk2Var, krd krdVar) {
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
        this.u0 = new sm(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new ove();
        this.a = jk2Var;
        this.b = krdVar;
        this.i = jk2Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = jk2Var.getContext();
        eye eyeVar = eye.K;
        if (eyeVar == null) {
            eyeVar = new eye(context.getApplicationContext());
            eye.K = eyeVar;
        }
        this.k = eyeVar;
        qj9 qj9Var = new qj9(R.raw.wallet_diamond_white, an.M(42.0f), an.M(42.0f), false, null);
        this.l = qj9Var;
        qj9Var.N(jk2Var);
        qj9Var.G(0);
        byte b = 2;
        jk2Var.addOnAttachStateChangeListener(new ro0(this, jk2Var, b));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(an.O(1.0f));
        ik2 ik2Var = new ik2(jk2Var, b);
        d93 d93Var = d93.h;
        this.Q = new go(1.0f, ik2Var, 0L, 180L, d93Var);
        this.K = new go(new ik2(jk2Var, b), 320L, d93Var, 0);
        this.J = new go(new ik2(jk2Var, b), 320L, d93Var, 0);
        qve qveVar = new qve(jk2Var, jk2Var);
        this.I = qveVar;
        qveVar.y = -1;
        u85.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(an.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(an.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, an.M(48.0f), an.M(48.0f), new int[]{16777215, ord.q1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-an.M(10.0f), 0.0f, an.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        p71 p71Var = new p71(jk2Var);
        this.Y = p71Var;
        p71Var.f = new pve(this, (byte) 0);
        this.w0 = new go(1.0f, new ik2(jk2Var, b), 0L, 400L, d93Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            z8b z8bVar = new z8b(new mt4(this.C));
            this.F = z8bVar;
            a9b a9bVar = new a9b(f);
            a9bVar.a(0.55f);
            a9bVar.b(280.0f);
            z8bVar.m = a9bVar;
            this.F.f(0.001f);
            this.F.b(new nve(this, (byte) 0));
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
        qj9 qj9Var;
        e1f e1fVar;
        boolean z;
        eod eodVar;
        Canvas canvas2;
        rve rveVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        float f6;
        long j;
        float f7;
        qve qveVar;
        sve sveVar;
        canvas.save();
        p71 p71Var = this.Y;
        float A = ayb.A(this.c0, 0.012f, 1.0f, p71Var.a(0.025f) * this.a0);
        float B = ayb.B(this.c0, 0.04f, 1.0f, p71Var.a(0.025f) * this.a0);
        float M = an.M(4.0f) * this.c0;
        m(canvas, 0.0f, 0.0f);
        float M2 = an.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, getWidth() - M2, an.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        jk2 jk2Var = this.a;
        eye eyeVar = this.k;
        if (!quickReject) {
            Handler handler = eyeVar.d;
            Sensor sensor = eyeVar.b;
            if (sensor != null && jk2Var.isAttachedToWindow() && jk2Var.isShown() && jk2Var.getWindowVisibility() == 0) {
                f2 = 4.0f;
                eyeVar.e.put(jk2Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!eyeVar.r) {
                    eyeVar.s = false;
                    boolean registerListener = eyeVar.a.registerListener(eyeVar, sensor, 1, handler);
                    eyeVar.r = registerListener;
                    if (registerListener) {
                        f = A;
                        handler.postDelayed(eyeVar.J, 250L);
                        this.j.rewind();
                        Path path = this.j;
                        float M3 = an.M(16.0f);
                        float M4 = an.M(16.0f);
                        direction = Path.Direction.CW;
                        path.addRoundRect(rectF, M3, M4, direction);
                        canvas.save();
                        canvas.clipPath(this.j);
                        canvas.translate((an.M(10.0f) * eyeVar.H) + rectF.centerX(), (an.M(8.0f) * eyeVar.I) + rectF.centerY());
                        w();
                        canvas.rotate((eyeVar.I * 6.0f) + (eyeVar.H * 14.0f) + this.R);
                        float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + an.M(16.0f);
                        Drawable drawable = this.i;
                        int max = Math.max(1, drawable.getIntrinsicWidth());
                        int max2 = Math.max(1, drawable.getIntrinsicHeight());
                        float min = hypot / Math.min(max, max2);
                        int ceil = (int) Math.ceil(max * min);
                        int ceil2 = (int) Math.ceil(max2 * min);
                        float f8 = this.w0.f(false, 1.0f);
                        drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                        drawable.draw(canvas);
                        this.t0 = f8 < 1.0f ? gr2.f(f8, -10624001, -10624001) : -10624001;
                        canvas.restore();
                        int M5 = an.M(42.0f);
                        float f9 = M5 / 2.0f;
                        int round = Math.round(rectF.centerX() - f9);
                        float j2 = sw2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                        float M6 = rectF.top + an.M(8.0f);
                        int round2 = Math.round((((rectF.centerY() - f9) - M6) * j2) + M6);
                        int i = round + M5;
                        int i2 = M5 + round2;
                        qj9Var = this.l;
                        qj9Var.setBounds(round, round2, i, i2);
                        boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                        Rect bounds = qj9Var.getBounds();
                        Rect rect = this.w;
                        rect.set(bounds);
                        e1fVar = this.u;
                        if (e1fVar.d()) {
                            canvas.save();
                            canvas.clipPath(this.j);
                            canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                            e1fVar.c(canvas);
                            canvas.restore();
                            jk2Var.postInvalidateOnAnimation();
                        }
                        v();
                        if (this.m != null) {
                            float exactCenterX = ((rect.exactCenterX() - (getWidth() / 2.0f)) * f) + (getWidth() / 2.0f);
                            float z3 = kl4.z(rect.exactCenterY(), an.M(70.0f), B, M + an.M(70.0f));
                            this.m.setTranslationX((this.p + exactCenterX) - f9);
                            this.m.setTranslationY((this.q + z3) - f9);
                            this.m.setScaleX(this.C * f);
                            this.m.setScaleY(B * this.C);
                        }
                        z = quickReject2 && (sveVar = this.m) != null && sveVar.n;
                        if (z) {
                            qj9Var.stop();
                            this.H = false;
                        } else if (!this.H && !quickReject2) {
                            this.H = true;
                            qj9Var.P(true, 0.0f);
                            qj9Var.start();
                        }
                        if (!z && !this.E) {
                            qj9Var.draw(canvas);
                        }
                        eodVar = this.n0;
                        if (eodVar != null) {
                            float j3 = eodVar.j();
                            float width = rectF.width() - an.M(16.0f);
                            float f10 = j3 > width ? width / j3 : 1.0f;
                            float M7 = rectF.top + an.M(55.0f) + (this.n0.h() / 2.0f);
                            canvas.save();
                            canvas.scale(f10, f10, rectF.centerX(), M7);
                            this.n0.c(rectF.centerX() - (j3 / 2.0f), M7, 1.0f, -1, canvas);
                            canvas.restore();
                        }
                        if (this.o0 != null) {
                            float width2 = (getWidth() - this.o0.j()) / 2.0f;
                            float M8 = (rectF.bottom - an.M(7.0f)) - this.o0.h();
                            eod eodVar2 = this.p0;
                            if (eodVar2 != null) {
                                eodVar2.c((getWidth() - this.p0.j()) / 2.0f, (M8 - an.M(f2)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                            }
                            this.o0.c(width2, M8 + an.M(1.0f), 1.0f, 268435455, canvas);
                            this.o0.c(width2, M8, 1.0f, f8 < 1.0f ? gr2.f(f8, -16693808, -16693808) : -16693808, canvas);
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                        }
                        rveVar = this.d0;
                        if (rveVar != null && !rveVar.c()) {
                            if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                                this.d0.a();
                                this.f0 = true;
                            }
                            float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                            RectF rectF2 = this.g;
                            rectF2.set(rectF);
                            rectF2.inset(strokeWidth, strokeWidth);
                            float max3 = Math.max(0.0f, an.M(16.0f) - strokeWidth);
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
                        go goVar = this.K;
                        f3 = goVar.f(false, f11);
                        z2 = this.h0;
                        krd krdVar = this.b;
                        if (!z2 || this.i0 || z4) {
                            f4 = 255.0f;
                        } else {
                            boolean z5 = this.y0;
                            go goVar2 = this.J;
                            if (z5) {
                                f6 = 1.0f;
                                if (goVar2.c >= 1.0f) {
                                    this.U = ord.u0(ord.k7, krdVar);
                                }
                            } else {
                                f6 = 1.0f;
                            }
                            float f12 = goVar2.f(false, f6);
                            int f13 = f12 >= f6 ? this.U : gr2.f(f12, this.T, this.U);
                            this.V = f13;
                            qve qveVar2 = this.I;
                            qveVar2.f(f13);
                            f4 = 255.0f;
                            qveVar2.setBounds(((int) rectF.right) - an.M(46.0f), ((int) rectF.top) - an.M(2.0f), an.M(2.0f) + ((int) rectF.right), an.M(46.0f) + ((int) rectF.top));
                            canvas2.save();
                            if (f3 < 1.0f) {
                                float exactCenterX2 = qveVar2.getBounds().exactCenterX();
                                f7 = 48.0f;
                                float exactCenterY = qveVar2.getBounds().exactCenterY();
                                float M9 = an.M(48.0f) * 0.70710677f * f3;
                                canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                                j = 0;
                                canvas2.clipRect(exactCenterX2 - M9, exactCenterY - an.M(48.0f), M9 + exactCenterX2, an.M(48.0f) + exactCenterY);
                                canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                            } else {
                                j = 0;
                                f7 = 48.0f;
                            }
                            qveVar2.draw(canvas2);
                            float f14 = this.U == -15352320 ? f12 : this.T == -15352320 ? 1.0f - f12 : 0.0f;
                            if (f14 > 0.0f) {
                                Rect bounds2 = qveVar2.getBounds();
                                canvas2.save();
                                canvas2.translate(bounds2.right - an.M(f7), bounds2.top);
                                canvas2.clipPath(this.W);
                                Paint paint = this.X;
                                paint.setAlpha((int) (f14 * 255.0f));
                                canvas2.drawPath(this.W, paint);
                                canvas2.restore();
                            }
                            if (f3 < 1.0f || goVar.i) {
                                this.M = true;
                                this.N = 0L;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (this.M) {
                                    this.M = false;
                                    qveVar = qveVar2;
                                    this.N = elapsedRealtime + 500;
                                    jk2Var.postInvalidateDelayed(500L);
                                } else {
                                    qveVar = qveVar2;
                                }
                                long j4 = this.N;
                                if (j4 != j && elapsedRealtime >= j4) {
                                    float f15 = (elapsedRealtime - j4) / 600.0f;
                                    if (f15 >= 1.0f) {
                                        this.N = j;
                                    } else {
                                        Rect bounds3 = qveVar.getBounds();
                                        canvas2.save();
                                        canvas2.translate(bounds3.right - an.M(f7), bounds3.top);
                                        canvas2.clipPath(this.W);
                                        canvas2.rotate(45.0f);
                                        float M10 = an.M(10.0f);
                                        float f16 = -M10;
                                        canvas2.translate(xr1.g(M10, 2.0f, an.M(f7) * 1.4142135f, f15, f16), 0.0f);
                                        canvas2.drawRect(f16, -an.M(f7), M10, an.M(f7), this.L);
                                        canvas2.restore();
                                        jk2Var.postInvalidateOnAnimation();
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
                            float O = rectF.right - an.O(15.5f);
                            float O2 = an.O(15.5f) + rectF.top;
                            canvas2.drawCircle(O, O2, an.O(5.0f), paint2);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                            float f17 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                            canvas2.save();
                            canvas2.rotate(f17, O, O2);
                            canvas2.drawLine(O, O2, O, O2 - an.O(f2), paint2);
                            canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f17, O, O2);
                            canvas2.drawLine(O, O2, an.O(2.5f) + O, O2, paint2);
                            canvas2.restore();
                            jk2Var.postInvalidateOnAnimation();
                        }
                        if (this.q0 != null) {
                            int u0 = ord.h1(krdVar) ? ord.u0(ord.za, krdVar) : -1;
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                                canvas2.save();
                                canvas2.translate((getWidth() - this.q0.j()) / 2.0f, an.M(143.0f));
                                ArrayList arrayList = this.c;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    r8b r8bVar = (r8b) obj;
                                    r8bVar.h(u0);
                                    r8bVar.draw(canvas2);
                                }
                                canvas2.restore();
                            } else {
                                this.q0.c((getWidth() - this.q0.j()) / 2.0f, an.M(143.0f), 1.0f, u0, canvas);
                            }
                        }
                        canvas.restore();
                    }
                }
                f = A;
                this.j.rewind();
                Path path2 = this.j;
                float M32 = an.M(16.0f);
                float M42 = an.M(16.0f);
                direction = Path.Direction.CW;
                path2.addRoundRect(rectF, M32, M42, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((an.M(10.0f) * eyeVar.H) + rectF.centerX(), (an.M(8.0f) * eyeVar.I) + rectF.centerY());
                w();
                canvas.rotate((eyeVar.I * 6.0f) + (eyeVar.H * 14.0f) + this.R);
                float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + an.M(16.0f);
                Drawable drawable2 = this.i;
                int max4 = Math.max(1, drawable2.getIntrinsicWidth());
                int max22 = Math.max(1, drawable2.getIntrinsicHeight());
                float min2 = hypot2 / Math.min(max4, max22);
                int ceil3 = (int) Math.ceil(max4 * min2);
                int ceil22 = (int) Math.ceil(max22 * min2);
                float f82 = this.w0.f(false, 1.0f);
                drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
                drawable2.draw(canvas);
                this.t0 = f82 < 1.0f ? gr2.f(f82, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M52 = an.M(42.0f);
                float f92 = M52 / 2.0f;
                int round4 = Math.round(rectF.centerX() - f92);
                float j22 = sw2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M62 = rectF.top + an.M(8.0f);
                int round22 = Math.round((((rectF.centerY() - f92) - M62) * j22) + M62);
                int i4 = round4 + M52;
                int i22 = M52 + round22;
                qj9Var = this.l;
                qj9Var.setBounds(round4, round22, i4, i22);
                boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
                Rect bounds4 = qj9Var.getBounds();
                Rect rect2 = this.w;
                rect2.set(bounds4);
                e1fVar = this.u;
                if (e1fVar.d()) {
                }
                v();
                if (this.m != null) {
                }
                if (quickReject22) {
                }
                if (z) {
                }
                if (!z) {
                    qj9Var.draw(canvas);
                }
                eodVar = this.n0;
                if (eodVar != null) {
                }
                if (this.o0 != null) {
                }
                rveVar = this.d0;
                if (rveVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = true;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, an.M(16.0f) - strokeWidth2);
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
                go goVar3 = this.K;
                f3 = goVar3.f(false, f11);
                z2 = this.h0;
                krd krdVar2 = this.b;
                if (z2) {
                }
                f4 = 255.0f;
                f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - f3) * f5 * f4);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - an.O(15.5f);
                    float O22 = an.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, an.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f172 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f172, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - an.O(f2), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f172, O3, O22);
                    canvas2.drawLine(O3, O22, an.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    jk2Var.postInvalidateOnAnimation();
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
        float M322 = an.M(16.0f);
        float M422 = an.M(16.0f);
        direction = Path.Direction.CW;
        path22.addRoundRect(rectF, M322, M422, direction);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((an.M(10.0f) * eyeVar.H) + rectF.centerX(), (an.M(8.0f) * eyeVar.I) + rectF.centerY());
        w();
        canvas.rotate((eyeVar.I * 6.0f) + (eyeVar.H * 14.0f) + this.R);
        float hypot22 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + an.M(16.0f);
        Drawable drawable22 = this.i;
        int max42 = Math.max(1, drawable22.getIntrinsicWidth());
        int max222 = Math.max(1, drawable22.getIntrinsicHeight());
        float min22 = hypot22 / Math.min(max42, max222);
        int ceil32 = (int) Math.ceil(max42 * min22);
        int ceil222 = (int) Math.ceil(max222 * min22);
        float f822 = this.w0.f(false, 1.0f);
        drawable22.setBounds(-ceil32, -ceil222, ceil32, ceil222);
        drawable22.draw(canvas);
        this.t0 = f822 < 1.0f ? gr2.f(f822, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M522 = an.M(42.0f);
        float f922 = M522 / 2.0f;
        int round42 = Math.round(rectF.centerX() - f922);
        float j222 = sw2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M622 = rectF.top + an.M(8.0f);
        int round222 = Math.round((((rectF.centerY() - f922) - M622) * j222) + M622);
        int i42 = round42 + M522;
        int i222 = M522 + round222;
        qj9Var = this.l;
        qj9Var.setBounds(round42, round222, i42, i222);
        boolean quickReject222 = canvas.quickReject(round42, round222, i42, i222, edgeType);
        Rect bounds42 = qj9Var.getBounds();
        Rect rect22 = this.w;
        rect22.set(bounds42);
        e1fVar = this.u;
        if (e1fVar.d()) {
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
        eodVar = this.n0;
        if (eodVar != null) {
        }
        if (this.o0 != null) {
        }
        rveVar = this.d0;
        if (rveVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 == null) {
        }
        if (this.h0) {
        }
        go goVar32 = this.K;
        f3 = goVar32.f(false, f11);
        z2 = this.h0;
        krd krdVar22 = this.b;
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
        return an.M(11.0f) + i;
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        ik2 ik2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        p71 p71Var = this.Y;
        jk2 jk2Var = this.a;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            sve sveVar = this.m;
            if (sveVar != null && sveVar.n) {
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
                    p71Var.c(false);
                    if (jk2Var.getParent() != null) {
                        jk2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / an.p;
                    this.A = kl4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = kl4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    jk2Var.invalidate();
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
        float M = an.M(4.0f);
        boolean z2 = x >= M && x <= getWidth() - M && y >= M && y <= ((float) an.M(140.0f)) - M;
        eod eodVar = this.q0;
        ArrayList arrayList = this.c;
        if (eodVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - an.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((r8b) obj).getBounds().contains((int) width, (int) M2)) {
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
            p71Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                p71Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z4 = this.r0;
            boolean z5 = motionEvent.getAction() == 1 && z4 && z3;
            this.r0 = false;
            p71Var.c(false);
            if (z5 && z) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    eod eodVar2 = this.q0;
                    eodVar2.p(p24.m(tL_messageActionGramTransfer2.comment, eodVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    jk2Var.requestLayout();
                    jk2Var.invalidate();
                    return z4;
                }
            }
            if (z5 && (ik2Var = this.s0) != null) {
                ik2Var.run();
            }
            return z4;
        }
        return this.r0;
    }

    @Override // q8
    public final float getHeight() {
        return this.q0 == null ? an.M(140.0f) : an.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override // q8
    public final float getWidth() {
        return an.M(206.0f);
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return an.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        jk2 jk2Var = this.a;
        if (jk2Var.isShown()) {
            an.c4(jk2Var);
        }
        z8b z8bVar = this.Z;
        if (z8bVar != null) {
            z8bVar.d();
        }
        z8b z8bVar2 = new z8b(new mt4(this.a0));
        this.Z = z8bVar2;
        a9b a9bVar = new a9b(1.0f);
        a9bVar.a(0.55f);
        a9bVar.b(280.0f);
        z8bVar2.m = a9bVar;
        this.Z.f(0.001f);
        z8b z8bVar3 = this.Z;
        z8bVar3.a = -3.0f;
        z8bVar3.b(new nve(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, an.M(4.0f) * this.c0);
        p71 p71Var = this.Y;
        canvas.scale(ayb.A(this.c0, 0.012f, 1.0f, p71Var.a(0.025f) * this.a0), ayb.B(this.c0, 0.04f, 1.0f, p71Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + an.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        rve rveVar = new rve(this, this.b);
        this.d0 = rveVar;
        rveVar.h(4969977, ord.q1(0.125f, -11807239), 4969977, ord.q1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(an.O(2.0f));
        rve rveVar2 = this.d0;
        rveVar2.t = 2.0f;
        rveVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            go goVar = this.K;
            if (goVar.i) {
                this.M = false;
                this.N = 0L;
            }
            goVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            bq1 bq1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (bq1Var != null) {
                an.i3(bq1Var, 1L);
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
        sve sveVar = this.m;
        if (sveVar != null) {
            sveVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        jk2 jk2Var = this.a;
        if (jk2Var.getParent() != null) {
            jk2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(d93.h);
        this.G.addUpdateListener(new d12(this, IEEEremainder, IEEEremainder2, (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            jk2 jk2Var = this.a;
            if (jk2Var.getParent() != null) {
                jk2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        z8b z8bVar = this.F;
        if (z8bVar != null) {
            z8bVar.d();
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
        sve sveVar = this.m;
        if (sveVar != null) {
            sveVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        z8b z8bVar = this.b0;
        if (z8bVar != null) {
            z8bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        jk2 jk2Var = this.a;
        jk2Var.invalidate();
        if (jk2Var.getParent() instanceof View) {
            ((View) jk2Var.getParent()).invalidate();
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
            ((r8b) obj).invalidateSelf();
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
        sve sveVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        sveVar.r = f;
        sveVar.s = f2;
        sveVar.w = z;
        sveVar.x = z2;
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
