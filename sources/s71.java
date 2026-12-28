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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class s71 extends View implements tie {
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
    public final uo Q;
    public final uo R;
    public final uo S;
    public final uo T;
    public i3b U;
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
    public final sn n;
    public boolean r;
    public final sn s;
    public final q71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = aje.Uj;
        int i2 = aje.Qj;
        int i3 = aje.Rj;
        int i4 = aje.Yj;
        int i5 = aje.Vj;
        int i6 = aje.Sj;
        int i7 = aje.Wj;
        int i8 = aje.Zj;
        int i9 = aje.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        f0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        h63 h63Var = h63.h;
        this.n = new sn(750L, this, h63Var);
        this.r = false;
        this.s = new sn(650L, this, h63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        uo uoVar = new uo(false, true, true);
        this.Q = uoVar;
        uo uoVar2 = new uo(false, true, true);
        this.R = uoVar2;
        uo uoVar3 = new uo(false, true, true);
        this.S = uoVar3;
        uo uoVar4 = new uo(false, true, true);
        this.T = uoVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new q71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(aje.v0(null, aje.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        uoVar.n(0.2f, 450L, h63Var);
        uoVar.B = 0.6f;
        uoVar.u(aje.v0(null, aje.A6, false));
        uoVar.x(nm.o());
        uoVar.w(nm.M(32.0f));
        uoVar.b = 17;
        uoVar2.n(0.6f, 450L, h63Var);
        uoVar2.B = 0.6f;
        uoVar2.u(aje.v0(null, aje.s6, false));
        uoVar2.w(nm.M(12.0f));
        uoVar2.b = 17;
        uoVar3.n(0.2f, 450L, h63Var);
        uoVar3.B = 0.6f;
        uoVar3.a.setShader(linearGradient2);
        uoVar3.x(nm.o());
        uoVar3.w(nm.M(32.0f));
        uoVar3.b = 17;
        uoVar4.n(0.6f, 450L, h63Var);
        uoVar4.B = 0.6f;
        uoVar4.a.setShader(linearGradient2);
        uoVar4.x(nm.o());
        uoVar4.w(nm.M(12.0f));
        uoVar4.b = 17;
        int i3 = 0;
        while (true) {
            q71[] q71VarArr = this.w;
            if (i3 >= q71VarArr.length) {
                return;
            }
            q71 q71Var = new q71(this);
            q71VarArr[i3] = q71Var;
            int s = aje.s(aje.v0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int s2 = aje.s(aje.v0(null, iArr[i3], false), 822083583);
            Typeface typeface = nm.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            q71Var.v = radialGradient;
            Matrix matrix = new Matrix();
            q71Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            q71Var.q.setShader(q71Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, uo uoVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        uoVar.C = (int) (f4 * 255.0f);
        uoVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        uoVar.draw(canvas);
        canvas.restore();
        uoVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return yv7.d3;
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
        q71[] q71VarArr;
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
        uo uoVar;
        float f17;
        float f18;
        RectF rectF7;
        q71 q71Var;
        Canvas canvas2 = canvas;
        float f19 = this.n.f(false, this.h ? 1.0f : 0.0f);
        float f20 = this.s.f(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float V1 = nm.V1(0.0f, nm.O(d()), f20);
        rectF8.inset(V1, V1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float V12 = nm.V1(nm.O(38.0f), nm.O(10.0f), Math.max(f19, f20));
        rectF10.inset(V12, V12);
        float Y1 = nm.Y1(f19, 0, nm.M(60.0f));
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
        xj2.a(currentTimeMillis % 5400.0f, fArr2);
        float f21 = fArr2[0];
        float f22 = fArr2[1];
        if (f19 > 0.0f) {
            c = 1;
            Paint paint = this.H;
            paint.setStrokeWidth(V12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * f19));
            i = 0;
            f = f20;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - V12) / 2.0f, paint);
            paint.setAlpha(alpha);
        } else {
            f = f20;
            c = 1;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
            if (f <= 0.0f) {
                c2 = 0;
                i2 = i;
                while (true) {
                    q71VarArr = this.w;
                    if (i2 < q71VarArr.length) {
                        break;
                    }
                    q71 q71Var2 = q71VarArr[i2];
                    xj2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f21), f22);
                    float min2 = Math.min(Math.max(fArr2[c], f21), f22);
                    if (f19 < f3 || min < min2) {
                        char c4 = c2;
                        float f23 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (f19 <= f2) {
                            boolean z4 = i;
                            float f24 = q71Var2.e.f(z4, q71Var2.c);
                            abs = q71Var2.f.f(z4, q71Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f23 = f24;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (f19 < f3) {
                                rectF3 = rectF10;
                                f23 = nm.V1((((float) Math.floor(f22 / 360.0f)) * 360.0f) + q71Var2.e.f(z5, q71Var2.c), f23, f19);
                                abs = nm.V1(q71Var2.f.f(z5, q71Var2.d), abs, f19);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (q71Var2.e.i || q71Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f25 = f3 - f;
                        float f26 = f3 - f19;
                        f5 = V12;
                        uo uoVar2 = q71Var2.k;
                        f6 = f19;
                        Paint paint2 = q71Var2.s;
                        Paint paint3 = q71Var2.q;
                        RectF rectF11 = q71Var2.E.y;
                        RectF rectF12 = q71Var2.u;
                        f7 = Y1;
                        f8 = f21;
                        float f27 = q71Var2.o.f(false, q71Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-nm.M(9.0f)) * f27, f27 * (-nm.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f23))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f23))) / 4.0d) + rectF12.centerY());
                        float f28 = q71Var2.h.f(false, q71Var2.g) * f25 * f26;
                        float f29 = q71Var2.m.f(false, q71Var2.l);
                        paint3.setAlpha((int) (f25 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, yv7.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = f28;
                            RectF rectF14 = rectF2;
                            f10 = f22;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            q71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f26 / 0.75f) - 0.75f) * f29);
                            q71Var = q71Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, q71Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            uoVar = uoVar2;
                            f18 = width2;
                            f15 = 0.0f;
                        } else {
                            rectF4 = rectF2;
                            f9 = f28;
                            f10 = f22;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            float min3 = Math.min(Math.min(f7, (rectF12.width() - rectF3.width()) / 4.0f), (float) ((rectF3.width() / 2.0f) * (abs / 180.0f) * 3.141592653589793d));
                            float width3 = (rectF12.width() - rectF3.width()) / 2.0f;
                            if (q71Var2.x == f23 && q71Var2.y == abs && q71Var2.z == min3 && q71Var2.A == width3 && q71Var2.B == rectF12.width() && q71Var2.C == rectF12.centerX() && q71Var2.D == rectF12.centerY()) {
                                f11 = f23;
                            } else {
                                q71Var2.x = f23;
                                q71Var2.y = abs;
                                q71Var2.z = min3;
                                q71Var2.A = width3;
                                q71Var2.B = rectF12.width();
                                q71Var2.C = rectF12.centerX();
                                q71Var2.D = rectF12.centerY();
                                float f30 = f23 - abs;
                                float f31 = f23 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f32 = min3 * 2.0f;
                                f11 = f23;
                                float width4 = (min3 / ((float) ((rectF12.width() - f32) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f32) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                q71Var2.p.rewind();
                                float f33 = f31 - f30;
                                if (f33 >= 0.5f) {
                                    if (z6) {
                                        f12 = f31;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = vs8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f34 = (float) d2;
                                        float f35 = (float) sin;
                                        rectF11.set(f34 - min3, f35 - min3, f34 + min3, f35 + min3);
                                        q71Var2.p.arcTo(rectF11, (f30 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f31;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    q71Var2.p.arcTo(rectF12, f30 + width4, f33 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f36 = f12 - width4;
                                        float d4 = (float) vs8.d(f(f36), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f36)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        q71Var2.p.arcTo(rectF11, f36, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) vs8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        q71Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    q71Var2.p.arcTo(rectF6, f12 - width5, -(f33 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f37 = f30 + width5;
                                        double d8 = vs8.d(f(f37), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f37)) * d7) + rectF6.centerY();
                                        float f38 = (float) d8;
                                        float f39 = (float) sin4;
                                        rectF11.set(f38 - min3, f39 - min3, f38 + min3, f39 + min3);
                                        q71Var2.p.arcTo(rectF11, f37 + 180.0f, 90.0f);
                                    }
                                    q71Var2.p.close();
                                    q71Var2.p.computeBounds(q71Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    q71Var2.w.reset();
                                    q71Var2.w.setTranslate(centerX, centerY);
                                    q71Var2.v.setLocalMatrix(q71Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, yv7.d4, 31);
                                    canvas2.drawPath(q71Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    uoVar = uoVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    q71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    q71Var = q71Var2;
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
                            q71Var2.w.reset();
                            q71Var2.w.setTranslate(centerX2, centerY2);
                            q71Var2.v.setLocalMatrix(q71Var2.w);
                            canvas2.saveLayerAlpha(rectF12, yv7.d4, 31);
                            canvas2.drawPath(q71Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            uoVar = uoVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            q71Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            q71Var = q71Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float f40 = q71Var.j.f(false, q71Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (f40 != f3) {
                            canvas2.save();
                            canvas2.scale(f40, f40, rectF7.centerX(), rectF7.centerY());
                        }
                        uoVar.C = (int) (f9 * 255.0f);
                        uoVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        uoVar.draw(canvas2);
                        if (f40 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = f19;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = V12;
                        f7 = Y1;
                        f8 = f21;
                        fArr = fArr2;
                        f10 = f22;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    V12 = f5;
                    f22 = f10;
                    rectF10 = rectF3;
                    f19 = f6;
                    Y1 = f7;
                    f21 = f8;
                    fArr2 = fArr;
                    rectF8 = rectF5;
                    rectF9 = rectF4;
                    c = 1;
                    f2 = 0.0f;
                    i = 0;
                }
                float f41 = f19;
                RectF rectF15 = rectF8;
                RectF rectF16 = rectF9;
                float f42 = V12;
                f4 = f;
                uo uoVar3 = this.R;
                uo uoVar4 = this.Q;
                z = this.d;
                if (z) {
                    float f43 = (f3 - f4) * (f3 - f41);
                    a(canvas2, uoVar4, rectF15.centerX(), rectF15.centerY() - nm.O(5.0f), 1.0f, f43);
                    a(canvas, uoVar3, rectF15.centerX(), nm.O(22.0f) + rectF15.centerY(), 1.0f, f43);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f44 = f3 - f41;
                        float centerX3 = rectF15.centerX() - nm.V1(0.0f, nm.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - nm.V1(nm.O(5.0f), 0.0f, f4);
                        float f45 = f3;
                        float V13 = nm.V1(f45, 2.25f, f4);
                        float f46 = f44 * f4;
                        a(canvas, this.S, centerX3, centerY3, V13, f46);
                        float f47 = (f45 - f4) * f44;
                        a(canvas, uoVar4, centerX3, centerY3, V13, f47);
                        float V14 = nm.V1(0.0f, nm.O(26.0f), f4) + rectF15.centerX();
                        float V15 = nm.V1(nm.O(22.0f), -nm.O(18.0f), f4) + rectF15.centerY();
                        float V16 = nm.V1(1.0f, 1.4f, f4);
                        a(canvas, this.T, V14, V15, V16, f46);
                        a(canvas, uoVar3, V14, V15, V16, f47);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.U == null) {
                        i3b i3bVar = new i3b(25);
                        this.U = i3bVar;
                        i3bVar.N = 100;
                        i3bVar.L = z2;
                        i3bVar.G = z2;
                        i3bVar.J = false;
                        i3bVar.H = z2;
                        i3bVar.r = (byte) 18;
                        i3bVar.B = false;
                        i3bVar.j = nm.M(80.0f);
                        i3b i3bVar2 = this.U;
                        i3bVar2.w = 0.85f;
                        i3bVar2.v = 0.85f;
                        i3bVar2.u = 0.85f;
                        i3bVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.I;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), nm.M(150.0f)));
                    this.U.a.set(0.0f, 0.0f, min4, min4);
                    this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
                    this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.U.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
                    this.U.e(canvas, f4);
                    int i4 = (int) (f4 * 255.0f);
                    Paint paint4 = this.L;
                    paint4.setAlpha(i4);
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint4);
                    canvas.restore();
                    Paint paint5 = this.K;
                    paint5.setStrokeWidth(f42);
                    paint5.setAlpha(i4);
                    canvas.drawCircle(rectF15.centerX(), rectF15.centerY(), (rectF15.width() - f42) / 2.0f, paint5);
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
                        paint5.setStrokeWidth(nm.O(10.0f));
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
            q71VarArr = this.w;
            if (i2 < q71VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            V12 = f5;
            f22 = f10;
            rectF10 = rectF3;
            f19 = f6;
            Y1 = f7;
            f21 = f8;
            fArr2 = fArr;
            rectF8 = rectF5;
            rectF9 = rectF4;
            c = 1;
            f2 = 0.0f;
            i = 0;
        }
        float f412 = f19;
        RectF rectF152 = rectF8;
        RectF rectF162 = rectF9;
        float f422 = V12;
        f4 = f;
        uo uoVar32 = this.R;
        uo uoVar42 = this.Q;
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
        float a = srh.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + nm.M(14.0f)) {
            i = 0;
            while (true) {
                q71[] q71VarArr = this.w;
                if (i >= q71VarArr.length) {
                    break;
                }
                q71 q71Var = q71VarArr[i];
                float f = q71Var.c;
                float f2 = q71Var.d;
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
    public final void e(long j, boolean z, r71... r71VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        q71 q71Var;
        float f4;
        q71[] q71VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        r71[] r71VarArr2 = r71VarArr;
        sn snVar = this.n;
        sn snVar2 = this.s;
        uo uoVar = this.T;
        uo uoVar2 = this.S;
        uo uoVar3 = this.R;
        uo uoVar4 = this.Q;
        q71[] q71VarArr2 = this.w;
        float f8 = 1.0f;
        if (r71VarArr2 == null || r71VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                snVar.f(true, 0.0f);
                snVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            uoVar2.t(uoVar4.i, false, z2);
            uoVar4.t("0", z, z2);
            uoVar2.t("0", z, z2);
            uoVar.t(uoVar3.i, false, z2);
            uoVar3.t("KB", z, z2);
            uoVar.t("KB", z, z2);
            for (q71 q71Var2 : q71VarArr2) {
                q71Var2.g = 0.0f;
                if (!z) {
                    q71Var2.h.f(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            snVar.f(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = r71VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < r71VarArr2.length) {
            if (r71VarArr2[i2] == null) {
                r71 r71Var = new r71();
                r71VarArr2[i2] = r71Var;
                j3 = j4;
                r71Var.c = 0L;
            } else {
                j3 = j4;
            }
            r71 r71Var2 = r71VarArr2[i2];
            r71Var2.a = i2;
            boolean z5 = r71Var2.b;
            if (z5) {
                j3 += r71Var2.c;
            }
            if (r71Var2.c <= 0 || !z5) {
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
                snVar.f(true, 0.0f);
                snVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            uoVar2.t(uoVar4.i, false, z4);
            uoVar4.t("0", z, z4);
            uoVar2.t("0", z, z4);
            uoVar.t(uoVar3.i, false, z4);
            uoVar3.t("KB", z, z4);
            uoVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < q71VarArr2.length) {
                q71 q71Var3 = q71VarArr2[i3];
                q71Var3.g = 0.0f;
                if (!z) {
                    q71Var3.h.f(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        q71[] q71VarArr3 = q71VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < r71VarArr2.length) {
            r71 r71Var3 = r71VarArr2[i4];
            if (r71Var3 == null || !r71Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = r71Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = q71VarArr3.length;
        int[] iArr = this.b0;
        if (iArr == null || iArr.length != r71VarArr2.length) {
            this.b0 = new int[r71VarArr2.length];
        }
        float[] fArr2 = this.c0;
        if (fArr2 == null || fArr2.length != r71VarArr2.length) {
            this.c0 = new float[r71VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = r71VarArr2.length;
            f = f9;
            fArr = this.c0;
            if (i6 >= length3) {
                break;
            }
            r71 r71Var4 = r71VarArr2[i6];
            int i7 = i6;
            if (r71Var4 != null) {
                q71VarArr = q71VarArr3;
                if (r71Var4.b) {
                    f5 = r71Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    q71VarArr3 = q71VarArr;
                }
            } else {
                q71VarArr = q71VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            q71VarArr3 = q71VarArr;
        }
        q71[] q71VarArr4 = q71VarArr3;
        nm.f3(fArr, this.b0);
        if (!this.d) {
            Arrays.sort(r71VarArr2, new ua((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > r71VarArr2.length) {
                    break;
                }
                r71 r71Var5 = r71VarArr2[i8];
                if (r71Var5.a == r71VarArr2.length - 1) {
                    r71 r71Var6 = r71VarArr2[0];
                    r71VarArr2[0] = r71Var5;
                    r71VarArr2[i8] = r71Var6;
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
        while (i9 < r71VarArr2.length) {
            r71 r71Var7 = r71VarArr2[i9];
            int i11 = r71Var7.a;
            int i12 = i9;
            float f12 = !r71Var7.b ? 0.0f : r71Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.b0[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            q71 q71Var4 = q71VarArr4[i11];
            uo uoVar5 = uoVar;
            uo uoVar6 = uoVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            q71Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.b0[i11] < 100) {
                    f3 = f8;
                    q71Var4.i = f3;
                    q71Var4.l = f8;
                    if (z) {
                        sn snVar3 = q71Var4.h;
                        z3 = true;
                        snVar3.f(true, f14);
                        q71 q71Var5 = q71VarArr4[i11];
                        q71Var5.j.f(true, q71Var5.i);
                        q71 q71Var6 = q71VarArr4[i11];
                        q71Var6.m.f(true, q71Var6.l);
                    } else {
                        z3 = true;
                    }
                    q71Var = q71VarArr4[i11];
                    if (q71Var.g > 0.0f) {
                        q71Var.k.t(spannableStringBuilder, z, z3);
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
                        q71 q71Var7 = q71VarArr4[i11];
                        q71Var7.c = (f15 + f16) / 2.0f;
                        q71Var7.d = Math.abs(f16 - f15) / 2.0f;
                        q71 q71Var8 = q71VarArr4[i11];
                        q71Var8.g = 0.0f;
                        if (!z) {
                            q71Var8.e.f(true, q71Var8.c);
                            q71 q71Var9 = q71VarArr4[i11];
                            q71Var9.f.f(true, q71Var9.d);
                            q71 q71Var10 = q71VarArr4[i11];
                            q71Var10.h.f(true, q71Var10.g);
                        }
                    } else {
                        q71 q71Var11 = q71VarArr4[i11];
                        q71Var11.c = (f15 + f16) / 2.0f;
                        q71Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            q71 q71Var12 = q71VarArr4[i11];
                            q71Var12.e.f(true, q71Var12.c);
                            q71 q71Var13 = q71VarArr4[i11];
                            q71Var13.f.f(true, q71Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    r71VarArr2 = r71VarArr;
                    uoVar2 = uoVar6;
                    uoVar = uoVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            q71Var4.i = f3;
            q71Var4.l = f8;
            if (z) {
            }
            q71Var = q71VarArr4[i11];
            if (q71Var.g > 0.0f) {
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
            r71VarArr2 = r71VarArr;
            uoVar2 = uoVar6;
            uoVar = uoVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        uo uoVar7 = uoVar;
        uo uoVar8 = uoVar2;
        String[] split = nm.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        uoVar4.t(str, z, true);
        uoVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (snVar2.c > 0.0f) {
            uoVar8.t(uoVar4.i, z, true);
            uoVar7.t(uoVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            snVar2.f(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            q71[] q71VarArr = this.w;
            if (i >= q71VarArr.length) {
                return;
            }
            q71 q71Var = q71VarArr[i];
            if (q71Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    q71Var.b = mob.d(iArr[i], nm.M(16.0f), nm.M(16.0f), -1);
                } else {
                    q71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            q71[] q71VarArr = this.w;
            if (i >= q71VarArr.length) {
                return;
            }
            Bitmap bitmap = q71VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                q71VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(b());
        int M2 = nm.M(172.0f);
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
        i3b i3bVar = this.U;
        if (i3bVar != null) {
            i3bVar.a.set(0.0f, 0.0f, nm.M(140.0f), nm.M(140.0f));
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
            q71[] q71VarArr = this.w;
            if (i2 >= q71VarArr.length) {
                this.a0 = i;
                invalidate();
                return;
            }
            if (i == i2 && q71VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            q71VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.H.setColor(aje.v0(null, aje.c6, false));
            try {
                uo uoVar = this.Q;
                if (uoVar != null) {
                    uoVar.u(aje.v0(null, aje.A6, false));
                }
                uo uoVar2 = this.R;
                if (uoVar2 != null) {
                    uoVar2.u(aje.v0(null, aje.s6, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
