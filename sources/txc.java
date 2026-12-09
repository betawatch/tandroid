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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class txc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public fya F;
    public ValueAnimator G;
    public boolean H;
    public final qxc I;
    public final gn J;
    public final gn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final gn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final e61 Y;
    public fya Z;
    public final pm1 a;
    public float a0;
    public final iwb b;
    public fya b0;
    public float c0;
    public rxc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final d0d k;
    public so1 k0;
    public final ia9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public sxc m;
    public boolean m0;
    public boolean n;
    public dtb n0;
    public boolean o;
    public dtb o0;
    public float p;
    public dtb p0;
    public float q;
    public dtb q0;
    public float r;
    public boolean r0;
    public float s;
    public im1 s0;
    public float t;
    public int t0;
    public final tl u0;
    public long v;
    public int v0;
    public final gn w0;
    public final oxc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final c3d u = new c3d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public txc(pm1 pm1Var, iwb iwbVar) {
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
        this.u0 = new tl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new oxc();
        this.a = pm1Var;
        this.b = iwbVar;
        this.i = pm1Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = pm1Var.getContext();
        d0d d0dVar = d0d.H;
        if (d0dVar == null) {
            d0dVar = new d0d(context.getApplicationContext());
            d0d.H = d0dVar;
        }
        this.k = d0dVar;
        ia9 ia9Var = new ia9(R.raw.wallet_diamond_white, bm.M(42.0f), bm.M(42.0f), false, null);
        this.l = ia9Var;
        ia9Var.N(pm1Var);
        ia9Var.G(0);
        pm1Var.addOnAttachStateChangeListener(new dn0(this, pm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.0f));
        byte b = 7;
        im1 im1Var = new im1(pm1Var, b);
        t63 t63Var = t63.h;
        this.Q = new gn(1.0f, im1Var, 0L, 180L, t63Var);
        this.K = new gn(new im1(pm1Var, b), 320L, t63Var, 0);
        this.J = new gn(new im1(pm1Var, b), 320L, t63Var, 0);
        qxc qxcVar = new qxc(pm1Var, pm1Var);
        this.I = qxcVar;
        qxcVar.y = -1;
        x25.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(bm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{16777215, nwb.r1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-bm.M(10.0f), 0.0f, bm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        e61 e61Var = new e61(pm1Var);
        this.Y = e61Var;
        e61Var.f = new pxc(this, (byte) 0);
        this.w0 = new gn(1.0f, new im1(pm1Var, b), 0L, 400L, t63Var);
    }

    public static int h() {
        return bm.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            fya fyaVar = new fya(new fo4(this.C));
            this.F = fyaVar;
            gya gyaVar = new gya(f);
            gyaVar.a(0.55f);
            gyaVar.b(280.0f);
            fyaVar.m = gyaVar;
            this.F.f(0.001f);
            this.F.b(new nxc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        pm1 pm1Var = this.a;
        if (pm1Var.isShown()) {
            bm.Z3(pm1Var);
        }
        fya fyaVar = this.Z;
        if (fyaVar != null) {
            fyaVar.d();
        }
        fya fyaVar2 = new fya(new fo4(this.a0));
        this.Z = fyaVar2;
        gya gyaVar = new gya(1.0f);
        gyaVar.a(0.55f);
        gyaVar.b(280.0f);
        fyaVar2.m = gyaVar;
        this.Z.f(0.001f);
        fya fyaVar3 = this.Z;
        fyaVar3.a = -3.0f;
        fyaVar3.b(new nxc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, bm.M(4.0f) * this.c0);
        e61 e61Var = this.Y;
        canvas.scale(kwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0), kwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0), (bm.M(206.0f) / 2.0f) + f, f2 + bm.M(70.0f));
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
        c3d c3dVar;
        boolean z;
        boolean z2;
        ia9 ia9Var;
        dtb dtbVar;
        Canvas canvas2;
        rxc rxcVar;
        float e;
        boolean z3;
        float f3;
        float e2;
        long j;
        float f4;
        sxc sxcVar;
        canvas.save();
        e61 e61Var = this.Y;
        float z4 = kwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0);
        float B = kwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0);
        float M = bm.M(4.0f) * this.c0;
        c(canvas, 0.0f, 0.0f);
        float M2 = bm.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, bm.M(206.0f) - M2, bm.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        pm1 pm1Var = this.a;
        d0d d0dVar = this.k;
        if (quickReject) {
            f = 4.0f;
        } else {
            Handler handler = d0dVar.d;
            f = 4.0f;
            Sensor sensor = d0dVar.b;
            if (sensor != null && pm1Var.isAttachedToWindow() && pm1Var.isShown() && pm1Var.getWindowVisibility() == 0) {
                f2 = 206.0f;
                d0dVar.e.put(pm1Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!d0dVar.r) {
                    d0dVar.s = false;
                    boolean registerListener = d0dVar.a.registerListener(d0dVar, sensor, 1, handler);
                    d0dVar.r = registerListener;
                    if (registerListener) {
                        handler.postDelayed(d0dVar.G, 250L);
                    }
                }
                this.j.rewind();
                Path path = this.j;
                float M3 = bm.M(16.0f);
                float M4 = bm.M(16.0f);
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, M3, M4, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((bm.M(10.0f) * d0dVar.E) + rectF.centerX(), (bm.M(8.0f) * d0dVar.F) + rectF.centerY());
                q();
                canvas.rotate((d0dVar.F * 6.0f) + (d0dVar.E * 14.0f) + this.R);
                float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + bm.M(16.0f);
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
                int M5 = bm.M(42.0f);
                float f5 = M5 / 2.0f;
                int round = Math.round(rectF.centerX() - f5);
                float h = lu2.h(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M6 = rectF.top + bm.M(8.0f);
                int round2 = Math.round((((rectF.centerY() - f5) - M6) * h) + M6);
                int i = round + M5;
                int i2 = M5 + round2;
                ia9 ia9Var2 = this.l;
                ia9Var2.setBounds(round, round2, i, i2);
                boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                Rect bounds = ia9Var2.getBounds();
                Rect rect = this.w;
                rect.set(bounds);
                c3dVar = this.u;
                if (c3dVar.d()) {
                    canvas.save();
                    canvas.clipPath(this.j);
                    canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                    c3dVar.c(canvas);
                    canvas.restore();
                    pm1Var.postInvalidateOnAnimation();
                }
                p();
                if (this.m != null) {
                    float exactCenterX = ((rect.exactCenterX() - (bm.M(f2) / 2.0f)) * z4) + (bm.M(f2) / 2.0f);
                    float A = bh4.A(rect.exactCenterY(), bm.M(70.0f), B, M + bm.M(70.0f));
                    this.m.setTranslationX((this.p + exactCenterX) - f5);
                    this.m.setTranslationY((this.q + A) - f5);
                    this.m.setScaleX(z4 * this.C);
                    this.m.setScaleY(B * this.C);
                }
                z = quickReject2 && (sxcVar = this.m) != null && sxcVar.n;
                if (!z) {
                    ia9Var2.stop();
                    this.H = false;
                } else if (!this.H && !quickReject2) {
                    z2 = true;
                    this.H = true;
                    ia9Var = ia9Var2;
                    ia9Var.P(true, 0.0f);
                    ia9Var.start();
                    if (!z && !this.E) {
                        ia9Var.draw(canvas);
                    }
                    dtbVar = this.n0;
                    if (dtbVar != null) {
                        float j2 = dtbVar.j();
                        float width = rectF.width() - bm.M(16.0f);
                        float f6 = j2 > width ? width / j2 : 1.0f;
                        float h2 = (this.n0.h() / 2.0f) + rectF.top + bm.M(55.0f);
                        canvas.save();
                        canvas.scale(f6, f6, rectF.centerX(), h2);
                        this.n0.c(rectF.centerX() - (j2 / 2.0f), h2, 1.0f, -1, canvas);
                        canvas.restore();
                    }
                    if (this.o0 != null) {
                        float M7 = (bm.M(f2) - this.o0.j()) / 2.0f;
                        float M8 = (rectF.bottom - bm.M(7.0f)) - this.o0.h();
                        dtb dtbVar2 = this.p0;
                        if (dtbVar2 != null) {
                            dtbVar2.c((bm.M(f2) - this.p0.j()) / 2.0f, (M8 - bm.M(f)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                        }
                        this.o0.c(M7, M8 + bm.M(1.0f), 1.0f, 268435455, canvas);
                        this.o0.c(M7, M8, 1.0f, e3 < 1.0f ? vo2.f(e3, -16693808, -16693808) : -16693808, canvas);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                    }
                    rxcVar = this.d0;
                    if (rxcVar != null && !rxcVar.c()) {
                        if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                            this.d0.a();
                            this.f0 = z2;
                        }
                        float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                        RectF rectF2 = this.g;
                        rectF2.set(rectF);
                        rectF2.inset(strokeWidth, strokeWidth);
                        float max3 = Math.max(0.0f, bm.M(16.0f) - strokeWidth);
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
                    gn gnVar = this.K;
                    e = gnVar.e(false, f7);
                    z3 = this.h0;
                    iwb iwbVar = this.b;
                    if (!z3 || this.i0 || z5) {
                        f3 = 255.0f;
                    } else {
                        boolean z6 = this.y0;
                        gn gnVar2 = this.J;
                        if (z6 && gnVar2.c >= 1.0f) {
                            this.U = nwb.w0(nwb.q7, iwbVar);
                        }
                        float e4 = gnVar2.e(false, 1.0f);
                        int f8 = e4 >= 1.0f ? this.U : vo2.f(e4, this.T, this.U);
                        this.V = f8;
                        qxc qxcVar = this.I;
                        qxcVar.f(f8);
                        f3 = 255.0f;
                        qxcVar.setBounds(((int) rectF.right) - bm.M(46.0f), ((int) rectF.top) - bm.M(2.0f), bm.M(2.0f) + ((int) rectF.right), bm.M(46.0f) + ((int) rectF.top));
                        canvas2.save();
                        if (e < 1.0f) {
                            float exactCenterX2 = qxcVar.getBounds().exactCenterX();
                            f4 = 48.0f;
                            float exactCenterY = qxcVar.getBounds().exactCenterY();
                            j = 0;
                            float M9 = bm.M(48.0f) * 0.70710677f * e;
                            canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                            canvas2.clipRect(exactCenterX2 - M9, exactCenterY - bm.M(48.0f), M9 + exactCenterX2, bm.M(48.0f) + exactCenterY);
                            canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                        } else {
                            j = 0;
                            f4 = 48.0f;
                        }
                        qxcVar.draw(canvas2);
                        float f9 = this.U == -15352320 ? e4 : this.T == -15352320 ? 1.0f - e4 : 0.0f;
                        if (f9 > 0.0f) {
                            Rect bounds2 = qxcVar.getBounds();
                            canvas2.save();
                            canvas2.translate(bounds2.right - bm.M(f4), bounds2.top);
                            canvas2.clipPath(this.W);
                            Paint paint = this.X;
                            paint.setAlpha((int) (f9 * 255.0f));
                            canvas2.drawPath(this.W, paint);
                            canvas2.restore();
                        }
                        if (e < 1.0f || gnVar.i) {
                            this.M = true;
                            this.N = 0L;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (this.M) {
                                this.M = false;
                                this.N = elapsedRealtime + 500;
                                pm1Var.postInvalidateDelayed(500L);
                            }
                            long j3 = this.N;
                            if (j3 != j && elapsedRealtime >= j3) {
                                float f10 = (elapsedRealtime - j3) / 600.0f;
                                if (f10 >= 1.0f) {
                                    this.N = j;
                                } else {
                                    Rect bounds3 = qxcVar.getBounds();
                                    canvas2.save();
                                    canvas2.translate(bounds3.right - bm.M(f4), bounds3.top);
                                    canvas2.clipPath(this.W);
                                    canvas2.rotate(45.0f);
                                    float M10 = bm.M(10.0f);
                                    float f11 = -M10;
                                    canvas2.translate(nq1.i(M10, 2.0f, bm.M(f4) * 1.4142135f, f10, f11), 0.0f);
                                    canvas2.drawRect(f11, -bm.M(f4), M10, bm.M(f4), this.L);
                                    canvas2.restore();
                                    pm1Var.postInvalidateOnAnimation();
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
                        float O = rectF.right - bm.O(15.5f);
                        float O2 = bm.O(15.5f) + rectF.top;
                        canvas2.drawCircle(O, O2, bm.O(5.0f), paint2);
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                        float f12 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                        canvas2.save();
                        canvas2.rotate(f12, O, O2);
                        canvas2.drawLine(O, O2, O, O2 - bm.O(f), paint2);
                        canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f12, O, O2);
                        canvas2.drawLine(O, O2, bm.O(2.5f) + O, O2, paint2);
                        canvas2.restore();
                        pm1Var.postInvalidateOnAnimation();
                    }
                    if (this.q0 != null) {
                        int w0 = nwb.i1(iwbVar) ? nwb.w0(nwb.Fa, iwbVar) : -1;
                        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                            canvas2.save();
                            canvas2.translate((bm.M(f2) - this.q0.j()) / 2.0f, bm.M(143.0f));
                            ArrayList arrayList = this.c;
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                wxa wxaVar = (wxa) obj;
                                wxaVar.h(w0);
                                wxaVar.draw(canvas2);
                            }
                            canvas2.restore();
                        } else {
                            this.q0.c((bm.M(f2) - this.q0.j()) / 2.0f, bm.M(143.0f), 1.0f, w0, canvas);
                        }
                    }
                    canvas.restore();
                }
                ia9Var = ia9Var2;
                z2 = true;
                if (!z) {
                    ia9Var.draw(canvas);
                }
                dtbVar = this.n0;
                if (dtbVar != null) {
                }
                if (this.o0 != null) {
                }
                rxcVar = this.d0;
                if (rxcVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = z2;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, bm.M(16.0f) - strokeWidth2);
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
                gn gnVar3 = this.K;
                e = gnVar3.e(false, f7);
                z3 = this.h0;
                iwb iwbVar2 = this.b;
                if (z3) {
                }
                f3 = 255.0f;
                int i32 = 0;
                e2 = this.Q.e(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - e) * e2 * f3);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - bm.O(15.5f);
                    float O22 = bm.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, bm.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f122 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f122, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - bm.O(f), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f122, O3, O22);
                    canvas2.drawLine(O3, O22, bm.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    pm1Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f2 = 206.0f;
        this.j.rewind();
        Path path2 = this.j;
        float M32 = bm.M(16.0f);
        float M42 = bm.M(16.0f);
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRoundRect(rectF, M32, M42, direction2);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((bm.M(10.0f) * d0dVar.E) + rectF.centerX(), (bm.M(8.0f) * d0dVar.F) + rectF.centerY());
        q();
        canvas.rotate((d0dVar.F * 6.0f) + (d0dVar.E * 14.0f) + this.R);
        float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + bm.M(16.0f);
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
        int M52 = bm.M(42.0f);
        float f52 = M52 / 2.0f;
        int round4 = Math.round(rectF.centerX() - f52);
        float h3 = lu2.h(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M62 = rectF.top + bm.M(8.0f);
        int round22 = Math.round((((rectF.centerY() - f52) - M62) * h3) + M62);
        int i4 = round4 + M52;
        int i22 = M52 + round22;
        ia9 ia9Var22 = this.l;
        ia9Var22.setBounds(round4, round22, i4, i22);
        boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
        Rect bounds4 = ia9Var22.getBounds();
        Rect rect2 = this.w;
        rect2.set(bounds4);
        c3dVar = this.u;
        if (c3dVar.d()) {
        }
        p();
        if (this.m != null) {
        }
        if (quickReject22) {
        }
        if (!z) {
        }
        ia9Var = ia9Var22;
        z2 = true;
        if (!z) {
        }
        dtbVar = this.n0;
        if (dtbVar != null) {
        }
        if (this.o0 != null) {
        }
        rxcVar = this.d0;
        if (rxcVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 != null) {
        }
        if (this.h0) {
        }
        gn gnVar32 = this.K;
        e = gnVar32.e(false, f7);
        z3 = this.h0;
        iwb iwbVar22 = this.b;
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
        rxc rxcVar = new rxc(this, this.b);
        this.d0 = rxcVar;
        rxcVar.g(4969977, nwb.r1(0.125f, -11807239), 4969977, nwb.r1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(bm.O(2.0f));
        rxc rxcVar2 = this.d0;
        rxcVar2.t = 2.0f;
        rxcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            gn gnVar = this.K;
            if (gnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            gnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            so1 so1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (so1Var != null) {
                bm.g3(so1Var, 1L);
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
        sxc sxcVar = this.m;
        if (sxcVar != null) {
            sxcVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        pm1 pm1Var = this.a;
        if (pm1Var.getParent() != null) {
            pm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(t63.h);
        this.G.addUpdateListener(new rz1(this, IEEEremainder, IEEEremainder2, (byte) 8));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            pm1 pm1Var = this.a;
            if (pm1Var.getParent() != null) {
                pm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        fya fyaVar = this.F;
        if (fyaVar != null) {
            fyaVar.d();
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
        sxc sxcVar = this.m;
        if (sxcVar != null) {
            sxcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        fya fyaVar = this.b0;
        if (fyaVar != null) {
            fyaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        pm1 pm1Var = this.a;
        pm1Var.invalidate();
        if (pm1Var.getParent() instanceof View) {
            ((View) pm1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        pm1 pm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            fya fyaVar = this.Z;
            if (fyaVar != null) {
                fyaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            pm1Var.invalidate();
            if (pm1Var.getParent() instanceof View) {
                ((View) pm1Var.getParent()).invalidate();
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
        gn gnVar = this.K;
        if (z4) {
            gnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            gnVar.e(true, 1.0f);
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
            pm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            gnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            gnVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        this.S = z6 ? SystemClock.elapsedRealtime() : 0L;
        if (z6) {
            e();
            rxc rxcVar = this.d0;
            rxcVar.v = 0L;
            if (rxcVar.d() || this.d0.c()) {
                rxc rxcVar2 = this.d0;
                rxcVar2.b = -1L;
                rxcVar2.c = -1L;
            }
            pm1Var.invalidate();
        } else {
            rxc rxcVar3 = this.d0;
            if (rxcVar3 != null && this.e0 == 0 && !rxcVar3.d() && !this.d0.c()) {
                this.d0.a();
                pm1Var.invalidate();
            }
        }
        int w0 = z5 ? nwb.w0(nwb.q7, this.b) : z ? -15352320 : -11814402;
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
            pm1Var.invalidate();
        }
        String M0 = z5 ? kh6.M0(2131742484, null) : z ? kh6.M0(2131742482, null) : kh6.M0(2131742483, null);
        qxc qxcVar = this.I;
        if (z6) {
            qxcVar.h(10, M0, true);
        } else {
            qxcVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749245));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        tl tlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new dtb(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = b0d.f(b0d.d(str2.toUpperCase(locale)));
        dtb dtbVar = new dtb("", 9.3f, bm.q1("fonts/rmono.ttf"));
        dtbVar.l(2);
        this.o0 = dtbVar;
        dtbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            dtb dtbVar2 = new dtb("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
            this.p0 = dtbVar2;
            dtbVar2.p(TextUtils.ellipsize(bm.M2(str.toUpperCase(locale)), this.p0.a, bm.M(206.0f) - bm.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        dtb dtbVar3 = new dtb("", 12.0f, null);
        dtbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar3.a();
        dtbVar3.o(bm.M(184.0f));
        this.q0 = dtbVar3;
        if ((!tL_messageActionGramTransfer.comment_encrypted && !tL_messageActionGramTransfer.comment_encrypted_preparing) || this.m0) {
            dtbVar3.p(dy3.m(tL_messageActionGramTransfer.comment, dtbVar3.a.getFontMetricsInt(), false, null, 0));
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        for (int i3 = 0; i3 < 25; i3++) {
            sb.append("a");
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
        fvb fvbVar = new fvb();
        fvbVar.a |= 256;
        spannableStringBuilder2.setSpan(new gvb(fvbVar, 0), 0, spannableStringBuilder2.length(), 33);
        this.q0.p(spannableStringBuilder2);
        wxa.c(pm1Var, this.q0.b, stack, arrayList);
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
            ((wxa) obj).invalidateSelf();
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
        sxc sxcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        sxcVar.r = f;
        sxcVar.s = f2;
        sxcVar.w = z;
        sxcVar.x = z2;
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
