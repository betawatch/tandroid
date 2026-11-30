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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class dtc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public pta F;
    public ValueAnimator G;
    public boolean H;
    public final atc I;
    public final mm J;
    public final mm K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final mm Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final w41 Y;
    public pta Z;
    public final fl1 a;
    public float a0;
    public final trb b;
    public pta b0;
    public float c0;
    public btc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final nvc k;
    public in1 k0;
    public final p59 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public ctc m;
    public boolean m0;
    public boolean n;
    public mob n0;
    public boolean o;
    public mob o0;
    public float p;
    public mob p0;
    public float q;
    public mob q0;
    public float r;
    public boolean r0;
    public float s;
    public yk1 s0;
    public float t;
    public int t0;
    public final zk u0;
    public long v;
    public int v0;
    public final mm w0;
    public final ysc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final myc u = new myc();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dtc(fl1 fl1Var, trb trbVar) {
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
        this.u0 = new zk(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new ysc();
        this.a = fl1Var;
        this.b = trbVar;
        this.i = fl1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = fl1Var.getContext();
        nvc nvcVar = nvc.H;
        if (nvcVar == null) {
            nvcVar = new nvc(context.getApplicationContext());
            nvc.H = nvcVar;
        }
        this.k = nvcVar;
        p59 p59Var = new p59(R.raw.wallet_diamond_white, hl.M(42.0f), hl.M(42.0f), false, null);
        this.l = p59Var;
        p59Var.M(fl1Var);
        p59Var.F(0);
        fl1Var.addOnAttachStateChangeListener(new vl0(this, fl1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(hl.O(1.0f));
        byte b = 7;
        yk1 yk1Var = new yk1(fl1Var, b);
        v43 v43Var = v43.h;
        this.Q = new mm(1.0f, yk1Var, 0L, 180L, v43Var);
        this.K = new mm(new yk1(fl1Var, b), 320L, v43Var, 0);
        this.J = new mm(new yk1(fl1Var, b), 320L, v43Var, 0);
        atc atcVar = new atc(fl1Var, fl1Var);
        this.I = atcVar;
        atcVar.y = -1;
        nz4.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hl.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(hl.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, hl.M(48.0f), hl.M(48.0f), new int[]{16777215, xrb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-hl.M(10.0f), 0.0f, hl.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        w41 w41Var = new w41(fl1Var);
        this.Y = w41Var;
        w41Var.f = new zsc(this, (byte) 0);
        this.w0 = new mm(1.0f, new yk1(fl1Var, b), 0L, 400L, v43Var);
    }

    public static int h() {
        return hl.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            pta ptaVar = new pta(new yl4(this.C));
            this.F = ptaVar;
            qta qtaVar = new qta(f);
            qtaVar.a(0.55f);
            qtaVar.b(280.0f);
            ptaVar.m = qtaVar;
            this.F.f(0.001f);
            this.F.b(new xsc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        fl1 fl1Var = this.a;
        if (fl1Var.isShown()) {
            hl.X3(fl1Var);
        }
        pta ptaVar = this.Z;
        if (ptaVar != null) {
            ptaVar.d();
        }
        pta ptaVar2 = new pta(new yl4(this.a0));
        this.Z = ptaVar2;
        qta qtaVar = new qta(1.0f);
        qtaVar.a(0.55f);
        qtaVar.b(280.0f);
        ptaVar2.m = qtaVar;
        this.Z.f(0.001f);
        pta ptaVar3 = this.Z;
        ptaVar3.a = -3.0f;
        ptaVar3.b(new xsc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, hl.M(4.0f) * this.c0);
        w41 w41Var = this.Y;
        canvas.scale(irb.A(this.c0, 0.012f, 1.0f, w41Var.a(0.025f) * this.a0), irb.B(this.c0, 0.04f, 1.0f, w41Var.a(0.025f) * this.a0), (hl.M(206.0f) / 2.0f) + f, f2 + hl.M(70.0f));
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
        myc mycVar;
        boolean z;
        boolean z2;
        mob mobVar;
        Canvas canvas2;
        btc btcVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        ctc ctcVar;
        canvas.save();
        w41 w41Var = this.Y;
        float A = irb.A(this.c0, 0.012f, 1.0f, w41Var.a(0.025f) * this.a0);
        float B = irb.B(this.c0, 0.04f, 1.0f, w41Var.a(0.025f) * this.a0);
        float M = hl.M(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float M2 = hl.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, hl.M(206.0f) - M2, hl.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        fl1 fl1Var = this.a;
        nvc nvcVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = nvcVar.d;
            f = 4.0f;
            Sensor sensor = nvcVar.b;
            if (sensor != null && fl1Var.isAttachedToWindow() && fl1Var.isShown() && fl1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                nvcVar.e.put(fl1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!nvcVar.r) {
                    nvcVar.s = false;
                    boolean registerListener = nvcVar.a.registerListener(nvcVar, sensor, 1, handler);
                    nvcVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(nvcVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float M3 = hl.M(16.0f);
                float M4 = hl.M(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, M3, M4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((hl.M(10.0f) * nvcVar.E) + rectF.centerX(), (hl.M(8.0f) * nvcVar.F) + rectF.centerY());
                q();
                canvas.rotate((nvcVar.F * 6.0f) + (nvcVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + hl.M(16.0f);
                Drawable drawable = this.i;
                int max = Math.max(1, drawable.getIntrinsicWidth());
                int max2 = Math.max(1, drawable.getIntrinsicHeight());
                float min = hypot / Math.min(max, max2);
                int ceil = (int) Math.ceil(max * min);
                int ceil2 = (int) Math.ceil(max2 * min);
                float e3 = this.w0.e(false, 1.0f);
                drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                drawable.draw(canvas);
                this.t0 = e3 < 1.0f ? fn2.f(e3, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M5 = hl.M(42.0f);
                float f5 = M5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float max3 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
                float M6 = rectF.top + hl.M(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - M6) * max3) + M6);
                int i = round + M5;
                int i2 = M5 + round2;
                p59 p59Var = this.l;
                p59Var.setBounds(round, round2, i, i2);
                boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                Rect bounds = p59Var.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                mycVar = this.u;
                if (mycVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    mycVar.c(canvas);
                    canvas.restore();
                    fl1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (hl.M(f2) / 2.0f)) * A) + (hl.M(f2) / 2.0f);
                    float A2 = se4.A(rect.exactCenterY(), hl.M(70.0f), B, M + hl.M(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A2) - f5);
                    this.m.setScaleX(this.C * A);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (ctcVar = this.m) != null && ctcVar.n;
                if (!z) {
                    p59Var.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    p59Var.O(true, 0.0f);
                    p59Var.start();
                    if (!z && !this.E) {
                        p59Var.draw(canvas);
                    }
                    mobVar = this.n0;
                    if (mobVar != null) {
                        float j2 = mobVar.j();
                        float width = rectF.width() - hl.M(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h = (this.n0.h() / 2.0f) + rectF.top + hl.M(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float M7 = (hl.M(f2) - this.o0.j()) / 2.0f;
                        float M8 = (rectF.bottom - hl.M(7.0f)) - this.o0.h();
                        mob mobVar2 = this.p0;
                        if (mobVar2 != null) {
                            mobVar2.c((hl.M(f2) - this.p0.j()) / 2.0f, (M8 - hl.M(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(M7, M8 + hl.M(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(M7, M8, 1.0f, e3 < 1.0f ? fn2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    btcVar = this.d0;
                    if (btcVar != null && !btcVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max4 = Math.max(0.0f, hl.M(16.0f) - strokeWidth);
                        this.h.rewind();
                        this.h.addRoundRect(rectF2, max4, max4, direction);
                        this.d0.e(rectF);
                        this.d0.draw(canvas2);
                        if (this.e0 != 0 && this.d0.c()) {
                            this.e0 = 0L;
                        }
                    }
                    ValueAnimator valueAnimator = this.j0;
                    boolean z4 = (valueAnimator != null || valueAnimator.getCurrentPlayTime() >= 1000) ? false : z2;
                    float f7 = (!this.h0 || this.i0 || z4) ? 0.0f : 1.0f;
                    mm mmVar = this.K;
                    e = mmVar.e(false, f7);
                    z3 = this.h0;
                    trb trbVar = this.b;
                    if (!z3 || this.i0 || z4) {
                        f3 = 255.0f;
                    } else {
                        boolean z5 = this.y0;
                        mm mmVar2 = this.J;
                        if (z5 && mmVar2.c >= 1.0f) {
                            this.U = xrb.v0(xrb.q7, trbVar);
                        }
                        float e4 = mmVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : fn2.f(e4, this.T, this.U);
                        this.V = f8;
                        atc atcVar = this.I;
                        atcVar.f(f8);
                        f3 = 255.0f;
                        atcVar.setBounds(((int) rectF.right) - hl.M(46.0f), ((int) rectF.top) - hl.M(2.0f), hl.M(2.0f) + ((int) rectF.right), hl.M(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = atcVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = atcVar.getBounds().exactCenterY();
                            j = 0;
                            float M9 = hl.M(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - M9, exactCenterY - hl.M(48.0f), M9 + exactCenterX2, hl.M(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        atcVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = atcVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - hl.M(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || mmVar.i) {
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
                                    Rect bounds3 = atcVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - hl.M(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float M10 = hl.M(10.0f);
                                    float f11 = -M10;
                                    canvas2.translate(dp1.g(M10, 2.0f, hl.M(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -hl.M(f4), M10, hl.M(f4), this.L);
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
                        float O = rectF.right - hl.O(15.5f);
                        float O2 = hl.O(15.5f) + rectF.top;
                        canvas2.drawCircle(O, O2, hl.O(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, O, O2);
                        canvas2.drawLine(O, O2, O, O2 - hl.O(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, O, O2);
                        canvas2.drawLine(O, O2, hl.O(2.5f) + O, O2, paint2);
                        canvas2.restore();
                        fl1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int v0 = xrb.g1(trbVar) ? xrb.v0(xrb.Fa, trbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((hl.M(f2) - this.q0.j()) / 2.0f, hl.M(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                hta htaVar = (hta) obj;
                                htaVar.i(v0);
                                htaVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((hl.M(f2) - this.q0.j()) / 2.0f, hl.M(143.0f), 1.0f, v0, canvas);
                        }
                    }
                    canvas.restore();
                }
                z2 = true;
                if (!z) {
                    p59Var.draw(canvas);
                }
                mobVar = this.n0;
                if (mobVar != null) {
                }
                if (this.o0 != null) {
                }
                btcVar = this.d0;
                if (btcVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max42 = Math.max(0.0f, hl.M(16.0f) - strokeWidth2);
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
                mm mmVar3 = this.K;
                e = mmVar3.e(false, f7);
                z3 = this.h0;
                trb trbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i32 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - hl.O(15.5f);
                    float O22 = hl.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, hl.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - hl.O(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, O3, O22);
                    canvas2.drawLine(O3, O22, hl.O(2.5f) + O3, O22, paint22);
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
        float M32 = hl.M(16.0f);
        float M42 = hl.M(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, M32, M42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((hl.M(10.0f) * nvcVar.E) + rectF.centerX(), (hl.M(8.0f) * nvcVar.F) + rectF.centerY());
        q();
        canvas.rotate((nvcVar.F * 6.0f) + (nvcVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + hl.M(16.0f);
        Drawable drawable2 = this.i;
        int max5 = Math.max(1, drawable2.getIntrinsicWidth());
        int max22 = Math.max(1, drawable2.getIntrinsicHeight());
        float min2 = hypot2 / Math.min(max5, max22);
        int ceil3 = (int) Math.ceil(max5 * min2);
        int ceil22 = (int) Math.ceil(max22 * min2);
        float e32 = this.w0.e(false, 1.0f);
        drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
        drawable2.draw(canvas);
        this.t0 = e32 < 1.0f ? fn2.f(e32, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M52 = hl.M(42.0f);
        float f52 = M52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float max32 = Math.max(0.0f, Math.min(1.0f, (this.C - 1.0f) / 2.0f));
        float M62 = rectF.top + hl.M(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - M62) * max32) + M62);
        int i4 = round4 + M52;
        int i22 = M52 + round22;
        p59 p59Var2 = this.l;
        p59Var2.setBounds(round4, round22, i4, i22);
        boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
        Rect bounds4 = p59Var2.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        mycVar = this.u;
        if (mycVar.d()) {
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
        mobVar = this.n0;
        if (mobVar != null) {
        }
        if (this.o0 != null) {
        }
        btcVar = this.d0;
        if (btcVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        mm mmVar32 = this.K;
        e = mmVar32.e(false, f7);
        z3 = this.h0;
        trb trbVar22 = this.b;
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
        btc btcVar = new btc(this, this.b);
        this.d0 = btcVar;
        btcVar.g(4969977, xrb.p1(0.125f, -11807239), 4969977, xrb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(hl.O(2.0f));
        btc btcVar2 = this.d0;
        btcVar2.t = 2.0f;
        btcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            mm mmVar = this.K;
            if (mmVar.i) {
                this.M = false;
                this.N = 0L;
            }
            mmVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            in1 in1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (in1Var != null) {
                hl.e3(in1Var, 1L);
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
        ctc ctcVar = this.m;
        if (ctcVar != null) {
            ctcVar.setAlpha(z ? 0.0f : 1.0f);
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
        this.G.setInterpolator(v43.h);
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
        pta ptaVar = this.F;
        if (ptaVar != null) {
            ptaVar.d();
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
        ctc ctcVar = this.m;
        if (ctcVar != null) {
            ctcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        pta ptaVar = this.b0;
        if (ptaVar != null) {
            ptaVar.d();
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
            pta ptaVar = this.Z;
            if (ptaVar != null) {
                ptaVar.d();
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
        mm mmVar = this.K;
        if (z4) {
            mmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            mmVar.e(true, 1.0f);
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
            mmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            mmVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            btc btcVar = this.d0;
            btcVar.v = 0L;
            if (btcVar.d() || this.d0.c()) {
                btc btcVar2 = this.d0;
                btcVar2.b = -1L;
                btcVar2.c = -1L;
            }
            fl1Var.invalidate();
        } else {
            btc btcVar3 = this.d0;
            if (btcVar3 != null && this.e0 == 0 && !btcVar3.d() && !this.d0.c()) {
                this.d0.a();
                fl1Var.invalidate();
            }
        }
        int v0 = z5 ? xrb.v0(xrb.q7, this.b) : z ? -15352320 : -11814402;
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
        String M0 = z5 ? xd6.M0(2131742543, null) : z ? xd6.M0(2131742541, null) : xd6.M0(2131742542, null);
        atc atcVar = this.I;
        if (z6) {
            atcVar.h(10, M0, true);
        } else {
            atcVar.i(10, M0);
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
        zk zkVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zkVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zkVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new mob(spannableStringBuilder, 16.0f, hl.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = lvc.f(lvc.d(str2.toUpperCase(locale)));
        mob mobVar = new mob("", 9.3f, hl.o1("fonts/rmono.ttf"));
        mobVar.l(2);
        this.o0 = mobVar;
        mobVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            mob mobVar2 = new mob("", 10.0f, Typeface.create(hl.o1("fonts/rmono.ttf"), 1));
            this.p0 = mobVar2;
            mobVar2.p(TextUtils.ellipsize(hl.K2(str.toUpperCase(locale)), this.p0.a, hl.M(206.0f) - hl.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        mob mobVar3 = new mob("", 12.0f, null);
        mobVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar3.a();
        mobVar3.o(hl.M(184.0f));
        this.q0 = mobVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            mobVar3.p(bw3.m(tL_messageActionGramTransfer.comment, mobVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        pqb pqbVar = new pqb();
        pqbVar.a |= 256;
        spannableStringBuilder2.setSpan(new qqb(pqbVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        hta.c(fl1Var, this.q0.b, stack, arrayList);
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
            ((hta) obj).invalidateSelf();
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
        ctc ctcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        ctcVar.r = f;
        ctcVar.s = f2;
        ctcVar.w = z;
        ctcVar.x = z2;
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
