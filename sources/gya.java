// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gya extends View {
    public final String E;
    public final ql0 F;
    public final ql0 G;
    public long H;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final Paint h;
    public final Drawable n;
    public final int r;
    public final boolean s;
    public LinearGradient w;
    public LinearGradient x;
    public int y;

    public gya(int i, yxb yxbVar, Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        Paint paint4 = new Paint(1);
        this.c = paint4;
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new Path();
        this.h = new Paint(1);
        this.E = hi6.M0(2131744858, null).concat(" · ");
        this.F = new ql0(12, -1);
        this.G = new ql0(11, -1);
        int u0 = cyb.u0(i, yxbVar);
        this.r = u0;
        this.s = bm.B(cyb.u0(cyb.X5, yxbVar)) >= 0.5f;
        cyb.u0(cyb.d5, yxbVar);
        paint.setColor(u0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.O(1.6f));
        paint3.setColor(u0);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(bm.O(3.0f));
        textPaint.setTextSize(bm.M(17.0f));
        Drawable mutate = activity.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
        this.n = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public static float a(float f) {
        return ds1.j((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        return z ? hp2.f(0.18f, i, -16777216) : hp2.f(0.22f, i, -1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z;
        float f15;
        float f16;
        float f17;
        int i2;
        float M;
        float M2;
        float f18;
        float f19;
        float h;
        float f20;
        float f21;
        int i3;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            return;
        }
        float uptimeMillis = (SystemClock.uptimeMillis() % 1000000) / 1000.0f;
        float f29 = width;
        float f30 = f29 / 2.0f;
        float f31 = height;
        float f32 = f31 / 2.0f;
        float M3 = bm.M(36.0f);
        float M4 = uptimeMillis * bm.M(36.3f);
        float M5 = (f30 - M3) - bm.M(6.0f);
        float M6 = f30 + M3 + bm.M(10.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f29, f31, null);
        float M7 = bm.M(6.0f);
        float f33 = (M5 - M7) + (M4 % M7);
        while (true) {
            float f34 = f33;
            f = f30;
            f2 = M4;
            float f35 = 0.5f;
            if (f33 <= (-M7)) {
                break;
            }
            float f36 = M5 - f34;
            float d = d37.d(f36, bm.M(34.0f), 1.0f, 0.0f);
            float f37 = j4c.f(d, 0.5f, 0.5f, (a(f34 - f2) * bm.M(24.0f)) + bm.M(5.0f));
            int f38 = (int) j4c.f(d, 0.8f, 0.2f, 255.0f);
            Paint paint = this.b;
            paint.setAlpha(f38);
            if (d > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f36 / bm.M(30.0f))));
                float z2 = j4c.z(max, 2.0f, 3.0f, max * max);
                if (z2 < 0.01f) {
                    float f39 = f37 / 2.0f;
                    f28 = M7;
                    canvas.drawLine(f34, f32 - f39, f34, f32 + f39, paint);
                    f27 = f34;
                    f26 = uptimeMillis;
                } else {
                    f27 = f34;
                    f28 = M7;
                    float max2 = Math.max(bm.M(8.0f), f - f27);
                    this.f.rewind();
                    int i4 = 0;
                    while (i4 <= 8) {
                        float f40 = ((i4 / 8.0f) - f35) * f37;
                        float f41 = f35;
                        float f42 = uptimeMillis;
                        double d2 = f40 / max2;
                        float cos = f - (((float) Math.cos(d2)) * max2);
                        int i5 = i4;
                        float sin = (((float) Math.sin(d2)) * max2) + f32;
                        float z3 = io4.z(cos, f27, z2, f27);
                        float f43 = (((sin - f32) - f40) * z2) + f32 + f40;
                        Path path = this.f;
                        if (i5 == 0) {
                            path.moveTo(z3, f43);
                        } else {
                            path.lineTo(z3, f43);
                        }
                        i4 = i5 + 1;
                        f35 = f41;
                        uptimeMillis = f42;
                    }
                    f26 = uptimeMillis;
                    Paint paint2 = this.h;
                    paint2.set(paint);
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeCap(Paint.Cap.ROUND);
                    paint2.setStrokeJoin(Paint.Join.ROUND);
                    canvas.drawPath(this.f, paint2);
                }
            } else {
                f26 = uptimeMillis;
                f27 = f34;
                f28 = M7;
                float f44 = 1.0f - (d / 0.35f);
                float f45 = 2.0f;
                float z4 = j4c.z(f44, 2.0f, 3.0f, f44 * f44);
                float alpha = paint.getAlpha();
                float max3 = Math.max(bm.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (z4 * 0.5f)));
                int i6 = 0;
                while (i6 < 5) {
                    float f46 = ((i6 / 4.0f) * f45) - 1.0f;
                    int i7 = i6;
                    float f47 = f37;
                    float y = o40.y((float) Math.sin((r10 * 2.1f) + (0.37f * r22)), bm.M(1.5f), z4, (((Math.abs(f46) * bm.M(6.0f)) + bm.M(10.0f)) * Math.signum(f46) * z4) + io4.A(f46, f37, 2.0f, f32));
                    float abs = (((Math.abs(f46) * 0.4f) + 0.6f) * bm.M(4.0f) * z4) + f27;
                    paint.setAlpha((int) ((f46 == 0.0f ? 1.0f - z4 : 1.0f - (z4 * 0.6f)) * alpha));
                    canvas.drawCircle(abs, y, max3, paint);
                    i6 = i7 + 1;
                    f37 = f47;
                    f45 = 2.0f;
                }
                paint.setAlpha((int) alpha);
            }
            f33 = f27 - f28;
            M7 = f28;
            f30 = f;
            M4 = f2;
            uptimeMillis = f26;
        }
        Canvas canvas2 = canvas;
        float f48 = uptimeMillis;
        LinearGradient linearGradient = this.x;
        Paint paint3 = this.e;
        if (linearGradient == null || this.y != width) {
            LinearGradient linearGradient2 = new LinearGradient(M6, 0.0f, M6 + 1.0f, 0.0f, b(), b(), Shader.TileMode.CLAMP);
            f3 = M6;
            this.x = linearGradient2;
            paint3.setShader(linearGradient2);
        } else {
            f3 = M6;
        }
        canvas2.save();
        canvas2.clipRect(f3, 0.0f, f29, f31);
        String str = this.E;
        float measureText = paint3.measureText(str);
        float descent = f32 - ((paint3.descent() + paint3.ascent()) / 2.0f);
        for (float M8 = (f3 + bm.M(4.0f)) - (measureText - ((bm.M(55.0f) * f48) % measureText)); M8 < f29; M8 += measureText) {
            canvas2.drawText(str, M8, descent, paint3);
        }
        canvas2.restore();
        LinearGradient linearGradient3 = this.w;
        Paint paint4 = this.c;
        if (linearGradient3 == null || this.y != width) {
            this.y = width;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            f4 = f31;
            f5 = M3;
            i = saveLayer;
            f6 = f32;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
            LinearGradient linearGradient4 = new LinearGradient(0.0f, 0.0f, f29, 0.0f, new int[]{0, -16777216, -16777216, 0}, new float[]{0.0f, 0.22f, 0.78f, 1.0f}, tileMode);
            this.w = linearGradient4;
            paint4.setShader(linearGradient4);
            f10 = f3;
            LinearGradient linearGradient5 = new LinearGradient(f10, 0.0f, f3 + 1.0f, 0.0f, b(), b(), tileMode);
            this.x = linearGradient5;
            paint3.setShader(linearGradient5);
        } else {
            f10 = f3;
            f6 = f32;
            i = saveLayer;
            f4 = f31;
            f5 = M3;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
        }
        float f49 = f6;
        canvas2.drawRect(0.0f, 0.0f, f29, f4, paint4);
        canvas2.restoreToCount(i);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.H;
        long min = j == 0 ? 16L : Math.min(64L, uptimeMillis2 - j);
        this.H = uptimeMillis2;
        ql0 ql0Var = this.F;
        float f50 = ql0Var.a;
        Paint paint5 = ql0Var.d;
        int i8 = this.r;
        boolean z5 = this.s;
        ql0 ql0Var2 = this.G;
        if (f50 == 0.0f) {
            ql0Var2.a = bm.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            ql0Var2.b = (bm.M(12.0f) * 0.6f) + bm.M(1.0f) + f5;
            ql0Var.a = bm.M(7.0f) + f5;
            ql0Var.b = (bm.M(12.0f) * 0.6f) + bm.M(7.0f) + f5;
            ql0Var2.b();
            ql0Var.b();
            paint5.setColor(hp2.o(i8, z5 ? 20 : 48));
            ql0Var2.d.setColor(hp2.o(i8, z5 ? 32 : 72));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        ql0Var.d(true, a);
        ql0Var2.d(false, a);
        ql0Var.f(min);
        ql0Var2.f(min);
        float f51 = 0.5f;
        ql0Var.e(ql0Var.t, 0.5f);
        ql0Var2.e(ql0Var2.t, 0.5f);
        canvas2.save();
        float f52 = (ql0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f52, f52, f, f49);
        ql0Var.a(f, f49, canvas2, paint5);
        canvas2.restore();
        canvas2.save();
        float f53 = (ql0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f53, f53, f, f49);
        ql0Var2.a(f, f49, canvas2, ql0Var2.d);
        canvas2.restore();
        int i9 = 0;
        while (i9 < 96) {
            double d3 = i9;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d3) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d3 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f54 = (((abs3 * 7.0f) + f48) / ((1.6f * abs2) + 2.4f)) % f11;
            float f55 = abs3 > f51 ? f11 : -1.0f;
            float f56 = f51;
            if (f54 < 0.55f) {
                float f57 = f54 / 0.55f;
                f14 = 0.55f;
                float f58 = f57 * f57;
                f15 = 0.45f;
                z = z5;
                float j2 = ds1.j(abs2, 0.4f, f12, ((1.25f * f58) + 0.15f) * f55 * 3.1415927f, 3.1415927f);
                float z6 = io4.z(f11, f58, (bm.M(18.0f) * abs2) + bm.M(34.0f), bm.M(4.0f) + f5);
                float f59 = f5;
                double d4 = j2;
                float cos2 = (((float) Math.cos(d4)) * z6) + f;
                float sin2 = f49 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d4)) * z6));
                float M9 = (M5 - bm.M(f8)) - (bm.M(10.0f) * abs2);
                float j3 = ds1.j(bm.M(12.0f), abs3, bm.M(f8), f55, f49);
                float min2 = Math.min(1.0f, f57 / 0.35f);
                float f60 = f8;
                f16 = f59;
                f13 = abs3;
                float z7 = j4c.z(min2, f60, 3.0f, min2 * min2);
                float z8 = io4.z(cos2, M9, z7, M9);
                M2 = io4.z(sin2, j3, z7, j3);
                M = z8;
                f17 = f60;
                i2 = i9;
            } else {
                f13 = abs3;
                f14 = 0.55f;
                z = z5;
                float f61 = f8;
                f15 = 0.45f;
                f16 = f5;
                float f62 = (f54 - 0.55f) / 0.45f;
                float f63 = f11 - f62;
                float f64 = f11 - (f63 * f63);
                float M10 = (bm.M(16.0f) * f64) + f16 + bm.M(3.0f);
                double d5 = (f11 - f64) * f55 * 0.55f * 3.1415927f;
                f17 = f61;
                i2 = i9;
                float cos3 = (((float) Math.cos(d5)) * M10) + f;
                float i10 = ds1.i((float) Math.sin(d5), M10, 0.7f, f49);
                float f65 = f62 * f62;
                M = cos3 + ((((bm.M(26.0f) * abs2) + (f10 + bm.M(8.0f))) - cos3) * f65);
                M2 = (((((f13 - f56) * bm.M(4.0f)) + (f9 - bm.M(6.0f))) - i10) * f65) + i10;
            }
            float sin3 = (float) Math.sin(f54 * 3.141592653589793d);
            if (f54 < 0.55f) {
                f18 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f18 = 1.0f - (((f54 - f14) / f15) * f56);
            }
            float f66 = sin3 * f18;
            int f67 = z ? hp2.f(f13 * 0.15f, i8, -16777216) : hp2.f((f13 * 0.25f) + 0.12f, i8, -1);
            Paint paint6 = this.d;
            paint6.setColor(f67);
            boolean z9 = abs2 > 0.87f;
            if (z9) {
                h = bm.O(1.1f);
                f19 = 0.6f;
            } else {
                f19 = 0.6f;
                h = ds1.h(0.6f, abs2, bm.O(f56));
            }
            if (z9) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f48 * 6.0f) + i2)) * 0.4f) + f19;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f66 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * h, paint6);
                }
                paint6.setAlpha((int) (f66 * 255.0f * sin4));
                f21 = 0.6f;
                paint6.setStrokeWidth(bm.O(0.6f));
                float f68 = h * 3.0f * sin4;
                float f69 = f17;
                f24 = h;
                f25 = abs2;
                f22 = f69;
                canvas2.drawLine(M - f68, M2, M + f68, M2, paint6);
                float f70 = M;
                f20 = M;
                f23 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f20, M2 - f68, f70, M2 + f68, paint6);
            } else {
                f20 = M;
                f21 = f19;
                i3 = i2;
                f22 = f17;
                f23 = M2;
                f24 = h;
                f25 = abs2;
            }
            paint6.setAlpha((int) j4c.f(f25, f14, f15, f66 * 255.0f));
            canvas2.drawCircle(f20, f23, f24, paint6);
            i9 = i3 + 1;
            z5 = z;
            f5 = f16;
            f12 = f21;
            f51 = f56;
            f8 = f22;
        }
        canvas2.drawCircle(f, f49, f5, this.a);
        float M11 = bm.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f49 - M11), (int) (f + M11), (int) (f49 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}
