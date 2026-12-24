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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h0b extends View {
    public final String E;
    public final pl0 F;
    public final pl0 G;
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

    public h0b(int i, k0c k0cVar, Activity activity) {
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
        this.E = wi6.M0(2131744779, null).concat(" · ");
        this.F = new pl0(12, -1);
        this.G = new pl0(11, -1);
        int u0 = p0c.u0(i, k0cVar);
        this.r = u0;
        this.s = bm.B(p0c.u0(p0c.X5, k0cVar)) >= 0.5f;
        p0c.u0(p0c.d5, k0cVar);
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
        return xr1.j((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        return z ? fp2.f(0.18f, i, -16777216) : fp2.f(0.22f, i, -1);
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
            float d = j47.d(f36, bm.M(34.0f), 1.0f, 0.0f);
            float z2 = m0c.z(d, 0.5f, 0.5f, (a(f34 - f2) * bm.M(24.0f)) + bm.M(5.0f));
            int z3 = (int) m0c.z(d, 0.8f, 0.2f, 255.0f);
            Paint paint = this.b;
            paint.setAlpha(z3);
            if (d > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f36 / bm.M(30.0f))));
                float B = m0c.B(max, 2.0f, 3.0f, max * max);
                if (B < 0.01f) {
                    float f37 = z2 / 2.0f;
                    f28 = M7;
                    canvas.drawLine(f34, f32 - f37, f34, f32 + f37, paint);
                    f27 = f34;
                    f26 = uptimeMillis;
                } else {
                    f27 = f34;
                    f28 = M7;
                    float max2 = Math.max(bm.M(8.0f), f - f27);
                    this.f.rewind();
                    int i4 = 0;
                    while (i4 <= 8) {
                        float f38 = ((i4 / 8.0f) - f35) * z2;
                        float f39 = f35;
                        float f40 = uptimeMillis;
                        double d2 = f38 / max2;
                        float cos = f - (((float) Math.cos(d2)) * max2);
                        int i5 = i4;
                        float sin = (((float) Math.sin(d2)) * max2) + f32;
                        float z4 = ho4.z(cos, f27, B, f27);
                        float f41 = (((sin - f32) - f38) * B) + f32 + f38;
                        Path path = this.f;
                        if (i5 == 0) {
                            path.moveTo(z4, f41);
                        } else {
                            path.lineTo(z4, f41);
                        }
                        i4 = i5 + 1;
                        f35 = f39;
                        uptimeMillis = f40;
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
                float f42 = 1.0f - (d / 0.35f);
                float f43 = 2.0f;
                float B2 = m0c.B(f42, 2.0f, 3.0f, f42 * f42);
                float alpha = paint.getAlpha();
                float max3 = Math.max(bm.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (B2 * 0.5f)));
                int i6 = 0;
                while (i6 < 5) {
                    float f44 = ((i6 / 4.0f) * f43) - 1.0f;
                    int i7 = i6;
                    float f45 = z2;
                    float y = o40.y((float) Math.sin((r10 * 2.1f) + (0.37f * r22)), bm.M(1.5f), B2, (((Math.abs(f44) * bm.M(6.0f)) + bm.M(10.0f)) * Math.signum(f44) * B2) + ho4.A(f44, z2, 2.0f, f32));
                    float abs = (((Math.abs(f44) * 0.4f) + 0.6f) * bm.M(4.0f) * B2) + f27;
                    paint.setAlpha((int) ((f44 == 0.0f ? 1.0f - B2 : 1.0f - (B2 * 0.6f)) * alpha));
                    canvas.drawCircle(abs, y, max3, paint);
                    i6 = i7 + 1;
                    z2 = f45;
                    f43 = 2.0f;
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
        float f46 = uptimeMillis;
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
        for (float M8 = (f3 + bm.M(4.0f)) - (measureText - ((bm.M(55.0f) * f46) % measureText)); M8 < f29; M8 += measureText) {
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
        float f47 = f6;
        canvas2.drawRect(0.0f, 0.0f, f29, f4, paint4);
        canvas2.restoreToCount(i);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.H;
        long min = j == 0 ? 16L : Math.min(64L, uptimeMillis2 - j);
        this.H = uptimeMillis2;
        pl0 pl0Var = this.F;
        float f48 = pl0Var.a;
        Paint paint5 = pl0Var.d;
        int i8 = this.r;
        boolean z5 = this.s;
        pl0 pl0Var2 = this.G;
        if (f48 == 0.0f) {
            pl0Var2.a = bm.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            pl0Var2.b = (bm.M(12.0f) * 0.6f) + bm.M(1.0f) + f5;
            pl0Var.a = bm.M(7.0f) + f5;
            pl0Var.b = (bm.M(12.0f) * 0.6f) + bm.M(7.0f) + f5;
            pl0Var2.b();
            pl0Var.b();
            paint5.setColor(fp2.p(i8, z5 ? 20 : 48));
            pl0Var2.d.setColor(fp2.p(i8, z5 ? 32 : 72));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        pl0Var.d(true, a);
        pl0Var2.d(false, a);
        pl0Var.f(min);
        pl0Var2.f(min);
        float f49 = 0.5f;
        pl0Var.e(pl0Var.t, 0.5f);
        pl0Var2.e(pl0Var2.t, 0.5f);
        canvas2.save();
        float f50 = (pl0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f50, f50, f, f47);
        pl0Var.a(f, f47, canvas2, paint5);
        canvas2.restore();
        canvas2.save();
        float f51 = (pl0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f51, f51, f, f47);
        pl0Var2.a(f, f47, canvas2, pl0Var2.d);
        canvas2.restore();
        int i9 = 0;
        while (i9 < 96) {
            double d3 = i9;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d3) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d3 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f52 = (((abs3 * 7.0f) + f46) / ((1.6f * abs2) + 2.4f)) % f11;
            float f53 = abs3 > f49 ? f11 : -1.0f;
            float f54 = f49;
            if (f52 < 0.55f) {
                float f55 = f52 / 0.55f;
                f14 = 0.55f;
                float f56 = f55 * f55;
                f15 = 0.45f;
                z = z5;
                float j2 = xr1.j(abs2, 0.4f, f12, ((1.25f * f56) + 0.15f) * f53 * 3.1415927f, 3.1415927f);
                float z6 = ho4.z(f11, f56, (bm.M(18.0f) * abs2) + bm.M(34.0f), bm.M(4.0f) + f5);
                float f57 = f5;
                double d4 = j2;
                float cos2 = (((float) Math.cos(d4)) * z6) + f;
                float sin2 = f47 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d4)) * z6));
                float M9 = (M5 - bm.M(f8)) - (bm.M(10.0f) * abs2);
                float j3 = xr1.j(bm.M(12.0f), abs3, bm.M(f8), f53, f47);
                float min2 = Math.min(1.0f, f55 / 0.35f);
                float f58 = f8;
                f16 = f57;
                f13 = abs3;
                float B3 = m0c.B(min2, f58, 3.0f, min2 * min2);
                float z7 = ho4.z(cos2, M9, B3, M9);
                M2 = ho4.z(sin2, j3, B3, j3);
                M = z7;
                f17 = f58;
                i2 = i9;
            } else {
                f13 = abs3;
                f14 = 0.55f;
                z = z5;
                float f59 = f8;
                f15 = 0.45f;
                f16 = f5;
                float f60 = (f52 - 0.55f) / 0.45f;
                float f61 = f11 - f60;
                float f62 = f11 - (f61 * f61);
                float M10 = (bm.M(16.0f) * f62) + f16 + bm.M(3.0f);
                double d5 = (f11 - f62) * f53 * 0.55f * 3.1415927f;
                f17 = f59;
                i2 = i9;
                float cos3 = (((float) Math.cos(d5)) * M10) + f;
                float i10 = xr1.i((float) Math.sin(d5), M10, 0.7f, f47);
                float f63 = f60 * f60;
                M = cos3 + ((((bm.M(26.0f) * abs2) + (f10 + bm.M(8.0f))) - cos3) * f63);
                M2 = (((((f13 - f54) * bm.M(4.0f)) + (f9 - bm.M(6.0f))) - i10) * f63) + i10;
            }
            float sin3 = (float) Math.sin(f52 * 3.141592653589793d);
            if (f52 < 0.55f) {
                f18 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f18 = 1.0f - (((f52 - f14) / f15) * f54);
            }
            float f64 = sin3 * f18;
            int f65 = z ? fp2.f(f13 * 0.15f, i8, -16777216) : fp2.f((f13 * 0.25f) + 0.12f, i8, -1);
            Paint paint6 = this.d;
            paint6.setColor(f65);
            boolean z8 = abs2 > 0.87f;
            if (z8) {
                h = bm.O(1.1f);
                f19 = 0.6f;
            } else {
                f19 = 0.6f;
                h = xr1.h(0.6f, abs2, bm.O(f54));
            }
            if (z8) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f46 * 6.0f) + i2)) * 0.4f) + f19;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f64 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * h, paint6);
                }
                paint6.setAlpha((int) (f64 * 255.0f * sin4));
                f21 = 0.6f;
                paint6.setStrokeWidth(bm.O(0.6f));
                float f66 = h * 3.0f * sin4;
                float f67 = f17;
                f24 = h;
                f25 = abs2;
                f22 = f67;
                canvas2.drawLine(M - f66, M2, M + f66, M2, paint6);
                float f68 = M;
                f20 = M;
                f23 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f20, M2 - f66, f68, M2 + f66, paint6);
            } else {
                f20 = M;
                f21 = f19;
                i3 = i2;
                f22 = f17;
                f23 = M2;
                f24 = h;
                f25 = abs2;
            }
            paint6.setAlpha((int) m0c.z(f25, f14, f15, f64 * 255.0f));
            canvas2.drawCircle(f20, f23, f24, paint6);
            i9 = i3 + 1;
            z5 = z;
            f5 = f16;
            f12 = f21;
            f49 = f54;
            f8 = f22;
        }
        canvas2.drawCircle(f, f47, f5, this.a);
        float M11 = bm.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f47 - M11), (int) (f + M11), (int) (f47 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}
