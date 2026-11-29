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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dsc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public qsa F;
    public ValueAnimator G;
    public boolean H;
    public final asc I;
    public final mn J;
    public final mn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final mn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v51 Y;
    public qsa Z;
    public final dm1 a;
    public float a0;
    public final wqb b;
    public qsa b0;
    public float c0;
    public bsc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final muc k;
    public go1 k0;
    public final q49 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public csc m;
    public boolean m0;
    public boolean n;
    public qnb n0;
    public boolean o;
    public qnb o0;
    public float p;
    public qnb p0;
    public float q;
    public qnb q0;
    public float r;
    public boolean r0;
    public float s;
    public wl1 s0;
    public float t;
    public int t0;
    public final zl u0;
    public long v;
    public int v0;
    public final mn w0;
    public final yrc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final lxc u = new lxc();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dsc(dm1 dm1Var, wqb wqbVar) {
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
        this.u0 = new zl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new yrc();
        this.a = dm1Var;
        this.b = wqbVar;
        this.i = dm1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = dm1Var.getContext();
        muc mucVar = muc.H;
        if (mucVar == null) {
            mucVar = new muc(context.getApplicationContext());
            muc.H = mucVar;
        }
        this.k = mucVar;
        q49 q49Var = new q49(R.raw.wallet_diamond_white, hm.L(42.0f), hm.L(42.0f), false, null);
        this.l = q49Var;
        q49Var.M(dm1Var);
        q49Var.F(0);
        dm1Var.addOnAttachStateChangeListener(new vm0(this, dm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(hm.N(1.0f));
        byte b = 7;
        wl1 wl1Var = new wl1(dm1Var, b);
        r53 r53Var = r53.h;
        this.Q = new mn(1.0f, wl1Var, 0L, 180L, r53Var);
        this.K = new mn(new wl1(dm1Var, b), 320L, r53Var, 0);
        this.J = new mn(new wl1(dm1Var, b), 320L, r53Var, 0);
        asc ascVar = new asc(dm1Var, dm1Var);
        this.I = ascVar;
        ascVar.y = -1;
        oz4.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hm.N(4.0f));
        paint3.setPathEffect(new CornerPathEffect(hm.L(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, hm.L(48.0f), hm.L(48.0f), new int[]{16777215, brb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-hm.L(10.0f), 0.0f, hm.L(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v51 v51Var = new v51(dm1Var);
        this.Y = v51Var;
        v51Var.f = new zrc(this, (byte) 0);
        this.w0 = new mn(1.0f, new wl1(dm1Var, b), 0L, 400L, r53Var);
    }

    public static int h() {
        return hm.L(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            qsa qsaVar = new qsa(new bm4(this.C));
            this.F = qsaVar;
            rsa rsaVar = new rsa(f);
            rsaVar.a(0.55f);
            rsaVar.b(280.0f);
            qsaVar.m = rsaVar;
            this.F.f(0.001f);
            this.F.b(new xrc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        dm1 dm1Var = this.a;
        if (dm1Var.isShown()) {
            hm.W3(dm1Var);
        }
        qsa qsaVar = this.Z;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = new qsa(new bm4(this.a0));
        this.Z = qsaVar2;
        rsa rsaVar = new rsa(1.0f);
        rsaVar.a(0.55f);
        rsaVar.b(280.0f);
        qsaVar2.m = rsaVar;
        this.Z.f(0.001f);
        qsa qsaVar3 = this.Z;
        qsaVar3.a = -3.0f;
        qsaVar3.b(new xrc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, hm.L(4.0f) * this.c0);
        v51 v51Var = this.Y;
        canvas.scale(yqb.z(this.c0, 0.012f, 1.0f, v51Var.a(0.025f) * this.a0), yqb.B(this.c0, 0.04f, 1.0f, v51Var.a(0.025f) * this.a0), (hm.L(206.0f) / 2.0f) + f, f2 + hm.L(70.0f));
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
        lxc lxcVar;
        boolean z;
        boolean z2;
        qnb qnbVar;
        Canvas canvas2;
        bsc bscVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        csc cscVar;
        canvas.save();
        v51 v51Var = this.Y;
        float z4 = yqb.z(this.c0, 0.012f, 1.0f, v51Var.a(0.025f) * this.a0);
        float B = yqb.B(this.c0, 0.04f, 1.0f, v51Var.a(0.025f) * this.a0);
        float L = hm.L(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float L2 = hm.L(4.0f);
        RectF rectF = this.f;
        rectF.set(L2, L2, hm.L(206.0f) - L2, hm.L(140.0f) - L2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        dm1 dm1Var = this.a;
        muc mucVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = mucVar.d;
            f = 4.0f;
            Sensor sensor = mucVar.b;
            if (sensor != null && dm1Var.isAttachedToWindow() && dm1Var.isShown() && dm1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                mucVar.e.put(dm1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!mucVar.r) {
                    mucVar.s = false;
                    boolean registerListener = mucVar.a.registerListener(mucVar, sensor, 1, handler);
                    mucVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(mucVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float L3 = hm.L(16.0f);
                float L4 = hm.L(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, L3, L4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((hm.L(10.0f) * mucVar.E) + rectF.centerX(), (hm.L(8.0f) * mucVar.F) + rectF.centerY());
                q();
                canvas.rotate((mucVar.F * 6.0f) + (mucVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + hm.L(16.0f);
                Drawable drawable = this.i;
                int max = Math.max(1, drawable.getIntrinsicWidth());
                int max2 = Math.max(1, drawable.getIntrinsicHeight());
                float min = hypot / Math.min(max, max2);
                int ceil = (int) Math.ceil(max * min);
                int ceil2 = (int) Math.ceil(max2 * min);
                float e3 = this.w0.e(false, 1.0f);
                drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                drawable.draw(canvas);
                this.t0 = e3 < 1.0f ? co2.f(e3, -10624001, -10624001) : -10624001;
                canvas.restore();
                int L5 = hm.L(42.0f);
                float f5 = L5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float max3 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
                float L6 = rectF.top + hm.L(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - L6) * max3) + L6);
                int i = round + L5;
                int i2 = L5 + round2;
                q49 q49Var = this.l;
                q49Var.setBounds(round, round2, i, i2);
                boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                Rect bounds = q49Var.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                lxcVar = this.u;
                if (lxcVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    lxcVar.c(canvas);
                    canvas.restore();
                    dm1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (hm.L(f2) / 2.0f)) * z4) + (hm.L(f2) / 2.0f);
                    float A = te4.A(rect.exactCenterY(), hm.L(70.0f), B, L + hm.L(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A) - f5);
                    this.m.setScaleX(this.C * z4);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (cscVar = this.m) != null && cscVar.n;
                if (!z) {
                    q49Var.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    q49Var.O(true, 0.0f);
                    q49Var.start();
                    if (!z && !this.E) {
                        q49Var.draw(canvas);
                    }
                    qnbVar = this.n0;
                    if (qnbVar != null) {
                        float j2 = qnbVar.j();
                        float width = rectF.width() - hm.L(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h = (this.n0.h() / 2.0f) + rectF.top + hm.L(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float L7 = (hm.L(f2) - this.o0.j()) / 2.0f;
                        float L8 = (rectF.bottom - hm.L(7.0f)) - this.o0.h();
                        qnb qnbVar2 = this.p0;
                        if (qnbVar2 != null) {
                            qnbVar2.c((hm.L(f2) - this.p0.j()) / 2.0f, (L8 - hm.L(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(L7, L8 + hm.L(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(L7, L8, 1.0f, e3 < 1.0f ? co2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    bscVar = this.d0;
                    if (bscVar != null && !bscVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max4 = Math.max(0.0f, hm.L(16.0f) - strokeWidth);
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
                    mn mnVar = this.K;
                    e = mnVar.e(false, f7);
                    z3 = this.h0;
                    wqb wqbVar = this.b;
                    if (!z3 || this.i0 || z5) {
                        f3 = 255.0f;
                    } else {
                        boolean z6 = this.y0;
                        mn mnVar2 = this.J;
                        if (z6 && mnVar2.c >= 1.0f) {
                            this.U = brb.v0(brb.q7, wqbVar);
                        }
                        float e4 = mnVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : co2.f(e4, this.T, this.U);
                        this.V = f8;
                        asc ascVar = this.I;
                        ascVar.f(f8);
                        f3 = 255.0f;
                        ascVar.setBounds(((int) rectF.right) - hm.L(46.0f), ((int) rectF.top) - hm.L(2.0f), hm.L(2.0f) + ((int) rectF.right), hm.L(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = ascVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = ascVar.getBounds().exactCenterY();
                            j = 0;
                            float L9 = hm.L(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - L9, exactCenterY - hm.L(48.0f), L9 + exactCenterX2, hm.L(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        ascVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = ascVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - hm.L(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || mnVar.i) {
                            this.M = true;
                            this.N = 0L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.M) {
                                this.M = false;
                                this.N = elapsedRealtime + 500;
                                dm1Var.postInvalidateDelayed(500L);
                            }
                            long j3 = this.N;
                            if (j3 != j && elapsedRealtime >= j3) {
                                float f10 = (elapsedRealtime - j3) / 600.0f;
                                if (f10 >= 1.0f) {
                                    this.N = j;
                                } else {
                                    Rect bounds3 = ascVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - hm.L(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float L10 = hm.L(10.0f);
                                    float f11 = -L10;
                                    canvas2.translate(bq1.g(L10, 2.0f, hm.L(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -hm.L(f4), L10, hm.L(f4), this.L);
                                    canvas2.restore();
                                    dm1Var.postInvalidateOnAnimation();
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
                        float N = rectF.right - hm.N(15.5f);
                        float N2 = hm.N(15.5f) + rectF.top;
                        canvas2.drawCircle(N, N2, hm.N(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, N, N2);
                        canvas2.drawLine(N, N2, N, N2 - hm.N(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, N, N2);
                        canvas2.drawLine(N, N2, hm.N(2.5f) + N, N2, paint2);
                        canvas2.restore();
                        dm1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int v0 = brb.g1(wqbVar) ? brb.v0(brb.Fa, wqbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((hm.L(f2) - this.q0.j()) / 2.0f, hm.L(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                isa isaVar = (isa) obj;
                                isaVar.h(v0);
                                isaVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((hm.L(f2) - this.q0.j()) / 2.0f, hm.L(143.0f), 1.0f, v0, canvas);
                        }
                    }
                    canvas.restore();
                }
                z2 = true;
                if (!z) {
                    q49Var.draw(canvas);
                }
                qnbVar = this.n0;
                if (qnbVar != null) {
                }
                if (this.o0 != null) {
                }
                bscVar = this.d0;
                if (bscVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max42 = Math.max(0.0f, hm.L(16.0f) - strokeWidth2);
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
                mn mnVar3 = this.K;
                e = mnVar3.e(false, f7);
                z3 = this.h0;
                wqb wqbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i32 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float N3 = rectF.right - hm.N(15.5f);
                    float N22 = hm.N(15.5f) + rectF.top;
                    canvas2.drawCircle(N3, N22, hm.N(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, N3, N22);
                    canvas2.drawLine(N3, N22, N3, N22 - hm.N(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, N3, N22);
                    canvas2.drawLine(N3, N22, hm.N(2.5f) + N3, N22, paint22);
                    canvas2.restore();
                    dm1Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f2 = 206.0f;
        this.j.rewind();
        Path path2 = this.j;
        float L32 = hm.L(16.0f);
        float L42 = hm.L(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, L32, L42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((hm.L(10.0f) * mucVar.E) + rectF.centerX(), (hm.L(8.0f) * mucVar.F) + rectF.centerY());
        q();
        canvas.rotate((mucVar.F * 6.0f) + (mucVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + hm.L(16.0f);
        Drawable drawable2 = this.i;
        int max5 = Math.max(1, drawable2.getIntrinsicWidth());
        int max22 = Math.max(1, drawable2.getIntrinsicHeight());
        float min2 = hypot2 / Math.min(max5, max22);
        int ceil3 = (int) Math.ceil(max5 * min2);
        int ceil22 = (int) Math.ceil(max22 * min2);
        float e32 = this.w0.e(false, 1.0f);
        drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
        drawable2.draw(canvas);
        this.t0 = e32 < 1.0f ? co2.f(e32, -10624001, -10624001) : -10624001;
        canvas.restore();
        int L52 = hm.L(42.0f);
        float f52 = L52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float max32 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
        float L62 = rectF.top + hm.L(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - L62) * max32) + L62);
        int i4 = round4 + L52;
        int i22 = L52 + round22;
        q49 q49Var2 = this.l;
        q49Var2.setBounds(round4, round22, i4, i22);
        boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
        Rect bounds4 = q49Var2.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        lxcVar = this.u;
        if (lxcVar.d()) {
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
        qnbVar = this.n0;
        if (qnbVar != null) {
        }
        if (this.o0 != null) {
        }
        bscVar = this.d0;
        if (bscVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        mn mnVar32 = this.K;
        e = mnVar32.e(false, f7);
        z3 = this.h0;
        wqb wqbVar22 = this.b;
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
        bsc bscVar = new bsc(this, this.b);
        this.d0 = bscVar;
        bscVar.g(4969977, brb.p1(0.125f, -11807239), 4969977, brb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(hm.N(2.0f));
        bsc bscVar2 = this.d0;
        bscVar2.t = 2.0f;
        bscVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            mn mnVar = this.K;
            if (mnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            mnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            go1 go1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (go1Var != null) {
                hm.d3(go1Var, 1L);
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
        csc cscVar = this.m;
        if (cscVar != null) {
            cscVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        dm1 dm1Var = this.a;
        if (dm1Var.getParent() != null) {
            dm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(r53.h);
        this.G.addUpdateListener(new gz1(this, IEEEremainder, IEEEremainder2, (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            dm1 dm1Var = this.a;
            if (dm1Var.getParent() != null) {
                dm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        qsa qsaVar = this.F;
        if (qsaVar != null) {
            qsaVar.d();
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
        csc cscVar = this.m;
        if (cscVar != null) {
            cscVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        qsa qsaVar = this.b0;
        if (qsaVar != null) {
            qsaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        dm1 dm1Var = this.a;
        dm1Var.invalidate();
        if (dm1Var.getParent() instanceof View) {
            ((View) dm1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        dm1 dm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            qsa qsaVar = this.Z;
            if (qsaVar != null) {
                qsaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            dm1Var.invalidate();
            if (dm1Var.getParent() instanceof View) {
                ((View) dm1Var.getParent()).invalidate();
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
        mn mnVar = this.K;
        if (z4) {
            mnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            mnVar.e(true, 1.0f);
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
            dm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            mnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            mnVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            bsc bscVar = this.d0;
            bscVar.v = 0L;
            if (bscVar.d() || this.d0.c()) {
                bsc bscVar2 = this.d0;
                bscVar2.b = -1L;
                bscVar2.c = -1L;
            }
            dm1Var.invalidate();
        } else {
            bsc bscVar3 = this.d0;
            if (bscVar3 != null && this.e0 == 0 && !bscVar3.d() && !this.d0.c()) {
                this.d0.a();
                dm1Var.invalidate();
            }
        }
        int v0 = z5 ? brb.v0(brb.q7, this.b) : z ? -15352320 : -11814402;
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
            dm1Var.invalidate();
        }
        String M0 = z5 ? nd6.M0(2131742578, null) : z ? nd6.M0(2131742576, null) : nd6.M0(2131742577, null);
        asc ascVar = this.I;
        if (z6) {
            ascVar.h(10, M0, true);
        } else {
            ascVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749229));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        zl zlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new qnb(spannableStringBuilder, 16.0f, hm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = kuc.f(kuc.d(str2.toUpperCase(locale)));
        qnb qnbVar = new qnb("", 9.3f, hm.n1("fonts/rmono.ttf"));
        qnbVar.l(2);
        this.o0 = qnbVar;
        qnbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            qnb qnbVar2 = new qnb("", 10.0f, Typeface.create(hm.n1("fonts/rmono.ttf"), 1));
            this.p0 = qnbVar2;
            qnbVar2.p(TextUtils.ellipsize(hm.J2(str.toUpperCase(locale)), this.p0.a, hm.L(206.0f) - hm.L(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        qnb qnbVar3 = new qnb("", 12.0f, null);
        qnbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar3.a();
        qnbVar3.o(hm.L(184.0f));
        this.q0 = qnbVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            qnbVar3.p(uw3.m(tL_messageActionGramTransfer.comment, qnbVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        spb spbVar = new spb();
        spbVar.a |= 256;
        spannableStringBuilder2.setSpan(new tpb(spbVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        isa.c(dm1Var, this.q0.b, stack, arrayList);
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
            ((isa) obj).invalidateSelf();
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
        csc cscVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        cscVar.r = f;
        cscVar.s = f2;
        cscVar.w = z;
        cscVar.x = z2;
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
