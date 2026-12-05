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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class twc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public axa F;
    public ValueAnimator G;
    public boolean H;
    public final pwc I;
    public final um J;
    public final um K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final um Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final u51 Y;
    public axa Z;
    public final em1 a;
    public float a0;
    public final hvb b;
    public axa b0;
    public float c0;
    public rwc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final ezc k;
    public ho1 k0;
    public final u89 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public swc m;
    public boolean m0;
    public boolean n;
    public asb n0;
    public boolean o;
    public asb o0;
    public float p;
    public asb p0;
    public float q;
    public asb q0;
    public float r;
    public boolean r0;
    public float s;
    public xl1 s0;
    public float t;
    public int t0;
    public final hl u0;
    public long v;
    public int v0;
    public final um w0;
    public final nwc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final z1d u = new z1d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public twc(em1 em1Var, hvb hvbVar) {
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
        this.u0 = new hl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new nwc();
        this.a = em1Var;
        this.b = hvbVar;
        this.i = em1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = em1Var.getContext();
        ezc ezcVar = ezc.H;
        if (ezcVar == null) {
            ezcVar = new ezc(context.getApplicationContext());
            ezc.H = ezcVar;
        }
        this.k = ezcVar;
        u89 u89Var = new u89(R.raw.wallet_diamond_white, pl.M(42.0f), pl.M(42.0f), false, null);
        this.l = u89Var;
        u89Var.N(em1Var);
        u89Var.G(0);
        em1Var.addOnAttachStateChangeListener(new tm0(this, em1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(pl.O(1.0f));
        byte b = 7;
        xl1 xl1Var = new xl1(em1Var, b);
        j63 j63Var = j63.h;
        this.Q = new um(1.0f, xl1Var, 0L, 180L, j63Var);
        this.K = new um(new xl1(em1Var, b), 320L, j63Var, 0);
        this.J = new um(new xl1(em1Var, b), 320L, j63Var, 0);
        pwc pwcVar = new pwc(em1Var, em1Var);
        this.I = pwcVar;
        pwcVar.y = -1;
        n15.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(pl.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(pl.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, pl.M(48.0f), pl.M(48.0f), new int[]{16777215, lvb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-pl.M(10.0f), 0.0f, pl.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        u51 u51Var = new u51(em1Var);
        this.Y = u51Var;
        u51Var.f = new owc(this, (byte) 0);
        this.w0 = new um(1.0f, new xl1(em1Var, b), 0L, 400L, j63Var);
    }

    public static int h() {
        return pl.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            axa axaVar = new axa(new zn4(this.C));
            this.F = axaVar;
            bxa bxaVar = new bxa(f);
            bxaVar.a(0.55f);
            bxaVar.b(280.0f);
            axaVar.m = bxaVar;
            this.F.f(0.001f);
            this.F.b(new mwc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        em1 em1Var = this.a;
        if (em1Var.isShown()) {
            pl.Y3(em1Var);
        }
        axa axaVar = this.Z;
        if (axaVar != null) {
            axaVar.d();
        }
        axa axaVar2 = new axa(new zn4(this.a0));
        this.Z = axaVar2;
        bxa bxaVar = new bxa(1.0f);
        bxaVar.a(0.55f);
        bxaVar.b(280.0f);
        axaVar2.m = bxaVar;
        this.Z.f(0.001f);
        axa axaVar3 = this.Z;
        axaVar3.a = -3.0f;
        axaVar3.b(new mwc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, pl.M(4.0f) * this.c0);
        u51 u51Var = this.Y;
        canvas.scale(wub.A(this.c0, 0.012f, 1.0f, u51Var.a(0.025f) * this.a0), wub.B(this.c0, 0.04f, 1.0f, u51Var.a(0.025f) * this.a0), (pl.M(206.0f) / 2.0f) + f, f2 + pl.M(70.0f));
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
        z1d z1dVar;
        boolean z;
        boolean z2;
        u89 u89Var;
        asb asbVar;
        Canvas canvas2;
        rwc rwcVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        swc swcVar;
        canvas.save();
        u51 u51Var = this.Y;
        float A = wub.A(this.c0, 0.012f, 1.0f, u51Var.a(0.025f) * this.a0);
        float B = wub.B(this.c0, 0.04f, 1.0f, u51Var.a(0.025f) * this.a0);
        float M = pl.M(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float M2 = pl.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, pl.M(206.0f) - M2, pl.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        em1 em1Var = this.a;
        ezc ezcVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = ezcVar.d;
            f = 4.0f;
            Sensor sensor = ezcVar.b;
            if (sensor != null && em1Var.isAttachedToWindow() && em1Var.isShown() && em1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                ezcVar.e.put(em1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!ezcVar.r) {
                    ezcVar.s = false;
                    boolean registerListener = ezcVar.a.registerListener(ezcVar, sensor, 1, handler);
                    ezcVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(ezcVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float M3 = pl.M(16.0f);
                float M4 = pl.M(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, M3, M4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((pl.M(10.0f) * ezcVar.E) + rectF.centerX(), (pl.M(8.0f) * ezcVar.F) + rectF.centerY());
                q();
                canvas.rotate((ezcVar.F * 6.0f) + (ezcVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + pl.M(16.0f);
                Drawable drawable = this.i;
                int max = Math.max(1, drawable.getIntrinsicWidth());
                int max2 = Math.max(1, drawable.getIntrinsicHeight());
                float min = hypot / Math.min(max, max2);
                int ceil = (int) Math.ceil(max * min);
                int ceil2 = (int) Math.ceil(max2 * min);
                float e3 = this.w0.e(false, 1.0f);
                drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                drawable.draw(canvas);
                this.t0 = e3 < 1.0f ? mo2.f(e3, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M5 = pl.M(42.0f);
                float f5 = M5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float i = zt2.i(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M6 = rectF.top + pl.M(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - M6) * i) + M6);
                int i2 = round + M5;
                int i3 = M5 + round2;
                u89 u89Var2 = this.l;
                u89Var2.setBounds(round, round2, i2, i3);
                boolean quickReject2 = canvas.quickReject(round, round2, i2, i3, edgeType);
                Rect bounds = u89Var2.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                z1dVar = this.u;
                if (z1dVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    z1dVar.c(canvas);
                    canvas.restore();
                    em1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (pl.M(f2) / 2.0f)) * A) + (pl.M(f2) / 2.0f);
                    float A2 = tg4.A(rect.exactCenterY(), pl.M(70.0f), B, M + pl.M(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A2) - f5);
                    this.m.setScaleX(A * this.C);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (swcVar = this.m) != null && swcVar.n;
                if (!z) {
                    u89Var2.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    u89Var = u89Var2;
                    u89Var.P(true, 0.0f);
                    u89Var.start();
                    if (!z && !this.E) {
                        u89Var.draw(canvas);
                    }
                    asbVar = this.n0;
                    if (asbVar != null) {
                        float j2 = asbVar.j();
                        float width = rectF.width() - pl.M(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h = (this.n0.h() / 2.0f) + rectF.top + pl.M(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float M7 = (pl.M(f2) - this.o0.j()) / 2.0f;
                        float M8 = (rectF.bottom - pl.M(7.0f)) - this.o0.h();
                        asb asbVar2 = this.p0;
                        if (asbVar2 != null) {
                            asbVar2.c((pl.M(f2) - this.p0.j()) / 2.0f, (M8 - pl.M(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(M7, M8 + pl.M(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(M7, M8, 1.0f, e3 < 1.0f ? mo2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    rwcVar = this.d0;
                    if (rwcVar != null && !rwcVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max3 = Math.max(0.0f, pl.M(16.0f) - strokeWidth);
                        this.h.rewind();
                        this.h.addRoundRect(rectF2, max3, max3, direction);
                        this.d0.e(rectF);
                        this.d0.draw(canvas2);
                        if (this.e0 != 0 && this.d0.c()) {
                            this.e0 = 0L;
                        }
                    }
                    ValueAnimator valueAnimator = this.j0;
                    boolean z4 = (valueAnimator != null || valueAnimator.getCurrentPlayTime() >= 1000) ? false : z2;
                    float f7 = (!this.h0 || this.i0 || z4) ? 0.0f : 1.0f;
                    um umVar = this.K;
                    e = umVar.e(false, f7);
                    z3 = this.h0;
                    hvb hvbVar = this.b;
                    if (!z3 || this.i0 || z4) {
                        f3 = 255.0f;
                    } else {
                        boolean z5 = this.y0;
                        um umVar2 = this.J;
                        if (z5 && umVar2.c >= 1.0f) {
                            this.U = lvb.v0(lvb.q7, hvbVar);
                        }
                        float e4 = umVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : mo2.f(e4, this.T, this.U);
                        this.V = f8;
                        pwc pwcVar = this.I;
                        pwcVar.f(f8);
                        f3 = 255.0f;
                        pwcVar.setBounds(((int) rectF.right) - pl.M(46.0f), ((int) rectF.top) - pl.M(2.0f), pl.M(2.0f) + ((int) rectF.right), pl.M(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = pwcVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = pwcVar.getBounds().exactCenterY();
                            j = 0;
                            float M9 = pl.M(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - M9, exactCenterY - pl.M(48.0f), M9 + exactCenterX2, pl.M(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        pwcVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = pwcVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - pl.M(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || umVar.i) {
                            this.M = true;
                            this.N = 0L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.M) {
                                this.M = false;
                                this.N = elapsedRealtime + 500;
                                em1Var.postInvalidateDelayed(500L);
                            }
                            long j3 = this.N;
                            if (j3 != j && elapsedRealtime >= j3) {
                                float f10 = (elapsedRealtime - j3) / 600.0f;
                                if (f10 >= 1.0f) {
                                    this.N = j;
                                } else {
                                    Rect bounds3 = pwcVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - pl.M(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float M10 = pl.M(10.0f);
                                    float f11 = -M10;
                                    canvas2.translate(cq1.h(M10, 2.0f, pl.M(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -pl.M(f4), M10, pl.M(f4), this.L);
                                    canvas2.restore();
                                    em1Var.postInvalidateOnAnimation();
                                }
                            }
                        }
                        canvas2.restore();
                    }
                    int i4 = 0;
                    e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                    if (this.g0 && !this.E && e < 1.0f && e2 > 0.0f) {
                        int round3 = Math.round((1.0f - e) * e2 * f3);
                        Paint paint2 = this.O;
                        paint2.setAlpha(round3);
                        float O = rectF.right - pl.O(15.5f);
                        float O2 = pl.O(15.5f) + rectF.top;
                        canvas2.drawCircle(O, O2, pl.O(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, O, O2);
                        canvas2.drawLine(O, O2, O, O2 - pl.O(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, O, O2);
                        canvas2.drawLine(O, O2, pl.O(2.5f) + O, O2, paint2);
                        canvas2.restore();
                        em1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int v0 = lvb.g1(hvbVar) ? lvb.v0(lvb.Fa, hvbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((pl.M(f2) - this.q0.j()) / 2.0f, pl.M(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                swa swaVar = (swa) obj;
                                swaVar.i(v0);
                                swaVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((pl.M(f2) - this.q0.j()) / 2.0f, pl.M(143.0f), 1.0f, v0, canvas);
                        }
                    }
                    canvas.restore();
                }
                u89Var = u89Var2;
                z2 = true;
                if (!z) {
                    u89Var.draw(canvas);
                }
                asbVar = this.n0;
                if (asbVar != null) {
                }
                if (this.o0 != null) {
                }
                rwcVar = this.d0;
                if (rwcVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, pl.M(16.0f) - strokeWidth2);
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
                um umVar3 = this.K;
                e = umVar3.e(false, f7);
                z3 = this.h0;
                hvb hvbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i42 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - pl.O(15.5f);
                    float O22 = pl.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, pl.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - pl.O(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, O3, O22);
                    canvas2.drawLine(O3, O22, pl.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    em1Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f2 = 206.0f;
        this.j.rewind();
        Path path2 = this.j;
        float M32 = pl.M(16.0f);
        float M42 = pl.M(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, M32, M42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((pl.M(10.0f) * ezcVar.E) + rectF.centerX(), (pl.M(8.0f) * ezcVar.F) + rectF.centerY());
        q();
        canvas.rotate((ezcVar.F * 6.0f) + (ezcVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + pl.M(16.0f);
        Drawable drawable2 = this.i;
        int max4 = Math.max(1, drawable2.getIntrinsicWidth());
        int max22 = Math.max(1, drawable2.getIntrinsicHeight());
        float min2 = hypot2 / Math.min(max4, max22);
        int ceil3 = (int) Math.ceil(max4 * min2);
        int ceil22 = (int) Math.ceil(max22 * min2);
        float e32 = this.w0.e(false, 1.0f);
        drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
        drawable2.draw(canvas);
        this.t0 = e32 < 1.0f ? mo2.f(e32, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M52 = pl.M(42.0f);
        float f52 = M52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float i5 = zt2.i(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M62 = rectF.top + pl.M(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - M62) * i5) + M62);
        int i22 = round4 + M52;
        int i32 = M52 + round22;
        u89 u89Var22 = this.l;
        u89Var22.setBounds(round4, round22, i22, i32);
        boolean quickReject22 = canvas.quickReject(round4, round22, i22, i32, edgeType);
        Rect bounds4 = u89Var22.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        z1dVar = this.u;
        if (z1dVar.d()) {
        }
        p();
        if (this.m != null) {
        }
        if (quickReject22) {
        }
        if (!z) {
        }
        u89Var = u89Var22;
        z2 = true;
        if (!z) {
        }
        asbVar = this.n0;
        if (asbVar != null) {
        }
        if (this.o0 != null) {
        }
        rwcVar = this.d0;
        if (rwcVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        um umVar32 = this.K;
        e = umVar32.e(false, f7);
        z3 = this.h0;
        hvb hvbVar22 = this.b;
        if (z3) {
        }
        f3 = 255.0f;
        int i422 = 0;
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
        rwc rwcVar = new rwc(this, this.b);
        this.d0 = rwcVar;
        rwcVar.g(4969977, lvb.p1(0.125f, -11807239), 4969977, lvb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(pl.O(2.0f));
        rwc rwcVar2 = this.d0;
        rwcVar2.t = 2.0f;
        rwcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            um umVar = this.K;
            if (umVar.i) {
                this.M = false;
                this.N = 0L;
            }
            umVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            ho1 ho1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (ho1Var != null) {
                pl.f3(ho1Var, 1L);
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
        swc swcVar = this.m;
        if (swcVar != null) {
            swcVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        em1 em1Var = this.a;
        if (em1Var.getParent() != null) {
            em1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(j63.h);
        this.G.addUpdateListener(new iz1(this, IEEEremainder, IEEEremainder2, (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            em1 em1Var = this.a;
            if (em1Var.getParent() != null) {
                em1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        axa axaVar = this.F;
        if (axaVar != null) {
            axaVar.d();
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
        swc swcVar = this.m;
        if (swcVar != null) {
            swcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        axa axaVar = this.b0;
        if (axaVar != null) {
            axaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        em1 em1Var = this.a;
        em1Var.invalidate();
        if (em1Var.getParent() instanceof View) {
            ((View) em1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        em1 em1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            axa axaVar = this.Z;
            if (axaVar != null) {
                axaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            em1Var.invalidate();
            if (em1Var.getParent() instanceof View) {
                ((View) em1Var.getParent()).invalidate();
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
        um umVar = this.K;
        if (z4) {
            umVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            umVar.e(true, 1.0f);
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
            em1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            umVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            umVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            rwc rwcVar = this.d0;
            rwcVar.v = 0L;
            if (rwcVar.d() || this.d0.c()) {
                rwc rwcVar2 = this.d0;
                rwcVar2.b = -1L;
                rwcVar2.c = -1L;
            }
            em1Var.invalidate();
        } else {
            rwc rwcVar3 = this.d0;
            if (rwcVar3 != null && this.e0 == 0 && !rwcVar3.d() && !this.d0.c()) {
                this.d0.a();
                em1Var.invalidate();
            }
        }
        int v0 = z5 ? lvb.v0(lvb.q7, this.b) : z ? -15352320 : -11814402;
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
            em1Var.invalidate();
        }
        String M0 = z5 ? ag6.M0(2131742492, null) : z ? ag6.M0(2131742490, null) : ag6.M0(2131742491, null);
        pwc pwcVar = this.I;
        if (z6) {
            pwcVar.h(10, M0, true);
        } else {
            pwcVar.i(10, M0);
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
        hl hlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(hlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(hlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new asb(spannableStringBuilder, 16.0f, pl.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = czc.f(czc.d(str2.toUpperCase(locale)));
        asb asbVar = new asb("", 9.3f, pl.p1("fonts/rmono.ttf"));
        asbVar.l(2);
        this.o0 = asbVar;
        asbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            asb asbVar2 = new asb("", 10.0f, Typeface.create(pl.p1("fonts/rmono.ttf"), 1));
            this.p0 = asbVar2;
            asbVar2.p(TextUtils.ellipsize(pl.L2(str.toUpperCase(locale)), this.p0.a, pl.M(206.0f) - pl.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        asb asbVar3 = new asb("", 12.0f, null);
        asbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        asbVar3.a();
        asbVar3.o(pl.M(184.0f));
        this.q0 = asbVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            asbVar3.p(ux3.m(tL_messageActionGramTransfer.comment, asbVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        cub cubVar = new cub();
        cubVar.a |= 256;
        spannableStringBuilder2.setSpan(new dub(cubVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        swa.c(em1Var, this.q0.b, stack, arrayList);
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
            ((swa) obj).invalidateSelf();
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
        swc swcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        swcVar.r = f;
        swcVar.s = f2;
        swcVar.w = z;
        swcVar.x = z2;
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
