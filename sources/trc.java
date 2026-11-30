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
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Stack;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class trc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public hsa F;
    public ValueAnimator G;
    public boolean H;
    public final qrc I;
    public final lm J;
    public final lm K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final lm Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final w41 Y;
    public hsa Z;
    public final fl1 a;
    public float a0;
    public final kqb b;
    public hsa b0;
    public float c0;
    public rrc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final cuc k;
    public in1 k0;
    public final j49 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public src m;
    public boolean m0;
    public boolean n;
    public enb n0;
    public boolean o;
    public enb o0;
    public float p;
    public enb p0;
    public float q;
    public enb q0;
    public float r;
    public boolean r0;
    public float s;
    public yk1 s0;
    public float t;
    public int t0;
    public final yk u0;
    public long v;
    public int v0;
    public final lm w0;
    public final orc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final bxc u = new bxc();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public trc(fl1 fl1Var, kqb kqbVar) {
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
        this.u0 = new yk(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new orc();
        this.a = fl1Var;
        this.b = kqbVar;
        this.i = fl1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = fl1Var.getContext();
        cuc cucVar = cuc.H;
        if (cucVar == null) {
            cucVar = new cuc(context.getApplicationContext());
            cuc.H = cucVar;
        }
        this.k = cucVar;
        j49 j49Var = new j49(R.raw.wallet_diamond_white, gl.M(42.0f), gl.M(42.0f), false, null);
        this.l = j49Var;
        j49Var.M(fl1Var);
        j49Var.F(0);
        fl1Var.addOnAttachStateChangeListener(new vl0(this, fl1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(gl.O(1.0f));
        byte b = 7;
        yk1 yk1Var = new yk1(fl1Var, b);
        t43 t43Var = t43.h;
        this.Q = new lm(1.0f, yk1Var, 0L, 180L, t43Var);
        this.K = new lm(new yk1(fl1Var, b), 320L, t43Var, 0);
        this.J = new lm(new yk1(fl1Var, b), 320L, t43Var, 0);
        qrc qrcVar = new qrc(fl1Var, fl1Var);
        this.I = qrcVar;
        qrcVar.y = -1;
        sy4.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(gl.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(gl.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, gl.M(48.0f), gl.M(48.0f), new int[]{16777215, pqb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-gl.M(10.0f), 0.0f, gl.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        w41 w41Var = new w41(fl1Var);
        this.Y = w41Var;
        w41Var.f = new prc(this, (byte) 0);
        this.w0 = new lm(1.0f, new yk1(fl1Var, b), 0L, 400L, t43Var);
    }

    public static int h() {
        return gl.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            hsa hsaVar = new hsa(new tl4(this.C));
            this.F = hsaVar;
            isa isaVar = new isa(f);
            isaVar.a(0.55f);
            isaVar.b(280.0f);
            hsaVar.m = isaVar;
            this.F.f(0.001f);
            this.F.b(new nrc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        fl1 fl1Var = this.a;
        if (fl1Var.isShown()) {
            gl.X3(fl1Var);
        }
        hsa hsaVar = this.Z;
        if (hsaVar != null) {
            hsaVar.d();
        }
        hsa hsaVar2 = new hsa(new tl4(this.a0));
        this.Z = hsaVar2;
        isa isaVar = new isa(1.0f);
        isaVar.a(0.55f);
        isaVar.b(280.0f);
        hsaVar2.m = isaVar;
        this.Z.f(0.001f);
        hsa hsaVar3 = this.Z;
        hsaVar3.a = -3.0f;
        hsaVar3.b(new nrc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, gl.M(4.0f) * this.c0);
        w41 w41Var = this.Y;
        canvas.scale(mqb.z(this.c0, 0.012f, 1.0f, w41Var.a(0.025f) * this.a0), mqb.B(this.c0, 0.04f, 1.0f, w41Var.a(0.025f) * this.a0), (gl.M(206.0f) / 2.0f) + f, f2 + gl.M(70.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas) {
        float f;
        float f2;
        bxc bxcVar;
        boolean z;
        boolean z2;
        enb enbVar;
        Canvas canvas2;
        rrc rrcVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        src srcVar;
        canvas.save();
        w41 w41Var = this.Y;
        float z4 = mqb.z(this.c0, 0.012f, 1.0f, w41Var.a(0.025f) * this.a0);
        float B = mqb.B(this.c0, 0.04f, 1.0f, w41Var.a(0.025f) * this.a0);
        float M = gl.M(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float M2 = gl.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, gl.M(206.0f) - M2, gl.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        fl1 fl1Var = this.a;
        cuc cucVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = cucVar.d;
            f = 4.0f;
            Sensor sensor = cucVar.b;
            if (sensor != null && fl1Var.isAttachedToWindow() && fl1Var.isShown() && fl1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                cucVar.e.put(fl1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!cucVar.r) {
                    cucVar.s = false;
                    boolean registerListener = cucVar.a.registerListener(cucVar, sensor, 1, handler);
                    cucVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(cucVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float M3 = gl.M(16.0f);
                float M4 = gl.M(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, M3, M4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((gl.M(10.0f) * cucVar.E) + rectF.centerX(), (gl.M(8.0f) * cucVar.F) + rectF.centerY());
                q();
                canvas.rotate((cucVar.F * 6.0f) + (cucVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + gl.M(16.0f);
                Drawable drawable = this.i;
                int max = Math.max(1, drawable.getIntrinsicWidth());
                int max2 = Math.max(1, drawable.getIntrinsicHeight());
                float min = hypot / Math.min(max, max2);
                int ceil = (int) Math.ceil(max * min);
                int ceil2 = (int) Math.ceil(max2 * min);
                float e3 = this.w0.e(false, 1.0f);
                drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                drawable.draw(canvas);
                this.t0 = e3 < 1.0f ? en2.f(e3, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M5 = gl.M(42.0f);
                float f5 = M5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float max3 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
                float M6 = rectF.top + gl.M(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - M6) * max3) + M6);
                int i = round + M5;
                int i2 = M5 + round2;
                j49 j49Var = this.l;
                j49Var.setBounds(round, round2, i, i2);
                boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                Rect bounds = j49Var.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                bxcVar = this.u;
                if (bxcVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    bxcVar.c(canvas);
                    canvas.restore();
                    fl1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (gl.M(f2) / 2.0f)) * z4) + (gl.M(f2) / 2.0f);
                    float A = me4.A(rect.exactCenterY(), gl.M(70.0f), B, M + gl.M(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A) - f5);
                    this.m.setScaleX(this.C * z4);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (srcVar = this.m) != null && srcVar.n;
                if (!z) {
                    j49Var.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    j49Var.O(true, 0.0f);
                    j49Var.start();
                    if (!z && !this.E) {
                        j49Var.draw(canvas);
                    }
                    enbVar = this.n0;
                    if (enbVar != null) {
                        float j2 = enbVar.j();
                        float width = rectF.width() - gl.M(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h = (this.n0.h() / 2.0f) + rectF.top + gl.M(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float M7 = (gl.M(f2) - this.o0.j()) / 2.0f;
                        float M8 = (rectF.bottom - gl.M(7.0f)) - this.o0.h();
                        enb enbVar2 = this.p0;
                        if (enbVar2 != null) {
                            enbVar2.c((gl.M(f2) - this.p0.j()) / 2.0f, (M8 - gl.M(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(M7, M8 + gl.M(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(M7, M8, 1.0f, e3 < 1.0f ? en2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    rrcVar = this.d0;
                    if (rrcVar != null && !rrcVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max4 = Math.max(0.0f, gl.M(16.0f) - strokeWidth);
                        this.h.rewind();
                        this.h.addRoundRect(rectF2, max4, max4, direction);
                        this.d0.e(rectF);
                        this.d0.draw(canvas2);
                        if (this.e0 != 0 && this.d0.c()) {
                            this.e0 = 0L;
                        }
                    }
                    ValueAnimator valueAnimator = this.j0;
                    boolean z5 = (valueAnimator != null || valueAnimator.getCurrentPlayTime() >= 1000) ? false : z2;
                    float f7 = (!this.h0 || this.i0 || z5) ? 0.0f : 1.0f;
                    lm lmVar = this.K;
                    e = lmVar.e(false, f7);
                    z3 = this.h0;
                    kqb kqbVar = this.b;
                    if (!z3 || this.i0 || z5) {
                        f3 = 255.0f;
                    } else {
                        boolean z6 = this.y0;
                        lm lmVar2 = this.J;
                        if (z6 && lmVar2.c >= 1.0f) {
                            this.U = pqb.v0(pqb.q7, kqbVar);
                        }
                        float e4 = lmVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : en2.f(e4, this.T, this.U);
                        this.V = f8;
                        qrc qrcVar = this.I;
                        qrcVar.f(f8);
                        f3 = 255.0f;
                        qrcVar.setBounds(((int) rectF.right) - gl.M(46.0f), ((int) rectF.top) - gl.M(2.0f), gl.M(2.0f) + ((int) rectF.right), gl.M(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = qrcVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = qrcVar.getBounds().exactCenterY();
                            j = 0;
                            float M9 = gl.M(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - M9, exactCenterY - gl.M(48.0f), M9 + exactCenterX2, gl.M(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        qrcVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = qrcVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - gl.M(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || lmVar.i) {
                            this.M = true;
                            this.N = 0L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.M) {
                                this.M = false;
                                this.N = elapsedRealtime + 500;
                                fl1Var.postInvalidateDelayed(500L);
                            }
                            long j3 = this.N;
                            if (j3 != j && elapsedRealtime >= j3) {
                                float f10 = (elapsedRealtime - j3) / 600.0f;
                                if (f10 >= 1.0f) {
                                    this.N = j;
                                } else {
                                    Rect bounds3 = qrcVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - gl.M(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float M10 = gl.M(10.0f);
                                    float f11 = -M10;
                                    canvas2.translate(dp1.g(M10, 2.0f, gl.M(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -gl.M(f4), M10, gl.M(f4), this.L);
                                    canvas2.restore();
                                    fl1Var.postInvalidateOnAnimation();
                                }
                            }
                        }
                        canvas2.restore();
                    }
                    int i3 = 0;
                    e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                    if (this.g0 && !this.E && e < 1.0f && e2 > 0.0f) {
                        int round3 = Math.round((1.0f - e) * e2 * f3);
                        Paint paint2 = this.O;
                        paint2.setAlpha(round3);
                        float O = rectF.right - gl.O(15.5f);
                        float O2 = gl.O(15.5f) + rectF.top;
                        canvas2.drawCircle(O, O2, gl.O(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, O, O2);
                        canvas2.drawLine(O, O2, O, O2 - gl.O(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, O, O2);
                        canvas2.drawLine(O, O2, gl.O(2.5f) + O, O2, paint2);
                        canvas2.restore();
                        fl1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int v0 = pqb.g1(kqbVar) ? pqb.v0(pqb.Fa, kqbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((gl.M(f2) - this.q0.j()) / 2.0f, gl.M(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                zra zraVar = (zra) obj;
                                zraVar.i(v0);
                                zraVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((gl.M(f2) - this.q0.j()) / 2.0f, gl.M(143.0f), 1.0f, v0, canvas);
                        }
                    }
                    canvas.restore();
                }
                z2 = true;
                if (!z) {
                    j49Var.draw(canvas);
                }
                enbVar = this.n0;
                if (enbVar != null) {
                }
                if (this.o0 != null) {
                }
                rrcVar = this.d0;
                if (rrcVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max42 = Math.max(0.0f, gl.M(16.0f) - strokeWidth2);
                    this.h.rewind();
                    this.h.addRoundRect(rectF22, max42, max42, direction);
                    this.d0.e(rectF);
                    this.d0.draw(canvas2);
                    if (this.e0 != 0) {
                        this.e0 = 0L;
                    }
                }
                ValueAnimator valueAnimator2 = this.j0;
                if (valueAnimator2 != null) {
                }
                if (this.h0) {
                }
                lm lmVar3 = this.K;
                e = lmVar3.e(false, f7);
                z3 = this.h0;
                kqb kqbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i32 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - gl.O(15.5f);
                    float O22 = gl.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, gl.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - gl.O(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, O3, O22);
                    canvas2.drawLine(O3, O22, gl.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    fl1Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f2 = 206.0f;
        this.j.rewind();
        Path path2 = this.j;
        float M32 = gl.M(16.0f);
        float M42 = gl.M(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, M32, M42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((gl.M(10.0f) * cucVar.E) + rectF.centerX(), (gl.M(8.0f) * cucVar.F) + rectF.centerY());
        q();
        canvas.rotate((cucVar.F * 6.0f) + (cucVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + gl.M(16.0f);
        Drawable drawable2 = this.i;
        int max5 = Math.max(1, drawable2.getIntrinsicWidth());
        int max22 = Math.max(1, drawable2.getIntrinsicHeight());
        float min2 = hypot2 / Math.min(max5, max22);
        int ceil3 = (int) Math.ceil(max5 * min2);
        int ceil22 = (int) Math.ceil(max22 * min2);
        float e32 = this.w0.e(false, 1.0f);
        drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
        drawable2.draw(canvas);
        this.t0 = e32 < 1.0f ? en2.f(e32, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M52 = gl.M(42.0f);
        float f52 = M52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float max32 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
        float M62 = rectF.top + gl.M(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - M62) * max32) + M62);
        int i4 = round4 + M52;
        int i22 = M52 + round22;
        j49 j49Var2 = this.l;
        j49Var2.setBounds(round4, round22, i4, i22);
        boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
        Rect bounds4 = j49Var2.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        bxcVar = this.u;
        if (bxcVar.d()) {
        }
        p();
        if (this.m != null) {
        }
        if (quickReject22) {
        }
        if (!z) {
        }
        z2 = true;
        if (!z) {
        }
        enbVar = this.n0;
        if (enbVar != null) {
        }
        if (this.o0 != null) {
        }
        rrcVar = this.d0;
        if (rrcVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        lm lmVar32 = this.K;
        e = lmVar32.e(false, f7);
        z3 = this.h0;
        kqb kqbVar22 = this.b;
        if (z3) {
        }
        f3 = 255.0f;
        int i322 = 0;
        e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
        if (this.g0) {
        }
        if (this.q0 != null) {
        }
        canvas.restore();
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        rrc rrcVar = new rrc(this, this.b);
        this.d0 = rrcVar;
        rrcVar.g(4969977, pqb.p1(0.125f, -11807239), 4969977, pqb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(gl.O(2.0f));
        rrc rrcVar2 = this.d0;
        rrcVar2.t = 2.0f;
        rrcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            lm lmVar = this.K;
            if (lmVar.i) {
                this.M = false;
                this.N = 0L;
            }
            lmVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            in1 in1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (in1Var != null) {
                gl.e3(in1Var, 1L);
            }
        }
    }

    public final float g() {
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
        return (this.k.E * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void i(boolean z) {
        if (z) {
            this.Q.e(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        src srcVar = this.m;
        if (srcVar != null) {
            srcVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        fl1 fl1Var = this.a;
        if (fl1Var.getParent() != null) {
            fl1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(t43.h);
        this.G.addUpdateListener(new jy1(this, IEEEremainder, IEEEremainder2, (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            fl1 fl1Var = this.a;
            if (fl1Var.getParent() != null) {
                fl1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        hsa hsaVar = this.F;
        if (hsaVar != null) {
            hsaVar.d();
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
        src srcVar = this.m;
        if (srcVar != null) {
            srcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        hsa hsaVar = this.b0;
        if (hsaVar != null) {
            hsaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        fl1 fl1Var = this.a;
        fl1Var.invalidate();
        if (fl1Var.getParent() instanceof View) {
            ((View) fl1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        fl1 fl1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            hsa hsaVar = this.Z;
            if (hsaVar != null) {
                hsaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            fl1Var.invalidate();
            if (fl1Var.getParent() instanceof View) {
                ((View) fl1Var.getParent()).invalidate();
            }
            l();
            this.R = 0.0f;
            this.S = 0L;
            this.l.stop();
            this.H = false;
        }
        this.g0 = z;
        this.l0 = tL_messageActionGramTransfer;
        boolean z4 = !z && z3;
        this.i0 = z4;
        lm lmVar = this.K;
        if (z4) {
            lmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            lmVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        this.m0 = false;
        boolean z5 = z && i == 2;
        boolean z6 = z && i == 1;
        if (this.h0 && z && i == 0) {
            b();
            g();
            this.t = 18.0f;
            this.u.f();
            fl1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            lmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            lmVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            rrc rrcVar = this.d0;
            rrcVar.v = 0L;
            if (rrcVar.d() || this.d0.c()) {
                rrc rrcVar2 = this.d0;
                rrcVar2.b = -1L;
                rrcVar2.c = -1L;
            }
            fl1Var.invalidate();
        } else {
            rrc rrcVar3 = this.d0;
            if (rrcVar3 != null && this.e0 == 0 && !rrcVar3.d() && !this.d0.c()) {
                this.d0.a();
                fl1Var.invalidate();
            }
        }
        int v0 = z5 ? pqb.v0(pqb.q7, this.b) : z ? -15352320 : -11814402;
        this.y0 = z5;
        int i2 = this.U;
        if (i2 == 0) {
            this.V = v0;
            this.U = v0;
            this.T = v0;
        } else if (v0 != i2) {
            this.T = this.V;
            this.U = v0;
            this.J.e(true, 0.0f);
            fl1Var.invalidate();
        }
        String M0 = z5 ? sc6.M0(2131742602, null) : z ? sc6.M0(2131742600, null) : sc6.M0(2131742601, null);
        qrc qrcVar = this.I;
        if (z6) {
            qrcVar.h(10, M0, true);
        } else {
            qrcVar.i(10, M0);
        }
        SpannableStringBuilder u = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) u.getSpans(0, u.length(), RelativeSizeSpan.class)) {
            u.removeSpan(relativeSizeSpan);
        }
        u.insert(0, (CharSequence) (z ? "–" : "+"));
        int indexOf = u.toString().indexOf(46);
        if (indexOf >= 0) {
            u.setSpan(new RelativeSizeSpan(0.75f), indexOf, u.length(), 33);
        }
        Object obj = new Object();
        u.setSpan(obj, 0, u.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749253));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        yk ykVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(ykVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(ykVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new enb(spannableStringBuilder, 16.0f, gl.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = auc.f(auc.d(str2.toUpperCase(locale)));
        enb enbVar = new enb("", 9.3f, gl.o1("fonts/rmono.ttf"));
        enbVar.l(2);
        this.o0 = enbVar;
        enbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            enb enbVar2 = new enb("", 10.0f, Typeface.create(gl.o1("fonts/rmono.ttf"), 1));
            this.p0 = enbVar2;
            enbVar2.p(TextUtils.ellipsize(gl.K2(str.toUpperCase(locale)), this.p0.a, gl.M(206.0f) - gl.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        enb enbVar3 = new enb("", 12.0f, null);
        enbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        enbVar3.a();
        enbVar3.o(gl.M(184.0f));
        this.q0 = enbVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            enbVar3.p(yv3.m(tL_messageActionGramTransfer.comment, enbVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        hpb hpbVar = new hpb();
        hpbVar.a |= 256;
        spannableStringBuilder2.setSpan(new ipb(hpbVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        zra.c(fl1Var, this.q0.b, stack, arrayList);
        n(this.e);
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zra) obj).invalidateSelf();
        }
    }

    public final void o(float f, float f2) {
        this.p = f;
        this.q = f2;
    }

    public final void p() {
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = g();
            this.B = this.k.F * 0.14f;
        }
        boolean z = true;
        boolean z2 = this.x != -1 || this.D || this.C > 1.001f;
        src srcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        srcVar.r = f;
        srcVar.s = f2;
        srcVar.w = z;
        srcVar.x = z2;
    }

    public final void q() {
        if (!this.h0 || this.S == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.R = ((((elapsedRealtime - this.S) * 360.0f) / 4000.0f) + this.R) % 360.0f;
        this.S = elapsedRealtime;
    }
}
