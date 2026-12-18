// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uzc extends View {
    public float H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public final szc M;
    public final szc N;
    public float[] O;
    private final Path P;
    public final Paint a;
    public final Paint b;
    public final TextPaint c;
    private final Path d;
    public final ArrayList e;
    public tzc f;
    public float h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public long y;

    /* JADX WARN: Type inference failed for: r0v5, types: [szc] */
    /* JADX WARN: Type inference failed for: r0v6, types: [szc] */
    public uzc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.d = new Path();
        this.e = new ArrayList();
        this.h = 1.0f;
        this.n = 1.0f;
        this.J = Float.NaN;
        final byte b = 0;
        this.M = new Runnable(this) { // from class: szc
            public final /* synthetic */ uzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                uzc uzcVar = this.b;
                switch (b2) {
                    case 0:
                        uzcVar.setShown(false);
                        break;
                    default:
                        uzcVar.x = false;
                        uzcVar.invalidate();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.N = new Runnable(this) { // from class: szc
            public final /* synthetic */ uzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                uzc uzcVar = this.b;
                switch (b22) {
                    case 0:
                        uzcVar.setShown(false);
                        break;
                    default:
                        uzcVar.x = false;
                        uzcVar.invalidate();
                        break;
                }
            }
        };
        this.P = new Path();
        textPaint.setTypeface(Typeface.create("sans-serif", 0));
        textPaint.setTextAlign(Paint.Align.CENTER);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1795162112);
    }

    public static String c(float f) {
        if (Math.abs(f - Math.round(f)) >= 0.05f) {
            return String.format(Locale.US, "%.1f×", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return fr1.o(Math.round(f), "×");
    }

    public static float e(float f) {
        return (float) (Math.log(f) / 0.6931471805599453d);
    }

    public static String f(float f) {
        if (Math.abs(f - Math.round(f)) < 0.05f) {
            return String.valueOf(Math.round(f));
        }
        Locale locale = Locale.US;
        return le9.l(Math.round(f * 10.0f) % 10, ".");
    }

    public final float a(float f) {
        float[] fArr = this.O;
        if (fArr == null) {
            return 1.0f;
        }
        int length = fArr.length;
        float f2 = ((float) ((((f / 6.283185307179586d) % 1.0d) + 1.0d) % 1.0d)) * length;
        int i = (int) f2;
        int i2 = i % length;
        int i3 = (i2 + 1) % length;
        float f3 = f2 - i;
        float f4 = fArr[i2];
        return nk4.z(fArr[i3], f4, f3, f4);
    }

    public final float b(float f, float f2, float f3) {
        if (this.O == null) {
            return 1.0f;
        }
        float max = f2 / Math.max(1.0f, f3);
        return Math.min(a(f), Math.min(a(f - max), a(f + max)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r3 != 3) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent) {
        int i = 0;
        if (this.h > 1.01f) {
            float M = cm.M(1.0f);
            int actionMasked = motionEvent.getActionMasked();
            szc szcVar = this.N;
            boolean z = true;
            if (actionMasked == 0) {
                removeCallbacks(szcVar);
                this.K = true;
                this.L = false;
                this.H = motionEvent.getX();
                motionEvent.getY();
                this.I = this.n;
                SystemClock.uptimeMillis();
                return true;
            }
            szc szcVar2 = this.M;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.K) {
                        if (!this.L && Math.abs(motionEvent.getX() - this.H) > M * 10.0f) {
                            this.L = true;
                            if (!this.w) {
                                setShown(true);
                            }
                            this.x = true;
                            invalidate();
                        }
                        if (this.L) {
                            float pow = (float) Math.pow(2.0d, Math.max(0.0f, Math.min(e(this.h), e(this.I) - ((motionEvent.getX() - this.H) / (M * 30.0f)))));
                            float floor = (float) Math.floor(e(pow) * 10.0f);
                            if (floor != this.J) {
                                this.J = floor;
                                try {
                                    performHapticFeedback(floor % 10.0f != 0.0f ? 4 : 3);
                                } catch (Exception unused) {
                                }
                            }
                            this.n = pow;
                            tzc tzcVar = this.f;
                            if (tzcVar != null) {
                                ((c26) tzcVar).a(pow);
                            }
                            removeCallbacks(szcVar2);
                            invalidate();
                            return true;
                        }
                        return true;
                    }
                }
            }
            if (this.K) {
                this.K = false;
                boolean z2 = this.L;
                ArrayList arrayList = this.e;
                if (z2) {
                    int size = arrayList.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        float floatValue = ((Float) obj).floatValue();
                        if (Math.abs(e(floatValue) - e(this.n)) < 0.075f) {
                            this.n = floatValue;
                            tzc tzcVar2 = this.f;
                            if (tzcVar2 != null) {
                                ((c26) tzcVar2).a(floatValue);
                            }
                        }
                    }
                    removeCallbacks(szcVar);
                    postDelayed(szcVar, 1000L);
                    postDelayed(szcVar2, 5000L);
                    return true;
                }
                if (motionEvent.getActionMasked() == 1) {
                    if (!this.w) {
                        setShown(true);
                        return true;
                    }
                    float width = getWidth();
                    float min = Math.min(width, getHeight()) / 2.0f;
                    float f = 20.0f * M;
                    float f2 = min - f;
                    int size2 = arrayList.size();
                    Float f3 = null;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        Float f4 = (Float) obj2;
                        boolean z3 = z;
                        float f5 = width;
                        float e = (float) (1.5707963267948966d - ((((e(f4.floatValue()) - e(this.n)) * 34.0f) * M) / f2));
                        float b = (b(e, 19.0f * M, f2) * min) - f;
                        double d = e;
                        szc szcVar3 = szcVar2;
                        if (Math.hypot(motionEvent.getX() - ((((float) Math.cos(d)) * b) + (f5 / 2.0f)), motionEvent.getY() - ((((float) Math.sin(d)) * b) + (r4 / 2.0f))) < 24.0f * M) {
                            f3 = f4;
                        }
                        szcVar2 = szcVar3;
                        z = z3;
                        width = f5;
                    }
                    boolean z4 = z;
                    szc szcVar4 = szcVar2;
                    if (f3 == null) {
                        setShown(false);
                        return z4;
                    }
                    this.n = f3.floatValue();
                    tzc tzcVar3 = this.f;
                    if (tzcVar3 != null) {
                        ((c26) tzcVar3).a(f3.floatValue());
                    }
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused2) {
                    }
                    removeCallbacks(szcVar4);
                    postDelayed(szcVar4, 5000L);
                    invalidate();
                    return z4;
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.y == 0 ? 0.016666668f : Math.min(0.033f, (uptimeMillis - r4) / 1000.0f);
        this.y = uptimeMillis;
        float f6 = this.w ? 1.0f : 0.0f;
        float f7 = this.x ? 1.0f : 0.0f;
        float f8 = this.r;
        this.r = (Math.min(1.0f, min * 14.0f) * (f6 - f8)) + f8;
        float f9 = this.s;
        this.s = (Math.min(1.0f, min * 16.0f) * (f7 - f9)) + f9;
        boolean z = Math.abs(this.r - f6) > 0.004f || Math.abs(this.s - f7) > 0.004f;
        if (!z) {
            this.r = f6;
            this.s = f7;
        }
        if (this.r <= 0.004f || this.h <= 1.01f) {
            if (z) {
                invalidate();
                return;
            }
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float min2 = Math.min(width, height) / 2.0f;
        float f10 = width / 2.0f;
        float f11 = height / 2.0f;
        float M = cm.M(1.0f);
        float e = e(this.n);
        float f12 = 20.0f * M;
        float f13 = min2 - f12;
        float f14 = (1.0f - this.s) * this.r;
        TextPaint textPaint = this.c;
        if (f14 > 0.01f) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                float floatValue = ((Float) arrayList.get(i)).floatValue();
                float e2 = (e(floatValue) - e) * 34.0f * M;
                float f15 = (float) (1.5707963267948966d - (e2 / f13));
                float f16 = 19.0f * M;
                float b = (b(f15, f16, f13) * min2) - f12;
                float f17 = f12;
                float f18 = f13;
                double d = f15;
                float cos = (((float) Math.cos(d)) * b) + f10;
                float sin = (((float) Math.sin(d)) * b) + f11;
                float max = Math.max(0.0f, 1.0f - (Math.abs(e2) / (0.9f * f18)));
                if (max <= 0.0f) {
                    f4 = f10;
                    f5 = f14;
                } else {
                    float f19 = Float.MAX_VALUE;
                    f4 = f10;
                    f5 = f14;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < arrayList.size()) {
                        int i4 = i2;
                        float abs = Math.abs(e(((Float) arrayList.get(i2)).floatValue()) - e(this.n));
                        if (abs < f19) {
                            f19 = abs;
                            i3 = i4;
                        }
                        i2 = i4 + 1;
                    }
                    boolean z2 = i == i3 && Math.abs(e2) < 17.0f * M;
                    canvas2.save();
                    canvas2.rotate((float) Math.toDegrees(1.5707963267948966d - d), cos, sin);
                    float f20 = (0.15f * max) + 0.85f;
                    canvas2.scale(f20, f20, cos, sin);
                    if (z2) {
                        Paint paint2 = this.b;
                        paint2.setAlpha((int) (f5 * 107.0f));
                        canvas2.drawCircle(cos, sin, f16, paint2);
                        textPaint.setTextSize(M * 16.0f);
                        textPaint.setColor(-9390);
                        textPaint.setAlpha((int) (f5 * 255.0f * max));
                        canvas2.drawText(c(this.n), cos, (5.5f * M) + sin, textPaint);
                    } else {
                        textPaint.setTextSize(15.0f * M);
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (f5 * 230.0f * max));
                        textPaint.setShadowLayer(3.0f * M, 0.0f, M, 1711276032);
                        canvas2.drawText(f(floatValue), cos, (M * 5.0f) + sin, textPaint);
                        textPaint.clearShadowLayer();
                    }
                    canvas2.restore();
                }
                i++;
                f12 = f17;
                f13 = f18;
                f10 = f4;
                f14 = f5;
            }
        }
        float f21 = f10;
        float f22 = this.s;
        if (f22 > 0.01f) {
            float f23 = 5.0f * M;
            float f24 = min2 - f23;
            float f25 = f22 * this.r;
            float e3 = e(this.h);
            int i5 = 0;
            while (true) {
                int round = Math.round(e3 * 10.0f);
                paint = this.a;
                if (i5 > round) {
                    break;
                }
                float f26 = i5 / 10.0f;
                float h = nk4.h(f26, e, 30.0f, M);
                float f27 = min2;
                float f28 = (float) (1.5707963267948966d - (h / f24));
                float max2 = Math.max(0.0f, 1.0f - (Math.abs(h) / (f24 * 1.1f)));
                if (max2 <= 0.0f) {
                    f = M;
                    f2 = e;
                    f3 = f21;
                } else {
                    boolean z3 = i5 % 10 == 0;
                    float f29 = (z3 ? 12 : 7) * M * max2;
                    paint.setStrokeWidth((z3 ? 1.6f : 1.1f) * M);
                    paint.setColor(-1);
                    paint.setAlpha((int) ((z3 ? v18.d4 : v18.z2) * f25 * max2));
                    double d2 = f28;
                    float cos2 = (float) Math.cos(d2);
                    float sin2 = (float) Math.sin(d2);
                    float a = (a(f28) * f27) - f23;
                    float f30 = (cos2 * a) + f21;
                    float f31 = (sin2 * a) + f11;
                    float f32 = a - f29;
                    float f33 = (cos2 * f32) + f21;
                    float f34 = (f32 * sin2) + f11;
                    f = M;
                    f2 = e;
                    f3 = f21;
                    canvas2 = canvas;
                    canvas2.drawLine(f30, f31, f33, f34, paint);
                    if (z3 && Math.abs(h) > f * 30.0f) {
                        textPaint.setTextSize(f * 11.0f);
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (220.0f * f25 * max2));
                        float b2 = ((b(f28, 8.0f * f, f24) * f27) - f23) - (24.0f * f);
                        canvas2.drawText(f((float) Math.pow(2.0d, f26)), (cos2 * b2) + f3, (4.0f * f) + (sin2 * b2) + f11, textPaint);
                    }
                }
                i5++;
                f21 = f3;
                min2 = f27;
                M = f;
                e = f2;
            }
            float f35 = M;
            float f36 = min2;
            float f37 = f21;
            this.d.rewind();
            float b3 = ((b(1.5707964f, f35 * 12.0f, f24) * f36) + f11) - f23;
            float f38 = (f35 * 2.0f) + b3;
            this.d.moveTo(f37 - f23, f38);
            this.d.lineTo(f37 + f23, f38);
            this.d.lineTo(f37, b3 - f23);
            this.d.close();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-9390);
            int i6 = (int) (f25 * 255.0f);
            paint.setAlpha(i6);
            canvas2.drawPath(this.d, paint);
            paint.setStyle(Paint.Style.STROKE);
            textPaint.setTextSize(f35 * 14.0f);
            textPaint.setColor(-9390);
            textPaint.setAlpha(i6);
            canvas2.drawText(c(this.n), f37, b3 - (22.0f * f35), textPaint);
        }
        if (z) {
            invalidate();
        }
    }

    public void setListener(tzc tzcVar) {
        this.f = tzcVar;
    }

    public void setMaxRatio(float f) {
        this.h = Math.max(1.0f, f);
        ArrayList arrayList = this.e;
        arrayList.clear();
        for (float f2 = 1.0f; f2 <= this.h + 0.01f; f2 *= 2.0f) {
            arrayList.add(Float.valueOf(f2));
        }
        invalidate();
    }

    public void setRatio(float f) {
        this.n = f;
        invalidate();
    }

    public void setShape(float[] fArr) {
        this.O = fArr;
        invalidate();
    }

    public void setShown(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (!z) {
            this.x = false;
        }
        szc szcVar = this.M;
        removeCallbacks(szcVar);
        if (z) {
            postDelayed(szcVar, 5000L);
        }
        this.y = 0L;
        invalidate();
    }
}
