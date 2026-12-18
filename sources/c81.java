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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class c81 extends View implements c6c {
    public static final int[] d0;
    public static final int[] e0;
    public static long f0;
    public static Long g0;
    public static Long h0;
    public final Paint H;
    public RectF I;
    private Path J;
    public final Paint K;
    public final Paint L;
    public final LinearGradient M;
    public final LinearGradient N;
    public final Matrix O;
    public final Matrix P;
    public final jo Q;
    public final jo R;
    public final jo S;
    public final jo T;
    public vcb U;
    public boolean V;
    public boolean W;
    public final RectF a;
    public int a0;
    public final RectF b;
    public int[] b0;
    public final RectF c;
    public float[] c0;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final hn n;
    public boolean r;
    public final hn s;
    public final a81[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = j6c.Uj;
        int i2 = j6c.Qj;
        int i3 = j6c.Rj;
        int i4 = j6c.Yj;
        int i5 = j6c.Vj;
        int i6 = j6c.Sj;
        int i7 = j6c.Wj;
        int i8 = j6c.Zj;
        int i9 = j6c.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        f0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c81(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        i83 i83Var = i83.h;
        this.n = new hn(750L, this, i83Var);
        this.r = false;
        this.s = new hn(650L, this, i83Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        jo joVar = new jo(false, true, true);
        this.Q = joVar;
        jo joVar2 = new jo(false, true, true);
        this.R = joVar2;
        jo joVar3 = new jo(false, true, true);
        this.S = joVar3;
        jo joVar4 = new jo(false, true, true);
        this.T = joVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new a81[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(j6c.v0(null, j6c.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        joVar.n(0.2f, 450L, i83Var);
        joVar.B = 0.6f;
        joVar.u(j6c.v0(null, j6c.A6, false));
        joVar.x(cm.o());
        joVar.w(cm.M(32.0f));
        joVar.b = 17;
        joVar2.n(0.6f, 450L, i83Var);
        joVar2.B = 0.6f;
        joVar2.u(j6c.v0(null, j6c.s6, false));
        joVar2.w(cm.M(12.0f));
        joVar2.b = 17;
        joVar3.n(0.2f, 450L, i83Var);
        joVar3.B = 0.6f;
        joVar3.a.setShader(linearGradient2);
        joVar3.x(cm.o());
        joVar3.w(cm.M(32.0f));
        joVar3.b = 17;
        joVar4.n(0.6f, 450L, i83Var);
        joVar4.B = 0.6f;
        joVar4.a.setShader(linearGradient2);
        joVar4.x(cm.o());
        joVar4.w(cm.M(12.0f));
        joVar4.b = 17;
        int i3 = 0;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i3 >= a81VarArr.length) {
                return;
            }
            a81 a81Var = new a81(this);
            a81VarArr[i3] = a81Var;
            int s = j6c.s(j6c.v0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int s2 = j6c.s(j6c.v0(null, iArr[i3], false), 822083583);
            Typeface typeface = cm.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            a81Var.v = radialGradient;
            Matrix matrix = new Matrix();
            a81Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            a81Var.q.setShader(a81Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, jo joVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        joVar.C = (int) (f4 * 255.0f);
        joVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        joVar.draw(canvas);
        canvas.restore();
        joVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return v18.d3;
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
        a81[] a81VarArr;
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
        jo joVar;
        float f17;
        float f18;
        RectF rectF7;
        a81 a81Var;
        Canvas canvas2 = canvas;
        float e = this.n.e(false, this.h ? 1.0f : 0.0f);
        float e2 = this.s.e(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float U1 = cm.U1(0.0f, cm.O(d()), e2);
        rectF8.inset(U1, U1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float U12 = cm.U1(cm.O(38.0f), cm.O(10.0f), Math.max(e, e2));
        rectF10.inset(U12, U12);
        float X1 = cm.X1(e, 0, cm.M(60.0f));
        if (g0 == null) {
            g0 = Long.valueOf(System.currentTimeMillis());
        }
        boolean z3 = this.h;
        Long l = h0;
        if (z3) {
            if (l != null) {
                h0 = null;
            }
        } else if (l == null) {
            h0 = Long.valueOf(System.currentTimeMillis());
        }
        float currentTimeMillis = ((h0 == null ? System.currentTimeMillis() : r9.longValue()) - g0.longValue()) * 0.6f;
        float[] fArr2 = this.x;
        ql2.a(currentTimeMillis % 5400.0f, fArr2);
        float f19 = fArr2[0];
        float f20 = fArr2[1];
        if (e > 0.0f) {
            c = 1;
            Paint paint = this.H;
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
                    a81VarArr = this.w;
                    if (i2 < a81VarArr.length) {
                        break;
                    }
                    a81 a81Var2 = a81VarArr[i2];
                    ql2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f19), f20);
                    float min2 = Math.min(Math.max(fArr2[c], f19), f20);
                    if (e < f3 || min < min2) {
                        char c4 = c2;
                        float f21 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (e <= f2) {
                            boolean z4 = i;
                            float e3 = a81Var2.e.e(z4, a81Var2.c);
                            abs = a81Var2.f.e(z4, a81Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f21 = e3;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (e < f3) {
                                rectF3 = rectF10;
                                f21 = cm.U1((((float) Math.floor(f20 / 360.0f)) * 360.0f) + a81Var2.e.e(z5, a81Var2.c), f21, e);
                                abs = cm.U1(a81Var2.f.e(z5, a81Var2.d), abs, e);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (a81Var2.e.i || a81Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f22 = f3 - f;
                        float f23 = f3 - e;
                        f5 = U12;
                        jo joVar2 = a81Var2.k;
                        f6 = e;
                        Paint paint2 = a81Var2.s;
                        Paint paint3 = a81Var2.q;
                        RectF rectF11 = a81Var2.E.y;
                        RectF rectF12 = a81Var2.u;
                        f7 = X1;
                        f8 = f19;
                        float e4 = a81Var2.o.e(false, a81Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-cm.M(9.0f)) * e4, e4 * (-cm.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f21))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f21))) / 4.0d) + rectF12.centerY());
                        float e5 = a81Var2.h.e(false, a81Var2.g) * f22 * f23;
                        float e6 = a81Var2.m.e(false, a81Var2.l);
                        paint3.setAlpha((int) (f22 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, v18.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = e5;
                            RectF rectF14 = rectF2;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            a81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f23 / 0.75f) - 0.75f) * e6);
                            a81Var = a81Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, a81Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            joVar = joVar2;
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
                            if (a81Var2.x == f21 && a81Var2.y == abs && a81Var2.z == min3 && a81Var2.A == width3 && a81Var2.B == rectF12.width() && a81Var2.C == rectF12.centerX() && a81Var2.D == rectF12.centerY()) {
                                f11 = f21;
                            } else {
                                a81Var2.x = f21;
                                a81Var2.y = abs;
                                a81Var2.z = min3;
                                a81Var2.A = width3;
                                a81Var2.B = rectF12.width();
                                a81Var2.C = rectF12.centerX();
                                a81Var2.D = rectF12.centerY();
                                float f24 = f21 - abs;
                                float f25 = f21 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f26 = min3 * 2.0f;
                                f11 = f21;
                                float width4 = (min3 / ((float) ((rectF12.width() - f26) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f26) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                a81Var2.p.rewind();
                                float f27 = f25 - f24;
                                if (f27 >= 0.5f) {
                                    if (z6) {
                                        f12 = f25;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = wz8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f28 = (float) d2;
                                        float f29 = (float) sin;
                                        rectF11.set(f28 - min3, f29 - min3, f28 + min3, f29 + min3);
                                        a81Var2.p.arcTo(rectF11, (f24 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f25;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    a81Var2.p.arcTo(rectF12, f24 + width4, f27 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f30 = f12 - width4;
                                        float d4 = (float) wz8.d(f(f30), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f30)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        a81Var2.p.arcTo(rectF11, f30, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) wz8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        a81Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    a81Var2.p.arcTo(rectF6, f12 - width5, -(f27 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f31 = f24 + width5;
                                        double d8 = wz8.d(f(f31), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f31)) * d7) + rectF6.centerY();
                                        float f32 = (float) d8;
                                        float f33 = (float) sin4;
                                        rectF11.set(f32 - min3, f33 - min3, f32 + min3, f33 + min3);
                                        a81Var2.p.arcTo(rectF11, f31 + 180.0f, 90.0f);
                                    }
                                    a81Var2.p.close();
                                    a81Var2.p.computeBounds(a81Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    a81Var2.w.reset();
                                    a81Var2.w.setTranslate(centerX, centerY);
                                    a81Var2.v.setLocalMatrix(a81Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, v18.d4, 31);
                                    canvas2.drawPath(a81Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    joVar = joVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    a81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    a81Var = a81Var2;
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
                            a81Var2.w.reset();
                            a81Var2.w.setTranslate(centerX2, centerY2);
                            a81Var2.v.setLocalMatrix(a81Var2.w);
                            canvas2.saveLayerAlpha(rectF12, v18.d4, 31);
                            canvas2.drawPath(a81Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            joVar = joVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            a81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            a81Var = a81Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float e7 = a81Var.j.e(false, a81Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (e7 != f3) {
                            canvas2.save();
                            canvas2.scale(e7, e7, rectF7.centerX(), rectF7.centerY());
                        }
                        joVar.C = (int) (f9 * 255.0f);
                        joVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        joVar.draw(canvas2);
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
                jo joVar3 = this.R;
                jo joVar4 = this.Q;
                z = this.d;
                if (z) {
                    float f36 = (f3 - f4) * (f3 - f34);
                    a(canvas2, joVar4, rectF15.centerX(), rectF15.centerY() - cm.O(5.0f), 1.0f, f36);
                    a(canvas, joVar3, rectF15.centerX(), cm.O(22.0f) + rectF15.centerY(), 1.0f, f36);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f37 = f3 - f34;
                        float centerX3 = rectF15.centerX() - cm.U1(0.0f, cm.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - cm.U1(cm.O(5.0f), 0.0f, f4);
                        float f38 = f3;
                        float U13 = cm.U1(f38, 2.25f, f4);
                        float f39 = f37 * f4;
                        a(canvas, this.S, centerX3, centerY3, U13, f39);
                        float f40 = (f38 - f4) * f37;
                        a(canvas, joVar4, centerX3, centerY3, U13, f40);
                        float U14 = cm.U1(0.0f, cm.O(26.0f), f4) + rectF15.centerX();
                        float U15 = cm.U1(cm.O(22.0f), -cm.O(18.0f), f4) + rectF15.centerY();
                        float U16 = cm.U1(1.0f, 1.4f, f4);
                        a(canvas, this.T, U14, U15, U16, f39);
                        a(canvas, joVar3, U14, U15, U16, f40);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.U == null) {
                        vcb vcbVar = new vcb(25);
                        this.U = vcbVar;
                        vcbVar.N = 100;
                        vcbVar.L = z2;
                        vcbVar.G = z2;
                        vcbVar.J = false;
                        vcbVar.H = z2;
                        vcbVar.r = (byte) 18;
                        vcbVar.B = false;
                        vcbVar.j = cm.M(80.0f);
                        vcb vcbVar2 = this.U;
                        vcbVar2.w = 0.85f;
                        vcbVar2.v = 0.85f;
                        vcbVar2.u = 0.85f;
                        vcbVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.I;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), cm.M(150.0f)));
                    this.U.a.set(0.0f, 0.0f, min4, min4);
                    this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
                    this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.U.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
                    this.U.e(canvas, f4);
                    int i4 = (int) (f4 * 255.0f);
                    Paint paint4 = this.L;
                    paint4.setAlpha(i4);
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint4);
                    canvas.restore();
                    Paint paint5 = this.K;
                    paint5.setStrokeWidth(f35);
                    paint5.setAlpha(i4);
                    canvas.drawCircle(rectF15.centerX(), rectF15.centerY(), (rectF15.width() - f35) / 2.0f, paint5);
                    RectF rectF18 = this.I;
                    if (rectF18 == null || !rectF18.equals(rectF)) {
                        RectF rectF19 = this.I;
                        if (rectF19 == null) {
                            rectF19 = new RectF();
                            this.I = rectF19;
                        }
                        rectF19.set(rectF);
                        this.J.rewind();
                        if (!z) {
                            this.J.moveTo(rectF15.width() * 0.348f, rectF15.height() * 0.538f);
                            this.J.lineTo(rectF15.width() * 0.447f, rectF15.height() * 0.636f);
                            this.J.lineTo(rectF15.width() * 0.678f, rectF15.height() * 0.402f);
                        } else if (z == z2) {
                            this.J.moveTo(rectF15.width() * 0.2929f, rectF15.height() * 0.4369f);
                            this.J.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.J.lineTo(rectF15.width() * 0.4691f, rectF15.height() * 0.4369f);
                            this.J.moveTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.J.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.6548f);
                            this.J.moveTo(rectF15.width() * 0.5214f, rectF15.height() * 0.5821f);
                            this.J.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.J.lineTo(rectF15.width() * 0.6976f, rectF15.height() * 0.5821f);
                            this.J.moveTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.J.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.3643f);
                        }
                        this.J.offset(rectF15.left, rectF15.top);
                    }
                    if (!z) {
                        paint5.setStrokeWidth(cm.O(10.0f));
                        canvas.drawPath(this.J, paint5);
                    }
                }
                if (this.W) {
                    return;
                }
                invalidate();
                return;
            }
        }
        c2 = c;
        i2 = i;
        while (true) {
            a81VarArr = this.w;
            if (i2 < a81VarArr.length) {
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
        jo joVar32 = this.R;
        jo joVar42 = this.Q;
        z = this.d;
        if (z) {
        }
        if (f4 > 0.0f) {
        }
        if (this.W) {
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
        float a = cff.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + cm.M(14.0f)) {
            i = 0;
            while (true) {
                a81[] a81VarArr = this.w;
                if (i >= a81VarArr.length) {
                    break;
                }
                a81 a81Var = a81VarArr[i];
                float f = a81Var.c;
                float f2 = a81Var.d;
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
                if (getParent() != null && this.V) {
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
    public final void e(long j, boolean z, b81... b81VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        a81 a81Var;
        float f4;
        a81[] a81VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        b81[] b81VarArr2 = b81VarArr;
        hn hnVar = this.n;
        hn hnVar2 = this.s;
        jo joVar = this.T;
        jo joVar2 = this.S;
        jo joVar3 = this.R;
        jo joVar4 = this.Q;
        a81[] a81VarArr2 = this.w;
        float f8 = 1.0f;
        if (b81VarArr2 == null || b81VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                hnVar.e(true, 0.0f);
                hnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            joVar2.t(joVar4.i, false, z2);
            joVar4.t("0", z, z2);
            joVar2.t("0", z, z2);
            joVar.t(joVar3.i, false, z2);
            joVar3.t("KB", z, z2);
            joVar.t("KB", z, z2);
            for (a81 a81Var2 : a81VarArr2) {
                a81Var2.g = 0.0f;
                if (!z) {
                    a81Var2.h.e(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            hnVar.e(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = b81VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < b81VarArr2.length) {
            if (b81VarArr2[i2] == null) {
                b81 b81Var = new b81();
                b81VarArr2[i2] = b81Var;
                j3 = j4;
                b81Var.c = 0L;
            } else {
                j3 = j4;
            }
            b81 b81Var2 = b81VarArr2[i2];
            b81Var2.a = i2;
            boolean z5 = b81Var2.b;
            if (z5) {
                j3 += b81Var2.c;
            }
            if (b81Var2.c <= 0 || !z5) {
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
                hnVar.e(true, 0.0f);
                hnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            joVar2.t(joVar4.i, false, z4);
            joVar4.t("0", z, z4);
            joVar2.t("0", z, z4);
            joVar.t(joVar3.i, false, z4);
            joVar3.t("KB", z, z4);
            joVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < a81VarArr2.length) {
                a81 a81Var3 = a81VarArr2[i3];
                a81Var3.g = 0.0f;
                if (!z) {
                    a81Var3.h.e(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        a81[] a81VarArr3 = a81VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < b81VarArr2.length) {
            b81 b81Var3 = b81VarArr2[i4];
            if (b81Var3 == null || !b81Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = b81Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = a81VarArr3.length;
        int[] iArr = this.b0;
        if (iArr == null || iArr.length != b81VarArr2.length) {
            this.b0 = new int[b81VarArr2.length];
        }
        float[] fArr2 = this.c0;
        if (fArr2 == null || fArr2.length != b81VarArr2.length) {
            this.c0 = new float[b81VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = b81VarArr2.length;
            f = f9;
            fArr = this.c0;
            if (i6 >= length3) {
                break;
            }
            b81 b81Var4 = b81VarArr2[i6];
            int i7 = i6;
            if (b81Var4 != null) {
                a81VarArr = a81VarArr3;
                if (b81Var4.b) {
                    f5 = b81Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    a81VarArr3 = a81VarArr;
                }
            } else {
                a81VarArr = a81VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            a81VarArr3 = a81VarArr;
        }
        a81[] a81VarArr4 = a81VarArr3;
        cm.d3(fArr, this.b0);
        if (!this.d) {
            Arrays.sort(b81VarArr2, new wa((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > b81VarArr2.length) {
                    break;
                }
                b81 b81Var5 = b81VarArr2[i8];
                if (b81Var5.a == b81VarArr2.length - 1) {
                    b81 b81Var6 = b81VarArr2[0];
                    b81VarArr2[0] = b81Var5;
                    b81VarArr2[i8] = b81Var6;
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
        while (i9 < b81VarArr2.length) {
            b81 b81Var7 = b81VarArr2[i9];
            int i11 = b81Var7.a;
            int i12 = i9;
            float f12 = !b81Var7.b ? 0.0f : b81Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.b0[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            a81 a81Var4 = a81VarArr4[i11];
            jo joVar5 = joVar;
            jo joVar6 = joVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            a81Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.b0[i11] < 100) {
                    f3 = f8;
                    a81Var4.i = f3;
                    a81Var4.l = f8;
                    if (z) {
                        hn hnVar3 = a81Var4.h;
                        z3 = true;
                        hnVar3.e(true, f14);
                        a81 a81Var5 = a81VarArr4[i11];
                        a81Var5.j.e(true, a81Var5.i);
                        a81 a81Var6 = a81VarArr4[i11];
                        a81Var6.m.e(true, a81Var6.l);
                    } else {
                        z3 = true;
                    }
                    a81Var = a81VarArr4[i11];
                    if (a81Var.g > 0.0f) {
                        a81Var.k.t(spannableStringBuilder, z, z3);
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
                        a81 a81Var7 = a81VarArr4[i11];
                        a81Var7.c = (f15 + f16) / 2.0f;
                        a81Var7.d = Math.abs(f16 - f15) / 2.0f;
                        a81 a81Var8 = a81VarArr4[i11];
                        a81Var8.g = 0.0f;
                        if (!z) {
                            a81Var8.e.e(true, a81Var8.c);
                            a81 a81Var9 = a81VarArr4[i11];
                            a81Var9.f.e(true, a81Var9.d);
                            a81 a81Var10 = a81VarArr4[i11];
                            a81Var10.h.e(true, a81Var10.g);
                        }
                    } else {
                        a81 a81Var11 = a81VarArr4[i11];
                        a81Var11.c = (f15 + f16) / 2.0f;
                        a81Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            a81 a81Var12 = a81VarArr4[i11];
                            a81Var12.e.e(true, a81Var12.c);
                            a81 a81Var13 = a81VarArr4[i11];
                            a81Var13.f.e(true, a81Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    b81VarArr2 = b81VarArr;
                    joVar2 = joVar6;
                    joVar = joVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            a81Var4.i = f3;
            a81Var4.l = f8;
            if (z) {
            }
            a81Var = a81VarArr4[i11];
            if (a81Var.g > 0.0f) {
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
            b81VarArr2 = b81VarArr;
            joVar2 = joVar6;
            joVar = joVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        jo joVar7 = joVar;
        jo joVar8 = joVar2;
        String[] split = cm.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        joVar4.t(str, z, true);
        joVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (hnVar2.c > 0.0f) {
            joVar8.t(joVar4.i, z, true);
            joVar7.t(joVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            hnVar2.e(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i >= a81VarArr.length) {
                return;
            }
            a81 a81Var = a81VarArr[i];
            if (a81Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    a81Var.b = pyb.d(iArr[i], cm.M(16.0f), cm.M(16.0f), -1);
                } else {
                    a81Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
        this.W = false;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i >= a81VarArr.length) {
                return;
            }
            Bitmap bitmap = a81VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                a81VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(b());
        int M2 = cm.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.O;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.M.setLocalMatrix(matrix);
        Matrix matrix2 = this.P;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.N.setLocalMatrix(matrix2);
        vcb vcbVar = this.U;
        if (vcbVar != null) {
            vcbVar.a.set(0.0f, 0.0f, cm.M(140.0f), cm.M(140.0f));
            this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
            this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.U.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
    }

    public void setInterceptTouch(boolean z) {
        this.V = z;
    }

    public void setSelected(int i) {
        if (i == this.a0) {
            return;
        }
        int i2 = 0;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i2 >= a81VarArr.length) {
                this.a0 = i;
                invalidate();
                return;
            }
            if (i == i2 && a81VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            a81VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.H.setColor(j6c.v0(null, j6c.c6, false));
            try {
                jo joVar = this.Q;
                if (joVar != null) {
                    joVar.u(j6c.v0(null, j6c.A6, false));
                }
                jo joVar2 = this.R;
                if (joVar2 != null) {
                    joVar2.u(j6c.v0(null, j6c.s6, false));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
