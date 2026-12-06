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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class d71 extends View implements kvb {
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
    public final zn N;
    public final zn O;
    public final zn P;
    public final zn Q;
    public s2b R;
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
    public final zm n;
    public boolean r;
    public final zm s;
    public final b71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = svb.ak;
        int i2 = svb.Wj;
        int i3 = svb.Xj;
        int i4 = svb.ek;
        int i5 = svb.bk;
        int i6 = svb.Yj;
        int i7 = svb.ck;
        int i8 = svb.fk;
        int i9 = svb.Zj;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        c0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        n63 n63Var = n63.h;
        this.n = new zm(750L, this, n63Var);
        this.r = false;
        this.s = new zm(650L, this, n63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        zn znVar = new zn(false, true, true);
        this.N = znVar;
        zn znVar2 = new zn(false, true, true);
        this.O = znVar2;
        zn znVar3 = new zn(false, true, true);
        this.P = znVar3;
        zn znVar4 = new zn(false, true, true);
        this.Q = znVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new b71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(svb.x0(null, svb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        znVar.n(0.2f, 450L, n63Var);
        znVar.B = 0.6f;
        znVar.u(svb.x0(null, svb.G6, false));
        znVar.x(ul.o());
        znVar.w(ul.M(32.0f));
        znVar.b = 17;
        znVar2.n(0.6f, 450L, n63Var);
        znVar2.B = 0.6f;
        znVar2.u(svb.x0(null, svb.y6, false));
        znVar2.w(ul.M(12.0f));
        znVar2.b = 17;
        znVar3.n(0.2f, 450L, n63Var);
        znVar3.B = 0.6f;
        znVar3.a.setShader(linearGradient2);
        znVar3.x(ul.o());
        znVar3.w(ul.M(32.0f));
        znVar3.b = 17;
        znVar4.n(0.6f, 450L, n63Var);
        znVar4.B = 0.6f;
        znVar4.a.setShader(linearGradient2);
        znVar4.x(ul.o());
        znVar4.w(ul.M(12.0f));
        znVar4.b = 17;
        int i3 = 0;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i3 >= b71VarArr.length) {
                return;
            }
            b71 b71Var = new b71(this);
            b71VarArr[i3] = b71Var;
            int v = svb.v(svb.x0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int v2 = svb.v(svb.x0(null, iArr[i3], false), 822083583);
            Typeface typeface = ul.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ul.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            b71Var.v = radialGradient;
            Matrix matrix = new Matrix();
            b71Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            b71Var.q.setShader(b71Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, zn znVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        znVar.C = (int) (f4 * 255.0f);
        znVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        znVar.draw(canvas);
        canvas.restore();
        znVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return yt7.d3;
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
        b71[] b71VarArr;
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
        zn znVar;
        float f17;
        float f18;
        RectF rectF7;
        b71 b71Var;
        Canvas canvas2 = canvas;
        float e = this.n.e(false, this.h ? 1.0f : 0.0f);
        float e2 = this.s.e(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float T1 = ul.T1(0.0f, ul.O(d()), e2);
        rectF8.inset(T1, T1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float T12 = ul.T1(ul.O(38.0f), ul.O(10.0f), Math.max(e, e2));
        rectF10.inset(T12, T12);
        float W1 = ul.W1(e, 0, ul.M(60.0f));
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
        xj2.a(currentTimeMillis % 5400.0f, fArr2);
        float f19 = fArr2[0];
        float f20 = fArr2[1];
        if (e > 0.0f) {
            c = 1;
            Paint paint = this.E;
            paint.setStrokeWidth(T12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * e));
            i = 0;
            f = e2;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - T12) / 2.0f, paint);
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
                    b71VarArr = this.w;
                    if (i2 < b71VarArr.length) {
                        break;
                    }
                    b71 b71Var2 = b71VarArr[i2];
                    xj2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f19), f20);
                    float min2 = Math.min(Math.max(fArr2[c], f19), f20);
                    if (e < f3 || min < min2) {
                        char c4 = c2;
                        float f21 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (e <= f2) {
                            boolean z4 = i;
                            float e3 = b71Var2.e.e(z4, b71Var2.c);
                            abs = b71Var2.f.e(z4, b71Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f21 = e3;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (e < f3) {
                                rectF3 = rectF10;
                                f21 = ul.T1((((float) Math.floor(f20 / 360.0f)) * 360.0f) + b71Var2.e.e(z5, b71Var2.c), f21, e);
                                abs = ul.T1(b71Var2.f.e(z5, b71Var2.d), abs, e);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (b71Var2.e.i || b71Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f22 = f3 - f;
                        float f23 = f3 - e;
                        f5 = T12;
                        zn znVar2 = b71Var2.k;
                        f6 = e;
                        Paint paint2 = b71Var2.s;
                        Paint paint3 = b71Var2.q;
                        RectF rectF11 = b71Var2.E.y;
                        RectF rectF12 = b71Var2.u;
                        f7 = W1;
                        f8 = f19;
                        float e4 = b71Var2.o.e(false, b71Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-ul.M(9.0f)) * e4, e4 * (-ul.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f21))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f21))) / 4.0d) + rectF12.centerY());
                        float e5 = b71Var2.h.e(false, b71Var2.g) * f22 * f23;
                        float e6 = b71Var2.m.e(false, b71Var2.l);
                        paint3.setAlpha((int) (f22 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, yt7.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = e5;
                            RectF rectF14 = rectF2;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            b71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f23 / 0.75f) - 0.75f) * e6);
                            b71Var = b71Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, b71Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            znVar = znVar2;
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
                            if (b71Var2.x == f21 && b71Var2.y == abs && b71Var2.z == min3 && b71Var2.A == width3 && b71Var2.B == rectF12.width() && b71Var2.C == rectF12.centerX() && b71Var2.D == rectF12.centerY()) {
                                f11 = f21;
                            } else {
                                b71Var2.x = f21;
                                b71Var2.y = abs;
                                b71Var2.z = min3;
                                b71Var2.A = width3;
                                b71Var2.B = rectF12.width();
                                b71Var2.C = rectF12.centerX();
                                b71Var2.D = rectF12.centerY();
                                float f24 = f21 - abs;
                                float f25 = f21 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f26 = min3 * 2.0f;
                                f11 = f21;
                                float width4 = (min3 / ((float) ((rectF12.width() - f26) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f26) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                b71Var2.p.rewind();
                                float f27 = f25 - f24;
                                if (f27 >= 0.5f) {
                                    if (z6) {
                                        f12 = f25;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = er8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f28 = (float) d2;
                                        float f29 = (float) sin;
                                        rectF11.set(f28 - min3, f29 - min3, f28 + min3, f29 + min3);
                                        b71Var2.p.arcTo(rectF11, (f24 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f25;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    b71Var2.p.arcTo(rectF12, f24 + width4, f27 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f30 = f12 - width4;
                                        float d4 = (float) er8.d(f(f30), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f30)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        b71Var2.p.arcTo(rectF11, f30, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) er8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        b71Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    b71Var2.p.arcTo(rectF6, f12 - width5, -(f27 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f31 = f24 + width5;
                                        double d8 = er8.d(f(f31), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f31)) * d7) + rectF6.centerY();
                                        float f32 = (float) d8;
                                        float f33 = (float) sin4;
                                        rectF11.set(f32 - min3, f33 - min3, f32 + min3, f33 + min3);
                                        b71Var2.p.arcTo(rectF11, f31 + 180.0f, 90.0f);
                                    }
                                    b71Var2.p.close();
                                    b71Var2.p.computeBounds(b71Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    b71Var2.w.reset();
                                    b71Var2.w.setTranslate(centerX, centerY);
                                    b71Var2.v.setLocalMatrix(b71Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, yt7.d4, 31);
                                    canvas2.drawPath(b71Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    znVar = znVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    b71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    b71Var = b71Var2;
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
                            b71Var2.w.reset();
                            b71Var2.w.setTranslate(centerX2, centerY2);
                            b71Var2.v.setLocalMatrix(b71Var2.w);
                            canvas2.saveLayerAlpha(rectF12, yt7.d4, 31);
                            canvas2.drawPath(b71Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            znVar = znVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            b71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            b71Var = b71Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float e7 = b71Var.j.e(false, b71Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (e7 != f3) {
                            canvas2.save();
                            canvas2.scale(e7, e7, rectF7.centerX(), rectF7.centerY());
                        }
                        znVar.C = (int) (f9 * 255.0f);
                        znVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        znVar.draw(canvas2);
                        if (e7 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = e;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = T12;
                        f7 = W1;
                        f8 = f19;
                        fArr = fArr2;
                        f10 = f20;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    T12 = f5;
                    f20 = f10;
                    rectF10 = rectF3;
                    e = f6;
                    W1 = f7;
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
                float f35 = T12;
                f4 = f;
                zn znVar3 = this.O;
                zn znVar4 = this.N;
                z = this.d;
                if (z) {
                    float f36 = (f3 - f4) * (f3 - f34);
                    a(canvas2, znVar4, rectF15.centerX(), rectF15.centerY() - ul.O(5.0f), 1.0f, f36);
                    a(canvas, znVar3, rectF15.centerX(), ul.O(22.0f) + rectF15.centerY(), 1.0f, f36);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f37 = f3 - f34;
                        float centerX3 = rectF15.centerX() - ul.T1(0.0f, ul.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - ul.T1(ul.O(5.0f), 0.0f, f4);
                        float f38 = f3;
                        float T13 = ul.T1(f38, 2.25f, f4);
                        float f39 = f37 * f4;
                        a(canvas, this.P, centerX3, centerY3, T13, f39);
                        float f40 = (f38 - f4) * f37;
                        a(canvas, znVar4, centerX3, centerY3, T13, f40);
                        float T14 = ul.T1(0.0f, ul.O(26.0f), f4) + rectF15.centerX();
                        float T15 = ul.T1(ul.O(22.0f), -ul.O(18.0f), f4) + rectF15.centerY();
                        float T16 = ul.T1(1.0f, 1.4f, f4);
                        a(canvas, this.Q, T14, T15, T16, f39);
                        a(canvas, znVar3, T14, T15, T16, f40);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.R == null) {
                        s2b s2bVar = new s2b(25);
                        this.R = s2bVar;
                        s2bVar.N = 100;
                        s2bVar.L = z2;
                        s2bVar.G = z2;
                        s2bVar.J = false;
                        s2bVar.H = z2;
                        s2bVar.r = (byte) 18;
                        s2bVar.B = false;
                        s2bVar.j = ul.M(80.0f);
                        s2b s2bVar2 = this.R;
                        s2bVar2.w = 0.85f;
                        s2bVar2.v = 0.85f;
                        s2bVar2.u = 0.85f;
                        s2bVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.F;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), ul.M(150.0f)));
                    this.R.a.set(0.0f, 0.0f, min4, min4);
                    this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
                    this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.R.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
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
                        paint5.setStrokeWidth(ul.O(10.0f));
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
            b71VarArr = this.w;
            if (i2 < b71VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            T12 = f5;
            f20 = f10;
            rectF10 = rectF3;
            e = f6;
            W1 = f7;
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
        float f352 = T12;
        f4 = f;
        zn znVar32 = this.O;
        zn znVar42 = this.N;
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
        float a = s1f.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + ul.M(14.0f)) {
            i = 0;
            while (true) {
                b71[] b71VarArr = this.w;
                if (i >= b71VarArr.length) {
                    break;
                }
                b71 b71Var = b71VarArr[i];
                float f = b71Var.c;
                float f2 = b71Var.d;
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
    public final void e(long j, boolean z, c71... c71VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        b71 b71Var;
        float f4;
        b71[] b71VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        c71[] c71VarArr2 = c71VarArr;
        zm zmVar = this.n;
        zm zmVar2 = this.s;
        zn znVar = this.Q;
        zn znVar2 = this.P;
        zn znVar3 = this.O;
        zn znVar4 = this.N;
        b71[] b71VarArr2 = this.w;
        float f8 = 1.0f;
        if (c71VarArr2 == null || c71VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                zmVar.e(true, 0.0f);
                zmVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            znVar2.t(znVar4.i, false, z2);
            znVar4.t("0", z, z2);
            znVar2.t("0", z, z2);
            znVar.t(znVar3.i, false, z2);
            znVar3.t("KB", z, z2);
            znVar.t("KB", z, z2);
            for (b71 b71Var2 : b71VarArr2) {
                b71Var2.g = 0.0f;
                if (!z) {
                    b71Var2.h.e(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            zmVar.e(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = c71VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < c71VarArr2.length) {
            if (c71VarArr2[i2] == null) {
                c71 c71Var = new c71();
                c71VarArr2[i2] = c71Var;
                j3 = j4;
                c71Var.c = 0L;
            } else {
                j3 = j4;
            }
            c71 c71Var2 = c71VarArr2[i2];
            c71Var2.a = i2;
            boolean z5 = c71Var2.b;
            if (z5) {
                j3 += c71Var2.c;
            }
            if (c71Var2.c <= 0 || !z5) {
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
                zmVar.e(true, 0.0f);
                zmVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            znVar2.t(znVar4.i, false, z4);
            znVar4.t("0", z, z4);
            znVar2.t("0", z, z4);
            znVar.t(znVar3.i, false, z4);
            znVar3.t("KB", z, z4);
            znVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < b71VarArr2.length) {
                b71 b71Var3 = b71VarArr2[i3];
                b71Var3.g = 0.0f;
                if (!z) {
                    b71Var3.h.e(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        b71[] b71VarArr3 = b71VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < c71VarArr2.length) {
            c71 c71Var3 = c71VarArr2[i4];
            if (c71Var3 == null || !c71Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = c71Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = b71VarArr3.length;
        int[] iArr = this.V;
        if (iArr == null || iArr.length != c71VarArr2.length) {
            this.V = new int[c71VarArr2.length];
        }
        float[] fArr2 = this.W;
        if (fArr2 == null || fArr2.length != c71VarArr2.length) {
            this.W = new float[c71VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = c71VarArr2.length;
            f = f9;
            fArr = this.W;
            if (i6 >= length3) {
                break;
            }
            c71 c71Var4 = c71VarArr2[i6];
            int i7 = i6;
            if (c71Var4 != null) {
                b71VarArr = b71VarArr3;
                if (c71Var4.b) {
                    f5 = c71Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    b71VarArr3 = b71VarArr;
                }
            } else {
                b71VarArr = b71VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            b71VarArr3 = b71VarArr;
        }
        b71[] b71VarArr4 = b71VarArr3;
        ul.c3(fArr, this.V);
        if (!this.d) {
            Arrays.sort(c71VarArr2, new va((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > c71VarArr2.length) {
                    break;
                }
                c71 c71Var5 = c71VarArr2[i8];
                if (c71Var5.a == c71VarArr2.length - 1) {
                    c71 c71Var6 = c71VarArr2[0];
                    c71VarArr2[0] = c71Var5;
                    c71VarArr2[i8] = c71Var6;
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
        while (i9 < c71VarArr2.length) {
            c71 c71Var7 = c71VarArr2[i9];
            int i11 = c71Var7.a;
            int i12 = i9;
            float f12 = !c71Var7.b ? 0.0f : c71Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.V[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            b71 b71Var4 = b71VarArr4[i11];
            zn znVar5 = znVar;
            zn znVar6 = znVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            b71Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.V[i11] < 100) {
                    f3 = f8;
                    b71Var4.i = f3;
                    b71Var4.l = f8;
                    if (z) {
                        zm zmVar3 = b71Var4.h;
                        z3 = true;
                        zmVar3.e(true, f14);
                        b71 b71Var5 = b71VarArr4[i11];
                        b71Var5.j.e(true, b71Var5.i);
                        b71 b71Var6 = b71VarArr4[i11];
                        b71Var6.m.e(true, b71Var6.l);
                    } else {
                        z3 = true;
                    }
                    b71Var = b71VarArr4[i11];
                    if (b71Var.g > 0.0f) {
                        b71Var.k.t(spannableStringBuilder, z, z3);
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
                        b71 b71Var7 = b71VarArr4[i11];
                        b71Var7.c = (f15 + f16) / 2.0f;
                        b71Var7.d = Math.abs(f16 - f15) / 2.0f;
                        b71 b71Var8 = b71VarArr4[i11];
                        b71Var8.g = 0.0f;
                        if (!z) {
                            b71Var8.e.e(true, b71Var8.c);
                            b71 b71Var9 = b71VarArr4[i11];
                            b71Var9.f.e(true, b71Var9.d);
                            b71 b71Var10 = b71VarArr4[i11];
                            b71Var10.h.e(true, b71Var10.g);
                        }
                    } else {
                        b71 b71Var11 = b71VarArr4[i11];
                        b71Var11.c = (f15 + f16) / 2.0f;
                        b71Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            b71 b71Var12 = b71VarArr4[i11];
                            b71Var12.e.e(true, b71Var12.c);
                            b71 b71Var13 = b71VarArr4[i11];
                            b71Var13.f.e(true, b71Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    c71VarArr2 = c71VarArr;
                    znVar2 = znVar6;
                    znVar = znVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            b71Var4.i = f3;
            b71Var4.l = f8;
            if (z) {
            }
            b71Var = b71VarArr4[i11];
            if (b71Var.g > 0.0f) {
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
            c71VarArr2 = c71VarArr;
            znVar2 = znVar6;
            znVar = znVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        zn znVar7 = znVar;
        zn znVar8 = znVar2;
        String[] split = ul.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        znVar4.t(str, z, true);
        znVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (zmVar2.c > 0.0f) {
            znVar8.t(znVar4.i, z, true);
            znVar7.t(znVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            zmVar2.e(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i >= b71VarArr.length) {
                return;
            }
            b71 b71Var = b71VarArr[i];
            if (b71Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    b71Var.b = ynb.d(iArr[i], ul.M(16.0f), ul.M(16.0f), -1);
                } else {
                    b71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            b71[] b71VarArr = this.w;
            if (i >= b71VarArr.length) {
                return;
            }
            Bitmap bitmap = b71VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                b71VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(b());
        int M2 = ul.M(172.0f);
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
        s2b s2bVar = this.R;
        if (s2bVar != null) {
            s2bVar.a.set(0.0f, 0.0f, ul.M(140.0f), ul.M(140.0f));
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
            b71[] b71VarArr = this.w;
            if (i2 >= b71VarArr.length) {
                this.U = i;
                invalidate();
                return;
            }
            if (i == i2 && b71VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            b71VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.E.setColor(svb.x0(null, svb.i6, false));
            try {
                zn znVar = this.N;
                if (znVar != null) {
                    znVar.u(svb.x0(null, svb.G6, false));
                }
                zn znVar2 = this.O;
                if (znVar2 != null) {
                    znVar2.u(svb.x0(null, svb.y6, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
