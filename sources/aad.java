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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class aad implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public j7b F;
    public ValueAnimator G;
    public boolean H;
    public final x9d I;
    public final hn J;
    public final hn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final hn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v61 Y;
    public j7b Z;
    public final oj2 a;
    public float a0;
    public final f6c b;
    public j7b b0;
    public float c0;
    public y9d d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final jcd k;
    public jp1 k0;
    public final bi9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public z9d m;
    public boolean m0;
    public boolean n;
    public y2c n0;
    public boolean o;
    public y2c o0;
    public float p;
    public y2c p0;
    public float q;
    public y2c q0;
    public float r;
    public boolean r0;
    public float s;
    public nj2 s0;
    public float t;
    public int t0;
    public final ul u0;
    public long v;
    public int v0;
    public final hn w0;
    public final v9d x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final hfd u = new hfd();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public aad(oj2 oj2Var, f6c f6cVar) {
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
        this.u0 = new ul(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new v9d();
        this.a = oj2Var;
        this.b = f6cVar;
        this.i = oj2Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = oj2Var.getContext();
        jcd jcdVar = jcd.K;
        if (jcdVar == null) {
            jcdVar = new jcd(context.getApplicationContext());
            jcd.K = jcdVar;
        }
        this.k = jcdVar;
        bi9 bi9Var = new bi9(R.raw.wallet_diamond_white, cm.M(42.0f), cm.M(42.0f), false, null);
        this.l = bi9Var;
        bi9Var.N(oj2Var);
        bi9Var.G(0);
        byte b = 2;
        oj2Var.addOnAttachStateChangeListener(new vn0(this, oj2Var, b));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cm.O(1.0f));
        nj2 nj2Var = new nj2(oj2Var, b);
        i83 i83Var = i83.h;
        this.Q = new hn(1.0f, nj2Var, 0L, 180L, i83Var);
        this.K = new hn(new nj2(oj2Var, b), 320L, i83Var, 0);
        this.J = new hn(new nj2(oj2Var, b), 320L, i83Var, 0);
        x9d x9dVar = new x9d(oj2Var, oj2Var);
        this.I = x9dVar;
        x9dVar.y = -1;
        r75.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(cm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, cm.M(48.0f), cm.M(48.0f), new int[]{16777215, j6c.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-cm.M(10.0f), 0.0f, cm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v61 v61Var = new v61(oj2Var);
        this.Y = v61Var;
        v61Var.f = new w9d(this, (byte) 0);
        this.w0 = new hn(1.0f, new nj2(oj2Var, b), 0L, 400L, i83Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            j7b j7bVar = new j7b(new ns4(this.C));
            this.F = j7bVar;
            k7b k7bVar = new k7b(f);
            k7bVar.a(0.55f);
            k7bVar.b(280.0f);
            j7bVar.m = k7bVar;
            this.F.f(0.001f);
            this.F.b(new u9d(this, (byte) 0));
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
        bi9 bi9Var;
        hfd hfdVar;
        boolean z;
        y2c y2cVar;
        Canvas canvas2;
        y9d y9dVar;
        float e;
        boolean z2;
        float f3;
        float e2;
        float f4;
        long j;
        float f5;
        x9d x9dVar;
        z9d z9dVar;
        canvas.save();
        v61 v61Var = this.Y;
        float A = cyb.A(this.c0, 0.012f, 1.0f, v61Var.a(0.025f) * this.a0);
        float B = cyb.B(this.c0, 0.04f, 1.0f, v61Var.a(0.025f) * this.a0);
        float M = cm.M(4.0f) * this.c0;
        m(canvas, 0.0f, 0.0f);
        float M2 = cm.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, getWidth() - M2, cm.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        oj2 oj2Var = this.a;
        jcd jcdVar = this.k;
        if (!quickReject) {
            Handler handler = jcdVar.d;
            Sensor sensor = jcdVar.b;
            if (sensor != null && oj2Var.isAttachedToWindow() && oj2Var.isShown() && oj2Var.getWindowVisibility() == 0) {
                f2 = 4.0f;
                jcdVar.e.put(oj2Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!jcdVar.r) {
                    jcdVar.s = false;
                    boolean registerListener = jcdVar.a.registerListener(jcdVar, sensor, 1, handler);
                    jcdVar.r = registerListener;
                    if (registerListener) {
                        f = A;
                        handler.postDelayed(jcdVar.J, 250L);
                        this.j.rewind();
                        Path path = this.j;
                        float M3 = cm.M(16.0f);
                        float M4 = cm.M(16.0f);
                        direction = Path.Direction.CW;
                        path.addRoundRect(rectF, M3, M4, direction);
                        canvas.save();
                        canvas.clipPath(this.j);
                        canvas.translate((cm.M(10.0f) * jcdVar.H) + rectF.centerX(), (cm.M(8.0f) * jcdVar.I) + rectF.centerY());
                        w();
                        canvas.rotate((jcdVar.I * 6.0f) + (jcdVar.H * 14.0f) + this.R);
                        float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cm.M(16.0f);
                        Drawable drawable = this.i;
                        int max = Math.max(1, drawable.getIntrinsicWidth());
                        int max2 = Math.max(1, drawable.getIntrinsicHeight());
                        float min = hypot / Math.min(max, max2);
                        int ceil = (int) Math.ceil(max * min);
                        int ceil2 = (int) Math.ceil(max2 * min);
                        float e3 = this.w0.e(false, 1.0f);
                        drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                        drawable.draw(canvas);
                        this.t0 = e3 < 1.0f ? lq2.f(e3, -10624001, -10624001) : -10624001;
                        canvas.restore();
                        int M5 = cm.M(42.0f);
                        float f6 = M5 / 2.0f;
                        int round = Math.round(rectF.centerX() - f6);
                        float j2 = xv2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                        float M6 = rectF.top + cm.M(8.0f);
                        int round2 = Math.round((((rectF.centerY() - f6) - M6) * j2) + M6);
                        int i = round + M5;
                        int i2 = M5 + round2;
                        bi9Var = this.l;
                        bi9Var.setBounds(round, round2, i, i2);
                        boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                        Rect bounds = bi9Var.getBounds();
                        Rect rect = this.w;
                        rect.set(bounds);
                        hfdVar = this.u;
                        if (hfdVar.d()) {
                            canvas.save();
                            canvas.clipPath(this.j);
                            canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                            hfdVar.c(canvas);
                            canvas.restore();
                            oj2Var.postInvalidateOnAnimation();
                        }
                        v();
                        if (this.m != null) {
                            float exactCenterX = ((rect.exactCenterX() - (getWidth() / 2.0f)) * f) + (getWidth() / 2.0f);
                            float z3 = nk4.z(rect.exactCenterY(), cm.M(70.0f), B, M + cm.M(70.0f));
                            this.m.setTranslationX((this.p + exactCenterX) - f6);
                            this.m.setTranslationY((this.q + z3) - f6);
                            this.m.setScaleX(this.C * f);
                            this.m.setScaleY(B * this.C);
                        }
                        z = quickReject2 && (z9dVar = this.m) != null && z9dVar.n;
                        if (z) {
                            bi9Var.stop();
                            this.H = false;
                        } else if (!this.H && !quickReject2) {
                            this.H = true;
                            bi9Var.P(true, 0.0f);
                            bi9Var.start();
                        }
                        if (!z && !this.E) {
                            bi9Var.draw(canvas);
                        }
                        y2cVar = this.n0;
                        if (y2cVar != null) {
                            float j3 = y2cVar.j();
                            float width = rectF.width() - cm.M(16.0f);
                            float f7 = j3 > width ? width / j3 : 1.0f;
                            float M7 = rectF.top + cm.M(55.0f) + (this.n0.h() / 2.0f);
                            canvas.save();
                            canvas.scale(f7, f7, rectF.centerX(), M7);
                            this.n0.c(rectF.centerX() - (j3 / 2.0f), M7, 1.0f, -1, canvas);
                            canvas.restore();
                        }
                        if (this.o0 != null) {
                            float width2 = (getWidth() - this.o0.j()) / 2.0f;
                            float M8 = (rectF.bottom - cm.M(7.0f)) - this.o0.h();
                            y2c y2cVar2 = this.p0;
                            if (y2cVar2 != null) {
                                y2cVar2.c((getWidth() - this.p0.j()) / 2.0f, (M8 - cm.M(f2)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                            }
                            this.o0.c(width2, M8 + cm.M(1.0f), 1.0f, 268435455, canvas);
                            this.o0.c(width2, M8, 1.0f, e3 < 1.0f ? lq2.f(e3, -16693808, -16693808) : -16693808, canvas);
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                        }
                        y9dVar = this.d0;
                        if (y9dVar != null && !y9dVar.c()) {
                            if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                                this.d0.a();
                                this.f0 = true;
                            }
                            float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                            RectF rectF2 = this.g;
                            rectF2.set(rectF);
                            rectF2.inset(strokeWidth, strokeWidth);
                            float max3 = Math.max(0.0f, cm.M(16.0f) - strokeWidth);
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
                        float f8 = (!this.h0 || this.i0 || z4) ? 0.0f : 1.0f;
                        hn hnVar = this.K;
                        e = hnVar.e(false, f8);
                        z2 = this.h0;
                        f6c f6cVar = this.b;
                        if (!z2 || this.i0 || z4) {
                            f3 = 255.0f;
                        } else {
                            boolean z5 = this.y0;
                            hn hnVar2 = this.J;
                            if (z5) {
                                f4 = 1.0f;
                                if (hnVar2.c >= 1.0f) {
                                    this.U = j6c.u0(j6c.k7, f6cVar);
                                }
                            } else {
                                f4 = 1.0f;
                            }
                            float e4 = hnVar2.e(false, f4);
                            int f9 = e4 >= f4 ? this.U : lq2.f(e4, this.T, this.U);
                            this.V = f9;
                            x9d x9dVar2 = this.I;
                            x9dVar2.f(f9);
                            f3 = 255.0f;
                            x9dVar2.setBounds(((int) rectF.right) - cm.M(46.0f), ((int) rectF.top) - cm.M(2.0f), cm.M(2.0f) + ((int) rectF.right), cm.M(46.0f) + ((int) rectF.top));
                            canvas2.save();
                            if (e < 1.0f) {
                                float exactCenterX2 = x9dVar2.getBounds().exactCenterX();
                                f5 = 48.0f;
                                float exactCenterY = x9dVar2.getBounds().exactCenterY();
                                float M9 = cm.M(48.0f) * 0.70710677f * e;
                                canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                                j = 0;
                                canvas2.clipRect(exactCenterX2 - M9, exactCenterY - cm.M(48.0f), M9 + exactCenterX2, cm.M(48.0f) + exactCenterY);
                                canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                            } else {
                                j = 0;
                                f5 = 48.0f;
                            }
                            x9dVar2.draw(canvas2);
                            float f10 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                            if (f10 > 0.0f) {
                                Rect bounds2 = x9dVar2.getBounds();
                                canvas2.save();
                                canvas2.translate(bounds2.right - cm.M(f5), bounds2.top);
                                canvas2.clipPath(this.W);
                                Paint paint = this.X;
                                paint.setAlpha((int) (f10 * 255.0f));
                                canvas2.drawPath(this.W, paint);
                                canvas2.restore();
                            }
                            if (e < 1.0f || hnVar.i) {
                                this.M = true;
                                this.N = 0L;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (this.M) {
                                    this.M = false;
                                    x9dVar = x9dVar2;
                                    this.N = elapsedRealtime + 500;
                                    oj2Var.postInvalidateDelayed(500L);
                                } else {
                                    x9dVar = x9dVar2;
                                }
                                long j4 = this.N;
                                if (j4 != j && elapsedRealtime >= j4) {
                                    float f11 = (elapsedRealtime - j4) / 600.0f;
                                    if (f11 >= 1.0f) {
                                        this.N = j;
                                    } else {
                                        Rect bounds3 = x9dVar.getBounds();
                                        canvas2.save();
                                        canvas2.translate(bounds3.right - cm.M(f5), bounds3.top);
                                        canvas2.clipPath(this.W);
                                        canvas2.rotate(45.0f);
                                        float M10 = cm.M(10.0f);
                                        float f12 = -M10;
                                        canvas2.translate(fr1.g(M10, 2.0f, cm.M(f5) * 1.4142135f, f11, f12), 0.0f);
                                        canvas2.drawRect(f12, -cm.M(f5), M10, cm.M(f5), this.L);
                                        canvas2.restore();
                                        oj2Var.postInvalidateOnAnimation();
                                    }
                                }
                            }
                            canvas2.restore();
                        }
                        e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                        if (this.g0 && !this.E && e < 1.0f && e2 > 0.0f) {
                            int round3 = Math.round((1.0f - e) * e2 * f3);
                            Paint paint2 = this.O;
                            paint2.setAlpha(round3);
                            float O = rectF.right - cm.O(15.5f);
                            float O2 = cm.O(15.5f) + rectF.top;
                            canvas2.drawCircle(O, O2, cm.O(5.0f), paint2);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                            float f13 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                            canvas2.save();
                            canvas2.rotate(f13, O, O2);
                            canvas2.drawLine(O, O2, O, O2 - cm.O(f2), paint2);
                            canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f13, O, O2);
                            canvas2.drawLine(O, O2, cm.O(2.5f) + O, O2, paint2);
                            canvas2.restore();
                            oj2Var.postInvalidateOnAnimation();
                        }
                        if (this.q0 != null) {
                            int u0 = j6c.g1(f6cVar) ? j6c.u0(j6c.za, f6cVar) : -1;
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                                canvas2.save();
                                canvas2.translate((getWidth() - this.q0.j()) / 2.0f, cm.M(143.0f));
                                ArrayList arrayList = this.c;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    b7b b7bVar = (b7b) obj;
                                    b7bVar.h(u0);
                                    b7bVar.draw(canvas2);
                                }
                                canvas2.restore();
                            } else {
                                this.q0.c((getWidth() - this.q0.j()) / 2.0f, cm.M(143.0f), 1.0f, u0, canvas);
                            }
                        }
                        canvas.restore();
                    }
                }
                f = A;
                this.j.rewind();
                Path path2 = this.j;
                float M32 = cm.M(16.0f);
                float M42 = cm.M(16.0f);
                direction = Path.Direction.CW;
                path2.addRoundRect(rectF, M32, M42, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((cm.M(10.0f) * jcdVar.H) + rectF.centerX(), (cm.M(8.0f) * jcdVar.I) + rectF.centerY());
                w();
                canvas.rotate((jcdVar.I * 6.0f) + (jcdVar.H * 14.0f) + this.R);
                float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cm.M(16.0f);
                Drawable drawable2 = this.i;
                int max4 = Math.max(1, drawable2.getIntrinsicWidth());
                int max22 = Math.max(1, drawable2.getIntrinsicHeight());
                float min2 = hypot2 / Math.min(max4, max22);
                int ceil3 = (int) Math.ceil(max4 * min2);
                int ceil22 = (int) Math.ceil(max22 * min2);
                float e32 = this.w0.e(false, 1.0f);
                drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
                drawable2.draw(canvas);
                this.t0 = e32 < 1.0f ? lq2.f(e32, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M52 = cm.M(42.0f);
                float f62 = M52 / 2.0f;
                int round4 = Math.round(rectF.centerX() - f62);
                float j22 = xv2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M62 = rectF.top + cm.M(8.0f);
                int round22 = Math.round((((rectF.centerY() - f62) - M62) * j22) + M62);
                int i4 = round4 + M52;
                int i22 = M52 + round22;
                bi9Var = this.l;
                bi9Var.setBounds(round4, round22, i4, i22);
                boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
                Rect bounds4 = bi9Var.getBounds();
                Rect rect2 = this.w;
                rect2.set(bounds4);
                hfdVar = this.u;
                if (hfdVar.d()) {
                }
                v();
                if (this.m != null) {
                }
                if (quickReject22) {
                }
                if (z) {
                }
                if (!z) {
                    bi9Var.draw(canvas);
                }
                y2cVar = this.n0;
                if (y2cVar != null) {
                }
                if (this.o0 != null) {
                }
                y9dVar = this.d0;
                if (y9dVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = true;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, cm.M(16.0f) - strokeWidth2);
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
                hn hnVar3 = this.K;
                e = hnVar3.e(false, f8);
                z2 = this.h0;
                f6c f6cVar2 = this.b;
                if (z2) {
                }
                f3 = 255.0f;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - cm.O(15.5f);
                    float O22 = cm.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, cm.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f132 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f132, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - cm.O(f2), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f132, O3, O22);
                    canvas2.drawLine(O3, O22, cm.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    oj2Var.postInvalidateOnAnimation();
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
        float M322 = cm.M(16.0f);
        float M422 = cm.M(16.0f);
        direction = Path.Direction.CW;
        path22.addRoundRect(rectF, M322, M422, direction);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((cm.M(10.0f) * jcdVar.H) + rectF.centerX(), (cm.M(8.0f) * jcdVar.I) + rectF.centerY());
        w();
        canvas.rotate((jcdVar.I * 6.0f) + (jcdVar.H * 14.0f) + this.R);
        float hypot22 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + cm.M(16.0f);
        Drawable drawable22 = this.i;
        int max42 = Math.max(1, drawable22.getIntrinsicWidth());
        int max222 = Math.max(1, drawable22.getIntrinsicHeight());
        float min22 = hypot22 / Math.min(max42, max222);
        int ceil32 = (int) Math.ceil(max42 * min22);
        int ceil222 = (int) Math.ceil(max222 * min22);
        float e322 = this.w0.e(false, 1.0f);
        drawable22.setBounds(-ceil32, -ceil222, ceil32, ceil222);
        drawable22.draw(canvas);
        this.t0 = e322 < 1.0f ? lq2.f(e322, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M522 = cm.M(42.0f);
        float f622 = M522 / 2.0f;
        int round42 = Math.round(rectF.centerX() - f622);
        float j222 = xv2.j(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M622 = rectF.top + cm.M(8.0f);
        int round222 = Math.round((((rectF.centerY() - f622) - M622) * j222) + M622);
        int i42 = round42 + M522;
        int i222 = M522 + round222;
        bi9Var = this.l;
        bi9Var.setBounds(round42, round222, i42, i222);
        boolean quickReject222 = canvas.quickReject(round42, round222, i42, i222, edgeType);
        Rect bounds42 = bi9Var.getBounds();
        Rect rect22 = this.w;
        rect22.set(bounds42);
        hfdVar = this.u;
        if (hfdVar.d()) {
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
        y2cVar = this.n0;
        if (y2cVar != null) {
        }
        if (this.o0 != null) {
        }
        y9dVar = this.d0;
        if (y9dVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 == null) {
        }
        if (this.h0) {
        }
        hn hnVar32 = this.K;
        e = hnVar32.e(false, f8);
        z2 = this.h0;
        f6c f6cVar22 = this.b;
        if (z2) {
        }
        f3 = 255.0f;
        e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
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
        return cm.M(11.0f) + i;
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        nj2 nj2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        v61 v61Var = this.Y;
        oj2 oj2Var = this.a;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            z9d z9dVar = this.m;
            if (z9dVar != null && z9dVar.n) {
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
                    v61Var.c(false);
                    if (oj2Var.getParent() != null) {
                        oj2Var.getParent().requestDisallowInterceptTouchEvent(true);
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
                    float f3 = 0.013962634f / cm.p;
                    this.A = nk4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = nk4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    oj2Var.invalidate();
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
        float M = cm.M(4.0f);
        boolean z2 = x >= M && x <= getWidth() - M && y >= M && y <= ((float) cm.M(140.0f)) - M;
        y2c y2cVar = this.q0;
        ArrayList arrayList = this.c;
        if (y2cVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - cm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((b7b) obj).getBounds().contains((int) width, (int) M2)) {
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
            v61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                v61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z4 = this.r0;
            boolean z5 = motionEvent.getAction() == 1 && z4 && z3;
            this.r0 = false;
            v61Var.c(false);
            if (z5 && z) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    y2c y2cVar2 = this.q0;
                    y2cVar2.p(m14.m(tL_messageActionGramTransfer2.comment, y2cVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    oj2Var.requestLayout();
                    oj2Var.invalidate();
                    return z4;
                }
            }
            if (z5 && (nj2Var = this.s0) != null) {
                nj2Var.run();
            }
            return z4;
        }
        return this.r0;
    }

    @Override // q8
    public final float getHeight() {
        return this.q0 == null ? cm.M(140.0f) : cm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override // q8
    public final float getWidth() {
        return cm.M(206.0f);
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return cm.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        oj2 oj2Var = this.a;
        if (oj2Var.isShown()) {
            cm.Z3(oj2Var);
        }
        j7b j7bVar = this.Z;
        if (j7bVar != null) {
            j7bVar.d();
        }
        j7b j7bVar2 = new j7b(new ns4(this.a0));
        this.Z = j7bVar2;
        k7b k7bVar = new k7b(1.0f);
        k7bVar.a(0.55f);
        k7bVar.b(280.0f);
        j7bVar2.m = k7bVar;
        this.Z.f(0.001f);
        j7b j7bVar3 = this.Z;
        j7bVar3.a = -3.0f;
        j7bVar3.b(new u9d(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, cm.M(4.0f) * this.c0);
        v61 v61Var = this.Y;
        canvas.scale(cyb.A(this.c0, 0.012f, 1.0f, v61Var.a(0.025f) * this.a0), cyb.B(this.c0, 0.04f, 1.0f, v61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + cm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        y9d y9dVar = new y9d(this, this.b);
        this.d0 = y9dVar;
        y9dVar.h(4969977, j6c.p1(0.125f, -11807239), 4969977, j6c.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(cm.O(2.0f));
        y9d y9dVar2 = this.d0;
        y9dVar2.t = 2.0f;
        y9dVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            hn hnVar = this.K;
            if (hnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            hnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            jp1 jp1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (jp1Var != null) {
                cm.g3(jp1Var, 1L);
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
            this.Q.e(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        z9d z9dVar = this.m;
        if (z9dVar != null) {
            z9dVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        oj2 oj2Var = this.a;
        if (oj2Var.getParent() != null) {
            oj2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.I * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(i83.h);
        this.G.addUpdateListener(new m02(this, IEEEremainder, IEEEremainder2, (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            oj2 oj2Var = this.a;
            if (oj2Var.getParent() != null) {
                oj2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        j7b j7bVar = this.F;
        if (j7bVar != null) {
            j7bVar.d();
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
        z9d z9dVar = this.m;
        if (z9dVar != null) {
            z9dVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        j7b j7bVar = this.b0;
        if (j7bVar != null) {
            j7bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        oj2 oj2Var = this.a;
        oj2Var.invalidate();
        if (oj2Var.getParent() instanceof View) {
            ((View) oj2Var.getParent()).invalidate();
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
            ((b7b) obj).invalidateSelf();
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
        z9d z9dVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        z9dVar.r = f;
        z9dVar.s = f2;
        z9dVar.w = z;
        z9dVar.x = z2;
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
