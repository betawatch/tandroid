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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class l71 extends View implements xxb {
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
    public final io N;
    public final io O;
    public final io P;
    public final io Q;
    public z4b R;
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
    public final gn n;
    public boolean r;
    public final gn s;
    public final j71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = eyb.Uj;
        int i2 = eyb.Qj;
        int i3 = eyb.Rj;
        int i4 = eyb.Yj;
        int i5 = eyb.Vj;
        int i6 = eyb.Sj;
        int i7 = eyb.Wj;
        int i8 = eyb.Zj;
        int i9 = eyb.Tj;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        c0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        f73 f73Var = f73.h;
        this.n = new gn(750L, this, f73Var);
        this.r = false;
        this.s = new gn(650L, this, f73Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        io ioVar = new io(false, true, true);
        this.N = ioVar;
        io ioVar2 = new io(false, true, true);
        this.O = ioVar2;
        io ioVar3 = new io(false, true, true);
        this.P = ioVar3;
        io ioVar4 = new io(false, true, true);
        this.Q = ioVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new j71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(eyb.v0(null, eyb.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        ioVar.n(0.2f, 450L, f73Var);
        ioVar.B = 0.6f;
        ioVar.u(eyb.v0(null, eyb.A6, false));
        ioVar.x(bm.o());
        ioVar.w(bm.M(32.0f));
        ioVar.b = 17;
        ioVar2.n(0.6f, 450L, f73Var);
        ioVar2.B = 0.6f;
        ioVar2.u(eyb.v0(null, eyb.s6, false));
        ioVar2.w(bm.M(12.0f));
        ioVar2.b = 17;
        ioVar3.n(0.2f, 450L, f73Var);
        ioVar3.B = 0.6f;
        ioVar3.a.setShader(linearGradient2);
        ioVar3.x(bm.o());
        ioVar3.w(bm.M(32.0f));
        ioVar3.b = 17;
        ioVar4.n(0.6f, 450L, f73Var);
        ioVar4.B = 0.6f;
        ioVar4.a.setShader(linearGradient2);
        ioVar4.x(bm.o());
        ioVar4.w(bm.M(12.0f));
        ioVar4.b = 17;
        int i3 = 0;
        while (true) {
            j71[] j71VarArr = this.w;
            if (i3 >= j71VarArr.length) {
                return;
            }
            j71 j71Var = new j71(this);
            j71VarArr[i3] = j71Var;
            int s = eyb.s(eyb.v0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int s2 = eyb.s(eyb.v0(null, iArr[i3], false), 822083583);
            Typeface typeface = bm.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            j71Var.v = radialGradient;
            Matrix matrix = new Matrix();
            j71Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            j71Var.q.setShader(j71Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, io ioVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        ioVar.C = (int) (f4 * 255.0f);
        ioVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        ioVar.draw(canvas);
        canvas.restore();
        ioVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return sv7.d3;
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
        j71[] j71VarArr;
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
        io ioVar;
        float f17;
        float f18;
        RectF rectF7;
        j71 j71Var;
        Canvas canvas2 = canvas;
        float e = this.n.e(false, this.h ? 1.0f : 0.0f);
        float e2 = this.s.e(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float U1 = bm.U1(0.0f, bm.O(d()), e2);
        rectF8.inset(U1, U1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float U12 = bm.U1(bm.O(38.0f), bm.O(10.0f), Math.max(e, e2));
        rectF10.inset(U12, U12);
        float X1 = bm.X1(e, 0, bm.M(60.0f));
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
        nk2.a(currentTimeMillis % 5400.0f, fArr2);
        float f19 = fArr2[0];
        float f20 = fArr2[1];
        if (e > 0.0f) {
            c = 1;
            Paint paint = this.E;
            paint.setStrokeWidth(U12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * e));
            i = 0;
            f = e2;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - U12) / 2.0f, paint);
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
                    j71VarArr = this.w;
                    if (i2 < j71VarArr.length) {
                        break;
                    }
                    j71 j71Var2 = j71VarArr[i2];
                    nk2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f19), f20);
                    float min2 = Math.min(Math.max(fArr2[c], f19), f20);
                    if (e < f3 || min < min2) {
                        char c4 = c2;
                        float f21 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (e <= f2) {
                            boolean z4 = i;
                            float e3 = j71Var2.e.e(z4, j71Var2.c);
                            abs = j71Var2.f.e(z4, j71Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f21 = e3;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (e < f3) {
                                rectF3 = rectF10;
                                f21 = bm.U1((((float) Math.floor(f20 / 360.0f)) * 360.0f) + j71Var2.e.e(z5, j71Var2.c), f21, e);
                                abs = bm.U1(j71Var2.f.e(z5, j71Var2.d), abs, e);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (j71Var2.e.i || j71Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f22 = f3 - f;
                        float f23 = f3 - e;
                        f5 = U12;
                        io ioVar2 = j71Var2.k;
                        f6 = e;
                        Paint paint2 = j71Var2.s;
                        Paint paint3 = j71Var2.q;
                        RectF rectF11 = j71Var2.E.y;
                        RectF rectF12 = j71Var2.u;
                        f7 = X1;
                        f8 = f19;
                        float e4 = j71Var2.o.e(false, j71Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-bm.M(9.0f)) * e4, e4 * (-bm.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f21))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f21))) / 4.0d) + rectF12.centerY());
                        float e5 = j71Var2.h.e(false, j71Var2.g) * f22 * f23;
                        float e6 = j71Var2.m.e(false, j71Var2.l);
                        paint3.setAlpha((int) (f22 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, sv7.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = e5;
                            RectF rectF14 = rectF2;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            j71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f23 / 0.75f) - 0.75f) * e6);
                            j71Var = j71Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, j71Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            ioVar = ioVar2;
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
                            if (j71Var2.x == f21 && j71Var2.y == abs && j71Var2.z == min3 && j71Var2.A == width3 && j71Var2.B == rectF12.width() && j71Var2.C == rectF12.centerX() && j71Var2.D == rectF12.centerY()) {
                                f11 = f21;
                            } else {
                                j71Var2.x = f21;
                                j71Var2.y = abs;
                                j71Var2.z = min3;
                                j71Var2.A = width3;
                                j71Var2.B = rectF12.width();
                                j71Var2.C = rectF12.centerX();
                                j71Var2.D = rectF12.centerY();
                                float f24 = f21 - abs;
                                float f25 = f21 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f26 = min3 * 2.0f;
                                f11 = f21;
                                float width4 = (min3 / ((float) ((rectF12.width() - f26) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f26) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                j71Var2.p.rewind();
                                float f27 = f25 - f24;
                                if (f27 >= 0.5f) {
                                    if (z6) {
                                        f12 = f25;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = dt8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f28 = (float) d2;
                                        float f29 = (float) sin;
                                        rectF11.set(f28 - min3, f29 - min3, f28 + min3, f29 + min3);
                                        j71Var2.p.arcTo(rectF11, (f24 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f25;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    j71Var2.p.arcTo(rectF12, f24 + width4, f27 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f30 = f12 - width4;
                                        float d4 = (float) dt8.d(f(f30), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f30)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        j71Var2.p.arcTo(rectF11, f30, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) dt8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        j71Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    j71Var2.p.arcTo(rectF6, f12 - width5, -(f27 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f31 = f24 + width5;
                                        double d8 = dt8.d(f(f31), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f31)) * d7) + rectF6.centerY();
                                        float f32 = (float) d8;
                                        float f33 = (float) sin4;
                                        rectF11.set(f32 - min3, f33 - min3, f32 + min3, f33 + min3);
                                        j71Var2.p.arcTo(rectF11, f31 + 180.0f, 90.0f);
                                    }
                                    j71Var2.p.close();
                                    j71Var2.p.computeBounds(j71Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    j71Var2.w.reset();
                                    j71Var2.w.setTranslate(centerX, centerY);
                                    j71Var2.v.setLocalMatrix(j71Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, sv7.d4, 31);
                                    canvas2.drawPath(j71Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    ioVar = ioVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    j71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    j71Var = j71Var2;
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
                            j71Var2.w.reset();
                            j71Var2.w.setTranslate(centerX2, centerY2);
                            j71Var2.v.setLocalMatrix(j71Var2.w);
                            canvas2.saveLayerAlpha(rectF12, sv7.d4, 31);
                            canvas2.drawPath(j71Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            ioVar = ioVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            j71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            j71Var = j71Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float e7 = j71Var.j.e(false, j71Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (e7 != f3) {
                            canvas2.save();
                            canvas2.scale(e7, e7, rectF7.centerX(), rectF7.centerY());
                        }
                        ioVar.C = (int) (f9 * 255.0f);
                        ioVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        ioVar.draw(canvas2);
                        if (e7 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = e;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = U12;
                        f7 = X1;
                        f8 = f19;
                        fArr = fArr2;
                        f10 = f20;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    U12 = f5;
                    f20 = f10;
                    rectF10 = rectF3;
                    e = f6;
                    X1 = f7;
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
                float f35 = U12;
                f4 = f;
                io ioVar3 = this.O;
                io ioVar4 = this.N;
                z = this.d;
                if (z) {
                    float f36 = (f3 - f4) * (f3 - f34);
                    a(canvas2, ioVar4, rectF15.centerX(), rectF15.centerY() - bm.O(5.0f), 1.0f, f36);
                    a(canvas, ioVar3, rectF15.centerX(), bm.O(22.0f) + rectF15.centerY(), 1.0f, f36);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f37 = f3 - f34;
                        float centerX3 = rectF15.centerX() - bm.U1(0.0f, bm.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - bm.U1(bm.O(5.0f), 0.0f, f4);
                        float f38 = f3;
                        float U13 = bm.U1(f38, 2.25f, f4);
                        float f39 = f37 * f4;
                        a(canvas, this.P, centerX3, centerY3, U13, f39);
                        float f40 = (f38 - f4) * f37;
                        a(canvas, ioVar4, centerX3, centerY3, U13, f40);
                        float U14 = bm.U1(0.0f, bm.O(26.0f), f4) + rectF15.centerX();
                        float U15 = bm.U1(bm.O(22.0f), -bm.O(18.0f), f4) + rectF15.centerY();
                        float U16 = bm.U1(1.0f, 1.4f, f4);
                        a(canvas, this.Q, U14, U15, U16, f39);
                        a(canvas, ioVar3, U14, U15, U16, f40);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.R == null) {
                        z4b z4bVar = new z4b(25);
                        this.R = z4bVar;
                        z4bVar.N = 100;
                        z4bVar.L = z2;
                        z4bVar.G = z2;
                        z4bVar.J = false;
                        z4bVar.H = z2;
                        z4bVar.r = (byte) 18;
                        z4bVar.B = false;
                        z4bVar.j = bm.M(80.0f);
                        z4b z4bVar2 = this.R;
                        z4bVar2.w = 0.85f;
                        z4bVar2.v = 0.85f;
                        z4bVar2.u = 0.85f;
                        z4bVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.F;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), bm.M(150.0f)));
                    this.R.a.set(0.0f, 0.0f, min4, min4);
                    this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
                    this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.R.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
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
                        paint5.setStrokeWidth(bm.O(10.0f));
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
            j71VarArr = this.w;
            if (i2 < j71VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            U12 = f5;
            f20 = f10;
            rectF10 = rectF3;
            e = f6;
            X1 = f7;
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
        float f352 = U12;
        f4 = f;
        io ioVar32 = this.O;
        io ioVar42 = this.N;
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
        float a = n4f.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + bm.M(14.0f)) {
            i = 0;
            while (true) {
                j71[] j71VarArr = this.w;
                if (i >= j71VarArr.length) {
                    break;
                }
                j71 j71Var = j71VarArr[i];
                float f = j71Var.c;
                float f2 = j71Var.d;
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
    public final void e(long j, boolean z, k71... k71VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        j71 j71Var;
        float f4;
        j71[] j71VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        k71[] k71VarArr2 = k71VarArr;
        gn gnVar = this.n;
        gn gnVar2 = this.s;
        io ioVar = this.Q;
        io ioVar2 = this.P;
        io ioVar3 = this.O;
        io ioVar4 = this.N;
        j71[] j71VarArr2 = this.w;
        float f8 = 1.0f;
        if (k71VarArr2 == null || k71VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                gnVar.e(true, 0.0f);
                gnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            ioVar2.t(ioVar4.i, false, z2);
            ioVar4.t("0", z, z2);
            ioVar2.t("0", z, z2);
            ioVar.t(ioVar3.i, false, z2);
            ioVar3.t("KB", z, z2);
            ioVar.t("KB", z, z2);
            for (j71 j71Var2 : j71VarArr2) {
                j71Var2.g = 0.0f;
                if (!z) {
                    j71Var2.h.e(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            gnVar.e(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = k71VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < k71VarArr2.length) {
            if (k71VarArr2[i2] == null) {
                k71 k71Var = new k71();
                k71VarArr2[i2] = k71Var;
                j3 = j4;
                k71Var.c = 0L;
            } else {
                j3 = j4;
            }
            k71 k71Var2 = k71VarArr2[i2];
            k71Var2.a = i2;
            boolean z5 = k71Var2.b;
            if (z5) {
                j3 += k71Var2.c;
            }
            if (k71Var2.c <= 0 || !z5) {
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
                gnVar.e(true, 0.0f);
                gnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            ioVar2.t(ioVar4.i, false, z4);
            ioVar4.t("0", z, z4);
            ioVar2.t("0", z, z4);
            ioVar.t(ioVar3.i, false, z4);
            ioVar3.t("KB", z, z4);
            ioVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < j71VarArr2.length) {
                j71 j71Var3 = j71VarArr2[i3];
                j71Var3.g = 0.0f;
                if (!z) {
                    j71Var3.h.e(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        j71[] j71VarArr3 = j71VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < k71VarArr2.length) {
            k71 k71Var3 = k71VarArr2[i4];
            if (k71Var3 == null || !k71Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = k71Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = j71VarArr3.length;
        int[] iArr = this.V;
        if (iArr == null || iArr.length != k71VarArr2.length) {
            this.V = new int[k71VarArr2.length];
        }
        float[] fArr2 = this.W;
        if (fArr2 == null || fArr2.length != k71VarArr2.length) {
            this.W = new float[k71VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = k71VarArr2.length;
            f = f9;
            fArr = this.W;
            if (i6 >= length3) {
                break;
            }
            k71 k71Var4 = k71VarArr2[i6];
            int i7 = i6;
            if (k71Var4 != null) {
                j71VarArr = j71VarArr3;
                if (k71Var4.b) {
                    f5 = k71Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    j71VarArr3 = j71VarArr;
                }
            } else {
                j71VarArr = j71VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            j71VarArr3 = j71VarArr;
        }
        j71[] j71VarArr4 = j71VarArr3;
        bm.d3(fArr, this.V);
        if (!this.d) {
            Arrays.sort(k71VarArr2, new wa((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > k71VarArr2.length) {
                    break;
                }
                k71 k71Var5 = k71VarArr2[i8];
                if (k71Var5.a == k71VarArr2.length - 1) {
                    k71 k71Var6 = k71VarArr2[0];
                    k71VarArr2[0] = k71Var5;
                    k71VarArr2[i8] = k71Var6;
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
        while (i9 < k71VarArr2.length) {
            k71 k71Var7 = k71VarArr2[i9];
            int i11 = k71Var7.a;
            int i12 = i9;
            float f12 = !k71Var7.b ? 0.0f : k71Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.V[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            j71 j71Var4 = j71VarArr4[i11];
            io ioVar5 = ioVar;
            io ioVar6 = ioVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            j71Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.V[i11] < 100) {
                    f3 = f8;
                    j71Var4.i = f3;
                    j71Var4.l = f8;
                    if (z) {
                        gn gnVar3 = j71Var4.h;
                        z3 = true;
                        gnVar3.e(true, f14);
                        j71 j71Var5 = j71VarArr4[i11];
                        j71Var5.j.e(true, j71Var5.i);
                        j71 j71Var6 = j71VarArr4[i11];
                        j71Var6.m.e(true, j71Var6.l);
                    } else {
                        z3 = true;
                    }
                    j71Var = j71VarArr4[i11];
                    if (j71Var.g > 0.0f) {
                        j71Var.k.t(spannableStringBuilder, z, z3);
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
                        j71 j71Var7 = j71VarArr4[i11];
                        j71Var7.c = (f15 + f16) / 2.0f;
                        j71Var7.d = Math.abs(f16 - f15) / 2.0f;
                        j71 j71Var8 = j71VarArr4[i11];
                        j71Var8.g = 0.0f;
                        if (!z) {
                            j71Var8.e.e(true, j71Var8.c);
                            j71 j71Var9 = j71VarArr4[i11];
                            j71Var9.f.e(true, j71Var9.d);
                            j71 j71Var10 = j71VarArr4[i11];
                            j71Var10.h.e(true, j71Var10.g);
                        }
                    } else {
                        j71 j71Var11 = j71VarArr4[i11];
                        j71Var11.c = (f15 + f16) / 2.0f;
                        j71Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            j71 j71Var12 = j71VarArr4[i11];
                            j71Var12.e.e(true, j71Var12.c);
                            j71 j71Var13 = j71VarArr4[i11];
                            j71Var13.f.e(true, j71Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    k71VarArr2 = k71VarArr;
                    ioVar2 = ioVar6;
                    ioVar = ioVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            j71Var4.i = f3;
            j71Var4.l = f8;
            if (z) {
            }
            j71Var = j71VarArr4[i11];
            if (j71Var.g > 0.0f) {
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
            k71VarArr2 = k71VarArr;
            ioVar2 = ioVar6;
            ioVar = ioVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        io ioVar7 = ioVar;
        io ioVar8 = ioVar2;
        String[] split = bm.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        ioVar4.t(str, z, true);
        ioVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (gnVar2.c > 0.0f) {
            ioVar8.t(ioVar4.i, z, true);
            ioVar7.t(ioVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            gnVar2.e(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            j71[] j71VarArr = this.w;
            if (i >= j71VarArr.length) {
                return;
            }
            j71 j71Var = j71VarArr[i];
            if (j71Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    j71Var.b = mqb.d(iArr[i], bm.M(16.0f), bm.M(16.0f), -1);
                } else {
                    j71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            j71[] j71VarArr = this.w;
            if (i >= j71VarArr.length) {
                return;
            }
            Bitmap bitmap = j71VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                j71VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(b());
        int M2 = bm.M(172.0f);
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
        z4b z4bVar = this.R;
        if (z4bVar != null) {
            z4bVar.a.set(0.0f, 0.0f, bm.M(140.0f), bm.M(140.0f));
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
            j71[] j71VarArr = this.w;
            if (i2 >= j71VarArr.length) {
                this.U = i;
                invalidate();
                return;
            }
            if (i == i2 && j71VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            j71VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // xxb
    public final void updateColors() {
        try {
            this.E.setColor(eyb.v0(null, eyb.c6, false));
            try {
                io ioVar = this.N;
                if (ioVar != null) {
                    ioVar.u(eyb.v0(null, eyb.A6, false));
                }
                io ioVar2 = this.O;
                if (ioVar2 != null) {
                    ioVar2.u(eyb.v0(null, eyb.s6, false));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
