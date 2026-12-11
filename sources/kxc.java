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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kxc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public zxa F;
    public ValueAnimator G;
    public boolean H;
    public final hxc I;
    public final fn J;
    public final fn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final fn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final e61 Y;
    public zxa Z;
    public final mm1 a;
    public float a0;
    public final ewb b;
    public zxa b0;
    public float c0;
    public ixc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final vzc k;
    public po1 k0;
    public final z99 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public jxc m;
    public boolean m0;
    public boolean n;
    public ysb n0;
    public boolean o;
    public ysb o0;
    public float p;
    public ysb p0;
    public float q;
    public ysb q0;
    public float r;
    public boolean r0;
    public float s;
    public fm1 s0;
    public float t;
    public int t0;
    public final sl u0;
    public long v;
    public int v0;
    public final fn w0;
    public final fxc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final r2d u = new r2d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public kxc(mm1 mm1Var, ewb ewbVar) {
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
        this.u0 = new sl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new fxc();
        this.a = mm1Var;
        this.b = ewbVar;
        this.i = mm1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = mm1Var.getContext();
        vzc vzcVar = vzc.H;
        if (vzcVar == null) {
            vzcVar = new vzc(context.getApplicationContext());
            vzc.H = vzcVar;
        }
        this.k = vzcVar;
        z99 z99Var = new z99(R.raw.wallet_diamond_white, am.M(42.0f), am.M(42.0f), false, null);
        this.l = z99Var;
        z99Var.N(mm1Var);
        z99Var.G(0);
        mm1Var.addOnAttachStateChangeListener(new en0(this, mm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(am.O(1.0f));
        byte b = 7;
        fm1 fm1Var = new fm1(mm1Var, b);
        r63 r63Var = r63.h;
        this.Q = new fn(1.0f, fm1Var, 0L, 180L, r63Var);
        this.K = new fn(new fm1(mm1Var, b), 320L, r63Var, 0);
        this.J = new fn(new fm1(mm1Var, b), 320L, r63Var, 0);
        hxc hxcVar = new hxc(mm1Var, mm1Var);
        this.I = hxcVar;
        hxcVar.y = -1;
        x25.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(am.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(am.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, am.M(48.0f), am.M(48.0f), new int[]{16777215, jwb.r1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-am.M(10.0f), 0.0f, am.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        e61 e61Var = new e61(mm1Var);
        this.Y = e61Var;
        e61Var.f = new gxc(this, (byte) 0);
        this.w0 = new fn(1.0f, new fm1(mm1Var, b), 0L, 400L, r63Var);
    }

    public static int h() {
        return am.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            zxa zxaVar = new zxa(new eo4(this.C));
            this.F = zxaVar;
            aya ayaVar = new aya(f);
            ayaVar.a(0.55f);
            ayaVar.b(280.0f);
            zxaVar.m = ayaVar;
            this.F.f(0.001f);
            this.F.b(new exc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        mm1 mm1Var = this.a;
        if (mm1Var.isShown()) {
            am.Z3(mm1Var);
        }
        zxa zxaVar = this.Z;
        if (zxaVar != null) {
            zxaVar.d();
        }
        zxa zxaVar2 = new zxa(new eo4(this.a0));
        this.Z = zxaVar2;
        aya ayaVar = new aya(1.0f);
        ayaVar.a(0.55f);
        ayaVar.b(280.0f);
        zxaVar2.m = ayaVar;
        this.Z.f(0.001f);
        zxa zxaVar3 = this.Z;
        zxaVar3.a = -3.0f;
        zxaVar3.b(new exc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, am.M(4.0f) * this.c0);
        e61 e61Var = this.Y;
        canvas.scale(gwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0), gwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0), (am.M(206.0f) / 2.0f) + f, f2 + am.M(70.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas) {
        float f;
        float f2;
        r2d r2dVar;
        boolean z;
        boolean z2;
        z99 z99Var;
        ysb ysbVar;
        Canvas canvas2;
        ixc ixcVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        jxc jxcVar;
        canvas.save();
        e61 e61Var = this.Y;
        float z4 = gwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0);
        float B = gwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0);
        float M = am.M(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float M2 = am.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, am.M(206.0f) - M2, am.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        mm1 mm1Var = this.a;
        vzc vzcVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = vzcVar.d;
            f = 4.0f;
            Sensor sensor = vzcVar.b;
            if (sensor != null && mm1Var.isAttachedToWindow() && mm1Var.isShown() && mm1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                vzcVar.e.put(mm1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!vzcVar.r) {
                    vzcVar.s = false;
                    boolean registerListener = vzcVar.a.registerListener(vzcVar, sensor, 1, handler);
                    vzcVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(vzcVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float M3 = am.M(16.0f);
                float M4 = am.M(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, M3, M4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((am.M(10.0f) * vzcVar.E) + rectF.centerX(), (am.M(8.0f) * vzcVar.F) + rectF.centerY());
                q();
                canvas.rotate((vzcVar.F * 6.0f) + (vzcVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + am.M(16.0f);
                Drawable drawable = this.i;
                int max = Math.max(1, drawable.getIntrinsicWidth());
                int max2 = Math.max(1, drawable.getIntrinsicHeight());
                float min = hypot / Math.min(max, max2);
                int ceil = (int) Math.ceil(max * min);
                int ceil2 = (int) Math.ceil(max2 * min);
                float e3 = this.w0.e(false, 1.0f);
                drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                drawable.draw(canvas);
                this.t0 = e3 < 1.0f ? vo2.f(e3, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M5 = am.M(42.0f);
                float f5 = M5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float h = ku2.h(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M6 = rectF.top + am.M(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - M6) * h) + M6);
                int i = round + M5;
                int i2 = M5 + round2;
                z99 z99Var2 = this.l;
                z99Var2.setBounds(round, round2, i, i2);
                boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                Rect bounds = z99Var2.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                r2dVar = this.u;
                if (r2dVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    r2dVar.c(canvas);
                    canvas.restore();
                    mm1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (am.M(f2) / 2.0f)) * z4) + (am.M(f2) / 2.0f);
                    float A = ah4.A(rect.exactCenterY(), am.M(70.0f), B, M + am.M(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A) - f5);
                    this.m.setScaleX(z4 * this.C);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (jxcVar = this.m) != null && jxcVar.n;
                if (!z) {
                    z99Var2.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    z99Var = z99Var2;
                    z99Var.P(true, 0.0f);
                    z99Var.start();
                    if (!z && !this.E) {
                        z99Var.draw(canvas);
                    }
                    ysbVar = this.n0;
                    if (ysbVar != null) {
                        float j2 = ysbVar.j();
                        float width = rectF.width() - am.M(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h2 = (this.n0.h() / 2.0f) + rectF.top + am.M(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h2);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h2, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float M7 = (am.M(f2) - this.o0.j()) / 2.0f;
                        float M8 = (rectF.bottom - am.M(7.0f)) - this.o0.h();
                        ysb ysbVar2 = this.p0;
                        if (ysbVar2 != null) {
                            ysbVar2.c((am.M(f2) - this.p0.j()) / 2.0f, (M8 - am.M(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(M7, M8 + am.M(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(M7, M8, 1.0f, e3 < 1.0f ? vo2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    ixcVar = this.d0;
                    if (ixcVar != null && !ixcVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max3 = Math.max(0.0f, am.M(16.0f) - strokeWidth);
                        this.h.rewind();
                        this.h.addRoundRect(rectF2, max3, max3, direction);
                        this.d0.e(rectF);
                        this.d0.draw(canvas2);
                        if (this.e0 != 0 && this.d0.c()) {
                            this.e0 = 0L;
                        }
                    }
                    ValueAnimator valueAnimator = this.j0;
                    boolean z5 = (valueAnimator != null || valueAnimator.getCurrentPlayTime() >= 1000) ? false : z2;
                    float f7 = (!this.h0 || this.i0 || z5) ? 0.0f : 1.0f;
                    fn fnVar = this.K;
                    e = fnVar.e(false, f7);
                    z3 = this.h0;
                    ewb ewbVar = this.b;
                    if (!z3 || this.i0 || z5) {
                        f3 = 255.0f;
                    } else {
                        boolean z6 = this.y0;
                        fn fnVar2 = this.J;
                        if (z6 && fnVar2.c >= 1.0f) {
                            this.U = jwb.w0(jwb.q7, ewbVar);
                        }
                        float e4 = fnVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : vo2.f(e4, this.T, this.U);
                        this.V = f8;
                        hxc hxcVar = this.I;
                        hxcVar.f(f8);
                        f3 = 255.0f;
                        hxcVar.setBounds(((int) rectF.right) - am.M(46.0f), ((int) rectF.top) - am.M(2.0f), am.M(2.0f) + ((int) rectF.right), am.M(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = hxcVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = hxcVar.getBounds().exactCenterY();
                            j = 0;
                            float M9 = am.M(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - M9, exactCenterY - am.M(48.0f), M9 + exactCenterX2, am.M(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        hxcVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = hxcVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - am.M(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || fnVar.i) {
                            this.M = true;
                            this.N = 0L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.M) {
                                this.M = false;
                                this.N = elapsedRealtime + 500;
                                mm1Var.postInvalidateDelayed(500L);
                            }
                            long j3 = this.N;
                            if (j3 != j && elapsedRealtime >= j3) {
                                float f10 = (elapsedRealtime - j3) / 600.0f;
                                if (f10 >= 1.0f) {
                                    this.N = j;
                                } else {
                                    Rect bounds3 = hxcVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - am.M(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float M10 = am.M(10.0f);
                                    float f11 = -M10;
                                    canvas2.translate(kq1.i(M10, 2.0f, am.M(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -am.M(f4), M10, am.M(f4), this.L);
                                    canvas2.restore();
                                    mm1Var.postInvalidateOnAnimation();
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
                        float O = rectF.right - am.O(15.5f);
                        float O2 = am.O(15.5f) + rectF.top;
                        canvas2.drawCircle(O, O2, am.O(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, O, O2);
                        canvas2.drawLine(O, O2, O, O2 - am.O(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, O, O2);
                        canvas2.drawLine(O, O2, am.O(2.5f) + O, O2, paint2);
                        canvas2.restore();
                        mm1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int w0 = jwb.i1(ewbVar) ? jwb.w0(jwb.Fa, ewbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((am.M(f2) - this.q0.j()) / 2.0f, am.M(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                qxa qxaVar = (qxa) obj;
                                qxaVar.h(w0);
                                qxaVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((am.M(f2) - this.q0.j()) / 2.0f, am.M(143.0f), 1.0f, w0, canvas);
                        }
                    }
                    canvas.restore();
                }
                z99Var = z99Var2;
                z2 = true;
                if (!z) {
                    z99Var.draw(canvas);
                }
                ysbVar = this.n0;
                if (ysbVar != null) {
                }
                if (this.o0 != null) {
                }
                ixcVar = this.d0;
                if (ixcVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, am.M(16.0f) - strokeWidth2);
                    this.h.rewind();
                    this.h.addRoundRect(rectF22, max32, max32, direction);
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
                fn fnVar3 = this.K;
                e = fnVar3.e(false, f7);
                z3 = this.h0;
                ewb ewbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i32 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - am.O(15.5f);
                    float O22 = am.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, am.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - am.O(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, O3, O22);
                    canvas2.drawLine(O3, O22, am.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    mm1Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f2 = 206.0f;
        this.j.rewind();
        Path path2 = this.j;
        float M32 = am.M(16.0f);
        float M42 = am.M(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, M32, M42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((am.M(10.0f) * vzcVar.E) + rectF.centerX(), (am.M(8.0f) * vzcVar.F) + rectF.centerY());
        q();
        canvas.rotate((vzcVar.F * 6.0f) + (vzcVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + am.M(16.0f);
        Drawable drawable2 = this.i;
        int max4 = Math.max(1, drawable2.getIntrinsicWidth());
        int max22 = Math.max(1, drawable2.getIntrinsicHeight());
        float min2 = hypot2 / Math.min(max4, max22);
        int ceil3 = (int) Math.ceil(max4 * min2);
        int ceil22 = (int) Math.ceil(max22 * min2);
        float e32 = this.w0.e(false, 1.0f);
        drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
        drawable2.draw(canvas);
        this.t0 = e32 < 1.0f ? vo2.f(e32, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M52 = am.M(42.0f);
        float f52 = M52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float h3 = ku2.h(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M62 = rectF.top + am.M(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - M62) * h3) + M62);
        int i4 = round4 + M52;
        int i22 = M52 + round22;
        z99 z99Var22 = this.l;
        z99Var22.setBounds(round4, round22, i4, i22);
        boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
        Rect bounds4 = z99Var22.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        r2dVar = this.u;
        if (r2dVar.d()) {
        }
        p();
        if (this.m != null) {
        }
        if (quickReject22) {
        }
        if (!z) {
        }
        z99Var = z99Var22;
        z2 = true;
        if (!z) {
        }
        ysbVar = this.n0;
        if (ysbVar != null) {
        }
        if (this.o0 != null) {
        }
        ixcVar = this.d0;
        if (ixcVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        fn fnVar32 = this.K;
        e = fnVar32.e(false, f7);
        z3 = this.h0;
        ewb ewbVar22 = this.b;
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
        ixc ixcVar = new ixc(this, this.b);
        this.d0 = ixcVar;
        ixcVar.g(4969977, jwb.r1(0.125f, -11807239), 4969977, jwb.r1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(am.O(2.0f));
        ixc ixcVar2 = this.d0;
        ixcVar2.t = 2.0f;
        ixcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            fn fnVar = this.K;
            if (fnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            fnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            po1 po1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (po1Var != null) {
                am.g3(po1Var, 1L);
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
        jxc jxcVar = this.m;
        if (jxcVar != null) {
            jxcVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        mm1 mm1Var = this.a;
        if (mm1Var.getParent() != null) {
            mm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(r63.h);
        this.G.addUpdateListener(new nz1(this, IEEEremainder, IEEEremainder2, (byte) 8));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            mm1 mm1Var = this.a;
            if (mm1Var.getParent() != null) {
                mm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        zxa zxaVar = this.F;
        if (zxaVar != null) {
            zxaVar.d();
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
        jxc jxcVar = this.m;
        if (jxcVar != null) {
            jxcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        zxa zxaVar = this.b0;
        if (zxaVar != null) {
            zxaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        mm1 mm1Var = this.a;
        mm1Var.invalidate();
        if (mm1Var.getParent() instanceof View) {
            ((View) mm1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        mm1 mm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            zxa zxaVar = this.Z;
            if (zxaVar != null) {
                zxaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            mm1Var.invalidate();
            if (mm1Var.getParent() instanceof View) {
                ((View) mm1Var.getParent()).invalidate();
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
        fn fnVar = this.K;
        if (z4) {
            fnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            fnVar.e(true, 1.0f);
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
            mm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            fnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            fnVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            ixc ixcVar = this.d0;
            ixcVar.v = 0L;
            if (ixcVar.d() || this.d0.c()) {
                ixc ixcVar2 = this.d0;
                ixcVar2.b = -1L;
                ixcVar2.c = -1L;
            }
            mm1Var.invalidate();
        } else {
            ixc ixcVar3 = this.d0;
            if (ixcVar3 != null && this.e0 == 0 && !ixcVar3.d() && !this.d0.c()) {
                this.d0.a();
                mm1Var.invalidate();
            }
        }
        int w0 = z5 ? jwb.w0(jwb.q7, this.b) : z ? -15352320 : -11814402;
        this.y0 = z5;
        int i2 = this.U;
        if (i2 == 0) {
            this.V = w0;
            this.U = w0;
            this.T = w0;
        } else if (w0 != i2) {
            this.T = this.V;
            this.U = w0;
            this.J.e(true, 0.0f);
            mm1Var.invalidate();
        }
        String M0 = z5 ? jh6.M0(2131742470, null) : z ? jh6.M0(2131742468, null) : jh6.M0(2131742469, null);
        hxc hxcVar = this.I;
        if (z6) {
            hxcVar.h(10, M0, true);
        } else {
            hxcVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749237));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        sl slVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(slVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(slVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new ysb(spannableStringBuilder, 16.0f, am.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = tzc.f(tzc.d(str2.toUpperCase(locale)));
        ysb ysbVar = new ysb("", 9.3f, am.q1("fonts/rmono.ttf"));
        ysbVar.l(2);
        this.o0 = ysbVar;
        ysbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            ysb ysbVar2 = new ysb("", 10.0f, Typeface.create(am.q1("fonts/rmono.ttf"), 1));
            this.p0 = ysbVar2;
            ysbVar2.p(TextUtils.ellipsize(am.M2(str.toUpperCase(locale)), this.p0.a, am.M(206.0f) - am.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        ysb ysbVar3 = new ysb("", 12.0f, null);
        ysbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar3.a();
        ysbVar3.o(am.M(184.0f));
        this.q0 = ysbVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            ysbVar3.p(ay3.m(tL_messageActionGramTransfer.comment, ysbVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        bvb bvbVar = new bvb();
        bvbVar.a |= 256;
        spannableStringBuilder2.setSpan(new cvb(bvbVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        qxa.c(mm1Var, this.q0.b, stack, arrayList);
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
            ((qxa) obj).invalidateSelf();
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
        jxc jxcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        jxcVar.r = f;
        jxcVar.s = f2;
        jxcVar.w = z;
        jxcVar.x = z2;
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
