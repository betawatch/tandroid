// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class a61 extends View implements qrb {
    public static final int[] a0;
    public static final int[] b0;
    public static long c0;
    public static Long d0;
    public static Long e0;
    public final Paint E;
    public RectF F;
    private Path G;
    public final Paint H;
    public final Paint I;
    public final LinearGradient J;
    public final LinearGradient K;
    public final Matrix L;
    public final Matrix M;
    public final hn N;
    public final hn O;
    public final hn P;
    public final hn Q;
    public yya R;
    public boolean S;
    public boolean T;
    public int U;
    public int[] V;
    public float[] W;
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final mm n;
    public boolean r;
    public final mm s;
    public final y51[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = xrb.ck;
        int i2 = xrb.Yj;
        int i3 = xrb.Zj;
        int i4 = xrb.gk;
        int i5 = xrb.dk;
        int i6 = xrb.ak;
        int i7 = xrb.ek;
        int i8 = xrb.hk;
        int i9 = xrb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        c0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        v43 v43Var = v43.h;
        this.n = new mm(750L, this, v43Var);
        this.r = false;
        this.s = new mm(650L, this, v43Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        hn hnVar = new hn(false, true, true);
        this.N = hnVar;
        hn hnVar2 = new hn(false, true, true);
        this.O = hnVar2;
        hn hnVar3 = new hn(false, true, true);
        this.P = hnVar3;
        hn hnVar4 = new hn(false, true, true);
        this.Q = hnVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new y51[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(xrb.w0(null, xrb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        hnVar.n(0.2f, 450L, v43Var);
        hnVar.B = 0.6f;
        hnVar.u(xrb.w0(null, xrb.G6, false));
        hnVar.x(hl.o());
        hnVar.w(hl.M(32.0f));
        hnVar.b = 17;
        hnVar2.n(0.6f, 450L, v43Var);
        hnVar2.B = 0.6f;
        hnVar2.u(xrb.w0(null, xrb.y6, false));
        hnVar2.w(hl.M(12.0f));
        hnVar2.b = 17;
        hnVar3.n(0.2f, 450L, v43Var);
        hnVar3.B = 0.6f;
        hnVar3.a.setShader(linearGradient2);
        hnVar3.x(hl.o());
        hnVar3.w(hl.M(32.0f));
        hnVar3.b = 17;
        hnVar4.n(0.6f, 450L, v43Var);
        hnVar4.B = 0.6f;
        hnVar4.a.setShader(linearGradient2);
        hnVar4.x(hl.o());
        hnVar4.w(hl.M(12.0f));
        hnVar4.b = 17;
        int i3 = 0;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i3 >= y51VarArr.length) {
                return;
            }
            y51 y51Var = new y51(this);
            y51VarArr[i3] = y51Var;
            int v = xrb.v(xrb.w0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int v2 = xrb.v(xrb.w0(null, iArr[i3], false), 822083583);
            Typeface typeface = hl.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hl.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            y51Var.v = radialGradient;
            Matrix matrix = new Matrix();
            y51Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            y51Var.q.setShader(y51Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, hn hnVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        hnVar.C = (int) (f4 * 255.0f);
        hnVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        hnVar.draw(canvas);
        canvas.restore();
        hnVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return lq7.d3;
    }

    public abstract void c(int i, boolean z);

    public int d() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0721, code lost:
    
        if (r1.equals(r8) != false) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x060f A[EDGE_INSN: B:99:0x060f->B:100:0x060f BREAK  A[LOOP:0: B:22:0x00fa->B:30:0x05f1], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        int i;
        float f3;
        char c2;
        int i2;
        y51[] y51VarArr;
        float f4;
        boolean z;
        boolean z2;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        float f5;
        float f6;
        float f7;
        float f8;
        RectF rectF4;
        float f9;
        float f10;
        RectF rectF5;
        float[] fArr;
        float f11;
        float f12;
        float f13;
        int i3;
        float f14;
        RectF rectF6;
        float f15;
        char c3;
        float f16;
        hn hnVar;
        float f17;
        float f18;
        RectF rectF7;
        y51 y51Var;
        Canvas canvas2 = canvas;
        float e = this.n.e(false, this.h ? 1.0f : 0.0f);
        float e2 = this.s.e(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float S1 = hl.S1(0.0f, hl.O(d()), e2);
        rectF8.inset(S1, S1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float S12 = hl.S1(hl.O(38.0f), hl.O(10.0f), Math.max(e, e2));
        rectF10.inset(S12, S12);
        float V1 = hl.V1(e, 0, hl.M(60.0f));
        if (d0 == null) {
            d0 = Long.valueOf(System.currentTimeMillis());
        }
        boolean z3 = this.h;
        Long l = e0;
        if (z3) {
            if (l != null) {
                e0 = null;
            }
        } else if (l == null) {
            e0 = Long.valueOf(System.currentTimeMillis());
        }
        float currentTimeMillis = ((e0 == null ? System.currentTimeMillis() : r9.longValue()) - d0.longValue()) * 0.6f;
        float[] fArr2 = this.x;
        mi2.a(currentTimeMillis % 5400.0f, fArr2);
        float f19 = fArr2[0];
        float f20 = fArr2[1];
        if (e > 0.0f) {
            c = 1;
            Paint paint = this.E;
            paint.setStrokeWidth(S12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * e));
            i = 0;
            f = e2;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - S12) / 2.0f, paint);
            paint.setAlpha(alpha);
        } else {
            f = e2;
            c = 1;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
            if (f <= 0.0f) {
                c2 = 0;
                i2 = i;
                while (true) {
                    y51VarArr = this.w;
                    if (i2 < y51VarArr.length) {
                        break;
                    }
                    y51 y51Var2 = y51VarArr[i2];
                    mi2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f19), f20);
                    float min2 = Math.min(Math.max(fArr2[c], f19), f20);
                    if (e < f3 || min < min2) {
                        char c4 = c2;
                        float f21 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (e <= f2) {
                            boolean z4 = i;
                            float e3 = y51Var2.e.e(z4, y51Var2.c);
                            abs = y51Var2.f.e(z4, y51Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f21 = e3;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (e < f3) {
                                rectF3 = rectF10;
                                f21 = hl.S1((((float) Math.floor(f20 / 360.0f)) * 360.0f) + y51Var2.e.e(z5, y51Var2.c), f21, e);
                                abs = hl.S1(y51Var2.f.e(z5, y51Var2.d), abs, e);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (y51Var2.e.i || y51Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f22 = f3 - f;
                        float f23 = f3 - e;
                        f5 = S12;
                        hn hnVar2 = y51Var2.k;
                        f6 = e;
                        Paint paint2 = y51Var2.s;
                        Paint paint3 = y51Var2.q;
                        RectF rectF11 = y51Var2.E.y;
                        RectF rectF12 = y51Var2.u;
                        f7 = V1;
                        f8 = f19;
                        float e4 = y51Var2.o.e(false, y51Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-hl.M(9.0f)) * e4, e4 * (-hl.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f21))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f21))) / 4.0d) + rectF12.centerY());
                        float e5 = y51Var2.h.e(false, y51Var2.g) * f22 * f23;
                        float e6 = y51Var2.m.e(false, y51Var2.l);
                        paint3.setAlpha((int) (f22 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, lq7.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = e5;
                            RectF rectF14 = rectF2;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            y51Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f23 / 0.75f) - 0.75f) * e6);
                            y51Var = y51Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, y51Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            hnVar = hnVar2;
                            f18 = width2;
                            f15 = 0.0f;
                        } else {
                            rectF4 = rectF2;
                            f9 = e5;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            float min3 = Math.min(Math.min(f7, (rectF12.width() - rectF3.width()) / 4.0f), (float) ((rectF3.width() / 2.0f) * (abs / 180.0f) * 3.141592653589793d));
                            float width3 = (rectF12.width() - rectF3.width()) / 2.0f;
                            if (y51Var2.x == f21 && y51Var2.y == abs && y51Var2.z == min3 && y51Var2.A == width3 && y51Var2.B == rectF12.width() && y51Var2.C == rectF12.centerX() && y51Var2.D == rectF12.centerY()) {
                                f11 = f21;
                            } else {
                                y51Var2.x = f21;
                                y51Var2.y = abs;
                                y51Var2.z = min3;
                                y51Var2.A = width3;
                                y51Var2.B = rectF12.width();
                                y51Var2.C = rectF12.centerX();
                                y51Var2.D = rectF12.centerY();
                                float f24 = f21 - abs;
                                float f25 = f21 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f26 = min3 * 2.0f;
                                f11 = f21;
                                float width4 = (min3 / ((float) ((rectF12.width() - f26) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f26) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                y51Var2.p.rewind();
                                float f27 = f25 - f24;
                                if (f27 >= 0.5f) {
                                    if (z6) {
                                        f12 = f25;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = tn8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f28 = (float) d2;
                                        float f29 = (float) sin;
                                        rectF11.set(f28 - min3, f29 - min3, f28 + min3, f29 + min3);
                                        y51Var2.p.arcTo(rectF11, (f24 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f25;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    y51Var2.p.arcTo(rectF12, f24 + width4, f27 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f30 = f12 - width4;
                                        float d4 = (float) tn8.d(f(f30), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f30)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        y51Var2.p.arcTo(rectF11, f30, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) tn8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        y51Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    y51Var2.p.arcTo(rectF6, f12 - width5, -(f27 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f31 = f24 + width5;
                                        double d8 = tn8.d(f(f31), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f31)) * d7) + rectF6.centerY();
                                        float f32 = (float) d8;
                                        float f33 = (float) sin4;
                                        rectF11.set(f32 - min3, f33 - min3, f32 + min3, f33 + min3);
                                        y51Var2.p.arcTo(rectF11, f31 + 180.0f, 90.0f);
                                    }
                                    y51Var2.p.close();
                                    y51Var2.p.computeBounds(y51Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    y51Var2.w.reset();
                                    y51Var2.w.setTranslate(centerX, centerY);
                                    y51Var2.v.setLocalMatrix(y51Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, lq7.d4, 31);
                                    canvas2.drawPath(y51Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    hnVar = hnVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    y51Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    y51Var = y51Var2;
                                    canvas2 = canvas;
                                    canvas2.restore();
                                }
                            }
                            f13 = f7;
                            i3 = i2;
                            f14 = abs;
                            rectF6 = rectF3;
                            float centerX2 = rectF12.centerX();
                            float centerY2 = rectF5.centerY();
                            rectF12.width();
                            y51Var2.w.reset();
                            y51Var2.w.setTranslate(centerX2, centerY2);
                            y51Var2.v.setLocalMatrix(y51Var2.w);
                            canvas2.saveLayerAlpha(rectF12, lq7.d4, 31);
                            canvas2.drawPath(y51Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            hnVar = hnVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            y51Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            y51Var = y51Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float e7 = y51Var.j.e(false, y51Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (e7 != f3) {
                            canvas2.save();
                            canvas2.scale(e7, e7, rectF7.centerX(), rectF7.centerY());
                        }
                        hnVar.C = (int) (f9 * 255.0f);
                        hnVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        hnVar.draw(canvas2);
                        if (e7 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = e;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = S12;
                        f7 = V1;
                        f8 = f19;
                        fArr = fArr2;
                        f10 = f20;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    S12 = f5;
                    f20 = f10;
                    rectF10 = rectF3;
                    e = f6;
                    V1 = f7;
                    f19 = f8;
                    fArr2 = fArr;
                    rectF8 = rectF5;
                    rectF9 = rectF4;
                    c = 1;
                    f2 = 0.0f;
                    i = 0;
                }
                float f34 = e;
                RectF rectF15 = rectF8;
                RectF rectF16 = rectF9;
                float f35 = S12;
                f4 = f;
                hn hnVar3 = this.O;
                hn hnVar4 = this.N;
                z = this.d;
                if (z) {
                    float f36 = (f3 - f4) * (f3 - f34);
                    a(canvas2, hnVar4, rectF15.centerX(), rectF15.centerY() - hl.O(5.0f), 1.0f, f36);
                    a(canvas, hnVar3, rectF15.centerX(), hl.O(22.0f) + rectF15.centerY(), 1.0f, f36);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f37 = f3 - f34;
                        float centerX3 = rectF15.centerX() - hl.S1(0.0f, hl.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - hl.S1(hl.O(5.0f), 0.0f, f4);
                        float f38 = f3;
                        float S13 = hl.S1(f38, 2.25f, f4);
                        float f39 = f37 * f4;
                        a(canvas, this.P, centerX3, centerY3, S13, f39);
                        float f40 = (f38 - f4) * f37;
                        a(canvas, hnVar4, centerX3, centerY3, S13, f40);
                        float S14 = hl.S1(0.0f, hl.O(26.0f), f4) + rectF15.centerX();
                        float S15 = hl.S1(hl.O(22.0f), -hl.O(18.0f), f4) + rectF15.centerY();
                        float S16 = hl.S1(1.0f, 1.4f, f4);
                        a(canvas, this.Q, S14, S15, S16, f39);
                        a(canvas, hnVar3, S14, S15, S16, f40);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.R == null) {
                        yya yyaVar = new yya(25);
                        this.R = yyaVar;
                        yyaVar.N = 100;
                        yyaVar.L = z2;
                        yyaVar.G = z2;
                        yyaVar.J = false;
                        yyaVar.H = z2;
                        yyaVar.r = (byte) 18;
                        yyaVar.B = false;
                        yyaVar.j = hl.M(80.0f);
                        yya yyaVar2 = this.R;
                        yyaVar2.w = 0.85f;
                        yyaVar2.v = 0.85f;
                        yyaVar2.u = 0.85f;
                        yyaVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.F;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), hl.M(150.0f)));
                    this.R.a.set(0.0f, 0.0f, min4, min4);
                    this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
                    this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.R.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), lq7.d4, 31);
                    this.R.e(canvas, f4);
                    int i4 = (int) (f4 * 255.0f);
                    Paint paint4 = this.I;
                    paint4.setAlpha(i4);
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint4);
                    canvas.restore();
                    Paint paint5 = this.H;
                    paint5.setStrokeWidth(f35);
                    paint5.setAlpha(i4);
                    canvas.drawCircle(rectF15.centerX(), rectF15.centerY(), (rectF15.width() - f35) / 2.0f, paint5);
                    RectF rectF18 = this.F;
                    if (rectF18 == null || !rectF18.equals(rectF)) {
                        RectF rectF19 = this.F;
                        if (rectF19 == null) {
                            rectF19 = new RectF();
                            this.F = rectF19;
                        }
                        rectF19.set(rectF);
                        this.G.rewind();
                        if (!z) {
                            this.G.moveTo(rectF15.width() * 0.348f, rectF15.height() * 0.538f);
                            this.G.lineTo(rectF15.width() * 0.447f, rectF15.height() * 0.636f);
                            this.G.lineTo(rectF15.width() * 0.678f, rectF15.height() * 0.402f);
                        } else if (z == z2) {
                            this.G.moveTo(rectF15.width() * 0.2929f, rectF15.height() * 0.4369f);
                            this.G.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.G.lineTo(rectF15.width() * 0.4691f, rectF15.height() * 0.4369f);
                            this.G.moveTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.G.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.6548f);
                            this.G.moveTo(rectF15.width() * 0.5214f, rectF15.height() * 0.5821f);
                            this.G.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.G.lineTo(rectF15.width() * 0.6976f, rectF15.height() * 0.5821f);
                            this.G.moveTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.G.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.3643f);
                        }
                        this.G.offset(rectF15.left, rectF15.top);
                    }
                    if (!z) {
                        paint5.setStrokeWidth(hl.O(10.0f));
                        canvas.drawPath(this.G, paint5);
                    }
                }
                if (this.T) {
                    return;
                }
                invalidate();
                return;
            }
        }
        c2 = c;
        i2 = i;
        while (true) {
            y51VarArr = this.w;
            if (i2 < y51VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            S12 = f5;
            f20 = f10;
            rectF10 = rectF3;
            e = f6;
            V1 = f7;
            f19 = f8;
            fArr2 = fArr;
            rectF8 = rectF5;
            rectF9 = rectF4;
            c = 1;
            f2 = 0.0f;
            i = 0;
        }
        float f342 = e;
        RectF rectF152 = rectF8;
        RectF rectF162 = rectF9;
        float f352 = S12;
        f4 = f;
        hn hnVar32 = this.O;
        hn hnVar42 = this.N;
        z = this.d;
        if (z) {
        }
        if (f4 > 0.0f) {
        }
        if (this.T) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r1 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        if (r0 != false) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RectF rectF = this.b;
        float a = vxe.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + hl.M(14.0f)) {
            i = 0;
            while (true) {
                y51[] y51VarArr = this.w;
                if (i >= y51VarArr.length) {
                    break;
                }
                y51 y51Var = y51VarArr[i];
                float f = y51Var.c;
                float f2 = y51Var.d;
                if (atan2 >= f - f2 && atan2 <= f + f2) {
                    break;
                }
                i++;
            }
        }
        i = -1;
        if (motionEvent.getAction() == 0) {
            setSelected(i);
            if (i >= 0) {
                c(i, i != -1);
                if (getParent() != null && this.S) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        } else {
            if (motionEvent.getAction() != 2) {
                if (motionEvent.getAction() == 1) {
                    boolean z = i != -1;
                    setSelected(-1);
                    c(i, false);
                } else if (motionEvent.getAction() == 3) {
                    setSelected(-1);
                    c(i, false);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            c(i, i != -1);
            setSelected(i);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, boolean z, z51... z51VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        y51 y51Var;
        float f4;
        y51[] y51VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        z51[] z51VarArr2 = z51VarArr;
        mm mmVar = this.n;
        mm mmVar2 = this.s;
        hn hnVar = this.Q;
        hn hnVar2 = this.P;
        hn hnVar3 = this.O;
        hn hnVar4 = this.N;
        y51[] y51VarArr2 = this.w;
        float f8 = 1.0f;
        if (z51VarArr2 == null || z51VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                mmVar.e(true, 0.0f);
                mmVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            hnVar2.t(hnVar4.i, false, z2);
            hnVar4.t("0", z, z2);
            hnVar2.t("0", z, z2);
            hnVar.t(hnVar3.i, false, z2);
            hnVar3.t("KB", z, z2);
            hnVar.t("KB", z, z2);
            for (y51 y51Var2 : y51VarArr2) {
                y51Var2.g = 0.0f;
                if (!z) {
                    y51Var2.h.e(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            mmVar.e(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = z51VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < z51VarArr2.length) {
            if (z51VarArr2[i2] == null) {
                z51 z51Var = new z51();
                z51VarArr2[i2] = z51Var;
                j3 = j4;
                z51Var.c = 0L;
            } else {
                j3 = j4;
            }
            z51 z51Var2 = z51VarArr2[i2];
            z51Var2.a = i2;
            boolean z5 = z51Var2.b;
            if (z5) {
                j3 += z51Var2.c;
            }
            if (z51Var2.c <= 0 || !z5) {
                length--;
            }
            i2++;
            j4 = j3;
        }
        long j5 = j4;
        if (j5 <= 0) {
            this.h = false;
            this.r = j <= 0;
            if (z) {
                z4 = true;
            } else {
                z4 = true;
                mmVar.e(true, 0.0f);
                mmVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            hnVar2.t(hnVar4.i, false, z4);
            hnVar4.t("0", z, z4);
            hnVar2.t("0", z, z4);
            hnVar.t(hnVar3.i, false, z4);
            hnVar3.t("KB", z, z4);
            hnVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < y51VarArr2.length) {
                y51 y51Var3 = y51VarArr2[i3];
                y51Var3.g = 0.0f;
                if (!z) {
                    y51Var3.h.e(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        y51[] y51VarArr3 = y51VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < z51VarArr2.length) {
            z51 z51Var3 = z51VarArr2[i4];
            if (z51Var3 == null || !z51Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = z51Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = y51VarArr3.length;
        int[] iArr = this.V;
        if (iArr == null || iArr.length != z51VarArr2.length) {
            this.V = new int[z51VarArr2.length];
        }
        float[] fArr2 = this.W;
        if (fArr2 == null || fArr2.length != z51VarArr2.length) {
            this.W = new float[z51VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = z51VarArr2.length;
            f = f9;
            fArr = this.W;
            if (i6 >= length3) {
                break;
            }
            z51 z51Var4 = z51VarArr2[i6];
            int i7 = i6;
            if (z51Var4 != null) {
                y51VarArr = y51VarArr3;
                if (z51Var4.b) {
                    f5 = z51Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    y51VarArr3 = y51VarArr;
                }
            } else {
                y51VarArr = y51VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            y51VarArr3 = y51VarArr;
        }
        y51[] y51VarArr4 = y51VarArr3;
        hl.b3(fArr, this.V);
        if (!this.d) {
            Arrays.sort(z51VarArr2, new ta((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > z51VarArr2.length) {
                    break;
                }
                z51 z51Var5 = z51VarArr2[i8];
                if (z51Var5.a == z51VarArr2.length - 1) {
                    z51 z51Var6 = z51VarArr2[0];
                    z51VarArr2[0] = z51Var5;
                    z51VarArr2[i8] = z51Var6;
                    break;
                }
                i8++;
            }
        }
        if (length < 2) {
            length = 0;
        }
        float f10 = 360.0f - (length * 2.0f);
        int i9 = 0;
        int i10 = 0;
        float f11 = 0.0f;
        while (i9 < z51VarArr2.length) {
            z51 z51Var7 = z51VarArr2[i9];
            int i11 = z51Var7.a;
            int i12 = i9;
            float f12 = !z51Var7.b ? 0.0f : z51Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.V[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            y51 y51Var4 = y51VarArr4[i11];
            hn hnVar5 = hnVar;
            hn hnVar6 = hnVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            y51Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.V[i11] < 100) {
                    f3 = f8;
                    y51Var4.i = f3;
                    y51Var4.l = f8;
                    if (z) {
                        mm mmVar3 = y51Var4.h;
                        z3 = true;
                        mmVar3.e(true, f14);
                        y51 y51Var5 = y51VarArr4[i11];
                        y51Var5.j.e(true, y51Var5.i);
                        y51 y51Var6 = y51VarArr4[i11];
                        y51Var6.m.e(true, y51Var6.l);
                    } else {
                        z3 = true;
                    }
                    y51Var = y51VarArr4[i11];
                    if (y51Var.g > 0.0f) {
                        y51Var.k.t(spannableStringBuilder, z, z3);
                    }
                    if (f2 < 0.02f || f2 <= 0.0f) {
                        f8 = 1.0f;
                        f4 = (1.0f - ((i5 * 0.02f) - f)) * f2;
                    } else {
                        f4 = 0.02f;
                        f8 = 1.0f;
                    }
                    float f15 = (i10 * 2.0f) + (f11 * f13);
                    float f16 = (f4 * f13) + f15;
                    if (f4 > 0.0f) {
                        y51 y51Var7 = y51VarArr4[i11];
                        y51Var7.c = (f15 + f16) / 2.0f;
                        y51Var7.d = Math.abs(f16 - f15) / 2.0f;
                        y51 y51Var8 = y51VarArr4[i11];
                        y51Var8.g = 0.0f;
                        if (!z) {
                            y51Var8.e.e(true, y51Var8.c);
                            y51 y51Var9 = y51VarArr4[i11];
                            y51Var9.f.e(true, y51Var9.d);
                            y51 y51Var10 = y51VarArr4[i11];
                            y51Var10.h.e(true, y51Var10.g);
                        }
                    } else {
                        y51 y51Var11 = y51VarArr4[i11];
                        y51Var11.c = (f15 + f16) / 2.0f;
                        y51Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            y51 y51Var12 = y51VarArr4[i11];
                            y51Var12.e.e(true, y51Var12.c);
                            y51 y51Var13 = y51VarArr4[i11];
                            y51Var13.f.e(true, y51Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    z51VarArr2 = z51VarArr;
                    hnVar2 = hnVar6;
                    hnVar = hnVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            y51Var4.i = f3;
            y51Var4.l = f8;
            if (z) {
            }
            y51Var = y51VarArr4[i11];
            if (y51Var.g > 0.0f) {
            }
            if (f2 < 0.02f) {
            }
            f8 = 1.0f;
            f4 = (1.0f - ((i5 * 0.02f) - f)) * f2;
            float f152 = (i10 * 2.0f) + (f11 * f13);
            float f162 = (f4 * f13) + f152;
            if (f4 > 0.0f) {
            }
            i9 = i12 + 1;
            z51VarArr2 = z51VarArr;
            hnVar2 = hnVar6;
            hnVar = hnVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        hn hnVar7 = hnVar;
        hn hnVar8 = hnVar2;
        String[] split = hl.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        hnVar4.t(str, z, true);
        hnVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (mmVar2.c > 0.0f) {
            hnVar8.t(hnVar4.i, z, true);
            hnVar7.t(hnVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            mmVar2.e(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i >= y51VarArr.length) {
                return;
            }
            y51 y51Var = y51VarArr[i];
            if (y51Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    y51Var.b = ekb.d(iArr[i], hl.M(16.0f), hl.M(16.0f), -1);
                } else {
                    y51Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.T = false;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i >= y51VarArr.length) {
                return;
            }
            Bitmap bitmap = y51VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                y51VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(b());
        int M2 = hl.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.L;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.J.setLocalMatrix(matrix);
        Matrix matrix2 = this.M;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.K.setLocalMatrix(matrix2);
        yya yyaVar = this.R;
        if (yyaVar != null) {
            yyaVar.a.set(0.0f, 0.0f, hl.M(140.0f), hl.M(140.0f));
            this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
            this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.R.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
    }

    public void setInterceptTouch(boolean z) {
        this.S = z;
    }

    public void setSelected(int i) {
        if (i == this.U) {
            return;
        }
        int i2 = 0;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i2 >= y51VarArr.length) {
                this.U = i;
                invalidate();
                return;
            }
            if (i == i2 && y51VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            y51VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.E.setColor(xrb.w0(null, xrb.i6, false));
            try {
                hn hnVar = this.N;
                if (hnVar != null) {
                    hnVar.u(xrb.w0(null, xrb.G6, false));
                }
                hn hnVar2 = this.O;
                if (hnVar2 != null) {
                    hnVar2.u(xrb.w0(null, xrb.y6, false));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
