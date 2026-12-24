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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class c91 extends View implements e8c {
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
    public final jp Q;
    public final jp R;
    public final jp S;
    public final jp T;
    public seb U;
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
    public final io n;
    public boolean r;
    public final io s;
    public final a91[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = l8c.Uj;
        int i2 = l8c.Qj;
        int i3 = l8c.Rj;
        int i4 = l8c.Yj;
        int i5 = l8c.Vj;
        int i6 = l8c.Sj;
        int i7 = l8c.Wj;
        int i8 = l8c.Zj;
        int i9 = l8c.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        f0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c91(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        m93 m93Var = m93.h;
        this.n = new io(750L, this, m93Var);
        this.r = false;
        this.s = new io(650L, this, m93Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        jp jpVar = new jp(false, true, true);
        this.Q = jpVar;
        jp jpVar2 = new jp(false, true, true);
        this.R = jpVar2;
        jp jpVar3 = new jp(false, true, true);
        this.S = jpVar3;
        jp jpVar4 = new jp(false, true, true);
        this.T = jpVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new a91[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(l8c.v0(null, l8c.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        jpVar.n(0.2f, 450L, m93Var);
        jpVar.B = 0.6f;
        jpVar.u(l8c.v0(null, l8c.A6, false));
        jpVar.x(cn.o());
        jpVar.w(cn.M(32.0f));
        jpVar.b = 17;
        jpVar2.n(0.6f, 450L, m93Var);
        jpVar2.B = 0.6f;
        jpVar2.u(l8c.v0(null, l8c.s6, false));
        jpVar2.w(cn.M(12.0f));
        jpVar2.b = 17;
        jpVar3.n(0.2f, 450L, m93Var);
        jpVar3.B = 0.6f;
        jpVar3.a.setShader(linearGradient2);
        jpVar3.x(cn.o());
        jpVar3.w(cn.M(32.0f));
        jpVar3.b = 17;
        jpVar4.n(0.6f, 450L, m93Var);
        jpVar4.B = 0.6f;
        jpVar4.a.setShader(linearGradient2);
        jpVar4.x(cn.o());
        jpVar4.w(cn.M(12.0f));
        jpVar4.b = 17;
        int i3 = 0;
        while (true) {
            a91[] a91VarArr = this.w;
            if (i3 >= a91VarArr.length) {
                return;
            }
            a91 a91Var = new a91(this);
            a91VarArr[i3] = a91Var;
            int s = l8c.s(l8c.v0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int s2 = l8c.s(l8c.v0(null, iArr[i3], false), 822083583);
            Typeface typeface = cn.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            a91Var.v = radialGradient;
            Matrix matrix = new Matrix();
            a91Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            a91Var.q.setShader(a91Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, jp jpVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        jpVar.C = (int) (f4 * 255.0f);
        jpVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        jpVar.draw(canvas);
        canvas.restore();
        jpVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return j38.d3;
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
        a91[] a91VarArr;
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
        jp jpVar;
        float f17;
        float f18;
        RectF rectF7;
        a91 a91Var;
        Canvas canvas2 = canvas;
        float f19 = this.n.f(false, this.h ? 1.0f : 0.0f);
        float f20 = this.s.f(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float V1 = cn.V1(0.0f, cn.O(d()), f20);
        rectF8.inset(V1, V1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float V12 = cn.V1(cn.O(38.0f), cn.O(10.0f), Math.max(f19, f20));
        rectF10.inset(V12, V12);
        float Y1 = cn.Y1(f19, 0, cn.M(60.0f));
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
        tm2.a(currentTimeMillis % 5400.0f, fArr2);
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
                    a91VarArr = this.w;
                    if (i2 < a91VarArr.length) {
                        break;
                    }
                    a91 a91Var2 = a91VarArr[i2];
                    tm2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f21), f22);
                    float min2 = Math.min(Math.max(fArr2[c], f21), f22);
                    if (f19 < f3 || min < min2) {
                        char c4 = c2;
                        float f23 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (f19 <= f2) {
                            boolean z4 = i;
                            float f24 = a91Var2.e.f(z4, a91Var2.c);
                            abs = a91Var2.f.f(z4, a91Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f23 = f24;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (f19 < f3) {
                                rectF3 = rectF10;
                                f23 = cn.V1((((float) Math.floor(f22 / 360.0f)) * 360.0f) + a91Var2.e.f(z5, a91Var2.c), f23, f19);
                                abs = cn.V1(a91Var2.f.f(z5, a91Var2.d), abs, f19);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (a91Var2.e.i || a91Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f25 = f3 - f;
                        float f26 = f3 - f19;
                        f5 = V12;
                        jp jpVar2 = a91Var2.k;
                        f6 = f19;
                        Paint paint2 = a91Var2.s;
                        Paint paint3 = a91Var2.q;
                        RectF rectF11 = a91Var2.E.y;
                        RectF rectF12 = a91Var2.u;
                        f7 = Y1;
                        f8 = f21;
                        float f27 = a91Var2.o.f(false, a91Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-cn.M(9.0f)) * f27, f27 * (-cn.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f23))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f23))) / 4.0d) + rectF12.centerY());
                        float f28 = a91Var2.h.f(false, a91Var2.g) * f25 * f26;
                        float f29 = a91Var2.m.f(false, a91Var2.l);
                        paint3.setAlpha((int) (f25 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, j38.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = f28;
                            RectF rectF14 = rectF2;
                            f10 = f22;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            a91Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f26 / 0.75f) - 0.75f) * f29);
                            a91Var = a91Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, a91Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            jpVar = jpVar2;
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
                            if (a91Var2.x == f23 && a91Var2.y == abs && a91Var2.z == min3 && a91Var2.A == width3 && a91Var2.B == rectF12.width() && a91Var2.C == rectF12.centerX() && a91Var2.D == rectF12.centerY()) {
                                f11 = f23;
                            } else {
                                a91Var2.x = f23;
                                a91Var2.y = abs;
                                a91Var2.z = min3;
                                a91Var2.A = width3;
                                a91Var2.B = rectF12.width();
                                a91Var2.C = rectF12.centerX();
                                a91Var2.D = rectF12.centerY();
                                float f30 = f23 - abs;
                                float f31 = f23 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f32 = min3 * 2.0f;
                                f11 = f23;
                                float width4 = (min3 / ((float) ((rectF12.width() - f32) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f32) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                a91Var2.p.rewind();
                                float f33 = f31 - f30;
                                if (f33 >= 0.5f) {
                                    if (z6) {
                                        f12 = f31;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = j19.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f34 = (float) d2;
                                        float f35 = (float) sin;
                                        rectF11.set(f34 - min3, f35 - min3, f34 + min3, f35 + min3);
                                        a91Var2.p.arcTo(rectF11, (f30 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f31;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    a91Var2.p.arcTo(rectF12, f30 + width4, f33 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f36 = f12 - width4;
                                        float d4 = (float) j19.d(f(f36), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f36)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        a91Var2.p.arcTo(rectF11, f36, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) j19.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        a91Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    a91Var2.p.arcTo(rectF6, f12 - width5, -(f33 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f37 = f30 + width5;
                                        double d8 = j19.d(f(f37), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f37)) * d7) + rectF6.centerY();
                                        float f38 = (float) d8;
                                        float f39 = (float) sin4;
                                        rectF11.set(f38 - min3, f39 - min3, f38 + min3, f39 + min3);
                                        a91Var2.p.arcTo(rectF11, f37 + 180.0f, 90.0f);
                                    }
                                    a91Var2.p.close();
                                    a91Var2.p.computeBounds(a91Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    a91Var2.w.reset();
                                    a91Var2.w.setTranslate(centerX, centerY);
                                    a91Var2.v.setLocalMatrix(a91Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, j38.d4, 31);
                                    canvas2.drawPath(a91Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    jpVar = jpVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    a91Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    a91Var = a91Var2;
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
                            a91Var2.w.reset();
                            a91Var2.w.setTranslate(centerX2, centerY2);
                            a91Var2.v.setLocalMatrix(a91Var2.w);
                            canvas2.saveLayerAlpha(rectF12, j38.d4, 31);
                            canvas2.drawPath(a91Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            jpVar = jpVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            a91Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            a91Var = a91Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float f40 = a91Var.j.f(false, a91Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (f40 != f3) {
                            canvas2.save();
                            canvas2.scale(f40, f40, rectF7.centerX(), rectF7.centerY());
                        }
                        jpVar.C = (int) (f9 * 255.0f);
                        jpVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        jpVar.draw(canvas2);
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
                jp jpVar3 = this.R;
                jp jpVar4 = this.Q;
                z = this.d;
                if (z) {
                    float f43 = (f3 - f4) * (f3 - f41);
                    a(canvas2, jpVar4, rectF15.centerX(), rectF15.centerY() - cn.O(5.0f), 1.0f, f43);
                    a(canvas, jpVar3, rectF15.centerX(), cn.O(22.0f) + rectF15.centerY(), 1.0f, f43);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f44 = f3 - f41;
                        float centerX3 = rectF15.centerX() - cn.V1(0.0f, cn.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - cn.V1(cn.O(5.0f), 0.0f, f4);
                        float f45 = f3;
                        float V13 = cn.V1(f45, 2.25f, f4);
                        float f46 = f44 * f4;
                        a(canvas, this.S, centerX3, centerY3, V13, f46);
                        float f47 = (f45 - f4) * f44;
                        a(canvas, jpVar4, centerX3, centerY3, V13, f47);
                        float V14 = cn.V1(0.0f, cn.O(26.0f), f4) + rectF15.centerX();
                        float V15 = cn.V1(cn.O(22.0f), -cn.O(18.0f), f4) + rectF15.centerY();
                        float V16 = cn.V1(1.0f, 1.4f, f4);
                        a(canvas, this.T, V14, V15, V16, f46);
                        a(canvas, jpVar3, V14, V15, V16, f47);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.U == null) {
                        seb sebVar = new seb(25);
                        this.U = sebVar;
                        sebVar.N = 100;
                        sebVar.L = z2;
                        sebVar.G = z2;
                        sebVar.J = false;
                        sebVar.H = z2;
                        sebVar.r = (byte) 18;
                        sebVar.B = false;
                        sebVar.j = cn.M(80.0f);
                        seb sebVar2 = this.U;
                        sebVar2.w = 0.85f;
                        sebVar2.v = 0.85f;
                        sebVar2.u = 0.85f;
                        sebVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.I;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), cn.M(150.0f)));
                    this.U.a.set(0.0f, 0.0f, min4, min4);
                    this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
                    this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.U.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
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
                        paint5.setStrokeWidth(cn.O(10.0f));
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
            a91VarArr = this.w;
            if (i2 < a91VarArr.length) {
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
        jp jpVar32 = this.R;
        jp jpVar42 = this.Q;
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
        float a = phf.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + cn.M(14.0f)) {
            i = 0;
            while (true) {
                a91[] a91VarArr = this.w;
                if (i >= a91VarArr.length) {
                    break;
                }
                a91 a91Var = a91VarArr[i];
                float f = a91Var.c;
                float f2 = a91Var.d;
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
    public final void e(long j, boolean z, b91... b91VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        a91 a91Var;
        float f4;
        a91[] a91VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        b91[] b91VarArr2 = b91VarArr;
        io ioVar = this.n;
        io ioVar2 = this.s;
        jp jpVar = this.T;
        jp jpVar2 = this.S;
        jp jpVar3 = this.R;
        jp jpVar4 = this.Q;
        a91[] a91VarArr2 = this.w;
        float f8 = 1.0f;
        if (b91VarArr2 == null || b91VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                ioVar.f(true, 0.0f);
                ioVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            jpVar2.t(jpVar4.i, false, z2);
            jpVar4.t("0", z, z2);
            jpVar2.t("0", z, z2);
            jpVar.t(jpVar3.i, false, z2);
            jpVar3.t("KB", z, z2);
            jpVar.t("KB", z, z2);
            for (a91 a91Var2 : a91VarArr2) {
                a91Var2.g = 0.0f;
                if (!z) {
                    a91Var2.h.f(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            ioVar.f(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = b91VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < b91VarArr2.length) {
            if (b91VarArr2[i2] == null) {
                b91 b91Var = new b91();
                b91VarArr2[i2] = b91Var;
                j3 = j4;
                b91Var.c = 0L;
            } else {
                j3 = j4;
            }
            b91 b91Var2 = b91VarArr2[i2];
            b91Var2.a = i2;
            boolean z5 = b91Var2.b;
            if (z5) {
                j3 += b91Var2.c;
            }
            if (b91Var2.c <= 0 || !z5) {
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
                ioVar.f(true, 0.0f);
                ioVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            jpVar2.t(jpVar4.i, false, z4);
            jpVar4.t("0", z, z4);
            jpVar2.t("0", z, z4);
            jpVar.t(jpVar3.i, false, z4);
            jpVar3.t("KB", z, z4);
            jpVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < a91VarArr2.length) {
                a91 a91Var3 = a91VarArr2[i3];
                a91Var3.g = 0.0f;
                if (!z) {
                    a91Var3.h.f(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        a91[] a91VarArr3 = a91VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < b91VarArr2.length) {
            b91 b91Var3 = b91VarArr2[i4];
            if (b91Var3 == null || !b91Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = b91Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = a91VarArr3.length;
        int[] iArr = this.b0;
        if (iArr == null || iArr.length != b91VarArr2.length) {
            this.b0 = new int[b91VarArr2.length];
        }
        float[] fArr2 = this.c0;
        if (fArr2 == null || fArr2.length != b91VarArr2.length) {
            this.c0 = new float[b91VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = b91VarArr2.length;
            f = f9;
            fArr = this.c0;
            if (i6 >= length3) {
                break;
            }
            b91 b91Var4 = b91VarArr2[i6];
            int i7 = i6;
            if (b91Var4 != null) {
                a91VarArr = a91VarArr3;
                if (b91Var4.b) {
                    f5 = b91Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    a91VarArr3 = a91VarArr;
                }
            } else {
                a91VarArr = a91VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            a91VarArr3 = a91VarArr;
        }
        a91[] a91VarArr4 = a91VarArr3;
        cn.e3(fArr, this.b0);
        if (!this.d) {
            Arrays.sort(b91VarArr2, new wa((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > b91VarArr2.length) {
                    break;
                }
                b91 b91Var5 = b91VarArr2[i8];
                if (b91Var5.a == b91VarArr2.length - 1) {
                    b91 b91Var6 = b91VarArr2[0];
                    b91VarArr2[0] = b91Var5;
                    b91VarArr2[i8] = b91Var6;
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
        while (i9 < b91VarArr2.length) {
            b91 b91Var7 = b91VarArr2[i9];
            int i11 = b91Var7.a;
            int i12 = i9;
            float f12 = !b91Var7.b ? 0.0f : b91Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.b0[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            a91 a91Var4 = a91VarArr4[i11];
            jp jpVar5 = jpVar;
            jp jpVar6 = jpVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            a91Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.b0[i11] < 100) {
                    f3 = f8;
                    a91Var4.i = f3;
                    a91Var4.l = f8;
                    if (z) {
                        io ioVar3 = a91Var4.h;
                        z3 = true;
                        ioVar3.f(true, f14);
                        a91 a91Var5 = a91VarArr4[i11];
                        a91Var5.j.f(true, a91Var5.i);
                        a91 a91Var6 = a91VarArr4[i11];
                        a91Var6.m.f(true, a91Var6.l);
                    } else {
                        z3 = true;
                    }
                    a91Var = a91VarArr4[i11];
                    if (a91Var.g > 0.0f) {
                        a91Var.k.t(spannableStringBuilder, z, z3);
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
                        a91 a91Var7 = a91VarArr4[i11];
                        a91Var7.c = (f15 + f16) / 2.0f;
                        a91Var7.d = Math.abs(f16 - f15) / 2.0f;
                        a91 a91Var8 = a91VarArr4[i11];
                        a91Var8.g = 0.0f;
                        if (!z) {
                            a91Var8.e.f(true, a91Var8.c);
                            a91 a91Var9 = a91VarArr4[i11];
                            a91Var9.f.f(true, a91Var9.d);
                            a91 a91Var10 = a91VarArr4[i11];
                            a91Var10.h.f(true, a91Var10.g);
                        }
                    } else {
                        a91 a91Var11 = a91VarArr4[i11];
                        a91Var11.c = (f15 + f16) / 2.0f;
                        a91Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            a91 a91Var12 = a91VarArr4[i11];
                            a91Var12.e.f(true, a91Var12.c);
                            a91 a91Var13 = a91VarArr4[i11];
                            a91Var13.f.f(true, a91Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    b91VarArr2 = b91VarArr;
                    jpVar2 = jpVar6;
                    jpVar = jpVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            a91Var4.i = f3;
            a91Var4.l = f8;
            if (z) {
            }
            a91Var = a91VarArr4[i11];
            if (a91Var.g > 0.0f) {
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
            b91VarArr2 = b91VarArr;
            jpVar2 = jpVar6;
            jpVar = jpVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        jp jpVar7 = jpVar;
        jp jpVar8 = jpVar2;
        String[] split = cn.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        jpVar4.t(str, z, true);
        jpVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (ioVar2.c > 0.0f) {
            jpVar8.t(jpVar4.i, z, true);
            jpVar7.t(jpVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            ioVar2.f(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            a91[] a91VarArr = this.w;
            if (i >= a91VarArr.length) {
                return;
            }
            a91 a91Var = a91VarArr[i];
            if (a91Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    a91Var.b = r0c.d(iArr[i], cn.M(16.0f), cn.M(16.0f), -1);
                } else {
                    a91Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            a91[] a91VarArr = this.w;
            if (i >= a91VarArr.length) {
                return;
            }
            Bitmap bitmap = a91VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                a91VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(b());
        int M2 = cn.M(172.0f);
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
        seb sebVar = this.U;
        if (sebVar != null) {
            sebVar.a.set(0.0f, 0.0f, cn.M(140.0f), cn.M(140.0f));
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
            a91[] a91VarArr = this.w;
            if (i2 >= a91VarArr.length) {
                this.a0 = i;
                invalidate();
                return;
            }
            if (i == i2 && a91VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            a91VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.H.setColor(l8c.v0(null, l8c.c6, false));
            try {
                jp jpVar = this.Q;
                if (jpVar != null) {
                    jpVar.u(l8c.v0(null, l8c.A6, false));
                }
                jp jpVar2 = this.R;
                if (jpVar2 != null) {
                    jpVar2.u(l8c.v0(null, l8c.s6, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
