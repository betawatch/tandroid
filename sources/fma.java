// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fma {
    public final hm6 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int g;
    public final boolean h;
    public final short i;
    public Bitmap j;
    public long k;
    public int n;
    public final Paint e = new Paint();
    public final int f = eve.u8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public fma(int i) {
        this.h = i;
        short s = i == 0 ? (short) 100 : (short) 300;
        this.i = s;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(pm.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(pm.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new hm6(s, (byte) 3);
            this.b = v4.b(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new ema(this));
        }
    }

    public static Bitmap a(boolean z) {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(pm.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        Bitmap createBitmap = Bitmap.createBitmap(z ? pm.M(20.0f) : pm.M(10.0f), pm.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = pm.O(2.0f) * 2.0f;
        float f = (-pm.O(0.57f)) * 2.0f;
        float O2 = pm.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M = pm.M(5.0f);
        float M2 = pm.M(5.0f);
        float f3 = -1.5707964f;
        int i = 0;
        while (i < 6) {
            double d = f3;
            float f4 = f2;
            float f5 = f3;
            float cos = ((float) Math.cos(d)) * O;
            Bitmap bitmap = createBitmap;
            float sin = ((float) Math.sin(d)) * O;
            float f6 = cos * 0.66f;
            float f7 = 0.66f * sin;
            canvas.drawLine(M, M2, cos + M, sin + M2, paint);
            float f8 = M;
            float f9 = M2;
            double d2 = (float) (d - 1.5707963267948966d);
            double d3 = f;
            double d4 = O2;
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) qm8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) qm8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
            f3 = f5 + 1.0471976f;
            i++;
            M2 = f9;
            f2 = f4;
            createBitmap = bitmap;
            M = f8;
        }
        Bitmap bitmap2 = createBitmap;
        float f12 = f2;
        if (z) {
            Paint paint2 = new Paint(1);
            paint2.setStrokeWidth(pm.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(pm.M(15.0f), pm.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        short s;
        ema emaVar;
        float f;
        float f2;
        if (view == null || canvas == null || !a3i.e(32)) {
            return;
        }
        c();
        short s2 = this.i;
        hm6 hm6Var = this.a;
        int i = 0;
        ArrayList arrayList = this.l;
        if (hm6Var != null) {
            int min = Math.min((int) s2, arrayList.size());
            int M = pm.M(10.0f);
            for (int i2 = 0; i2 < min; i2++) {
                ema emaVar2 = (ema) arrayList.get(i2);
                float f3 = emaVar2.a;
                float f4 = emaVar2.b;
                if (emaVar2.j == 0) {
                    f = M / 2.0f;
                    f2 = M;
                } else {
                    f = (M / 2.0f) * emaVar2.i;
                    f2 = 0.0f;
                }
                hm6Var.F(i2, im2.p(this.n, (int) (emaVar2.f * 255.0f)));
                hm6.c(f3 - f, f4 - f, f3 + f, f + f4, i2, (float[]) hm6Var.c);
                float f5 = M;
                hm6.c(f2, 0.0f, f2 + f5, f5, i2, (float[]) hm6Var.d);
            }
            v4.c(canvas, hm6Var, min, this.b);
        } else {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ema emaVar3 = (ema) arrayList.get(i3);
                int i4 = emaVar3.j;
                fma fmaVar = emaVar3.k;
                if (i4 != 0) {
                    Bitmap bitmap = fmaVar.j;
                    Paint paint = fmaVar.e;
                    if (bitmap == null) {
                        fmaVar.j = a(false);
                    }
                    paint.setAlpha((int) (emaVar3.f * 255.0f));
                    canvas.save();
                    float f6 = emaVar3.i;
                    canvas.scale(f6, f6, emaVar3.a, emaVar3.b);
                    canvas.drawBitmap(fmaVar.j, emaVar3.a, emaVar3.b, paint);
                    canvas.restore();
                } else {
                    fmaVar.c.setAlpha((int) (emaVar3.f * 255.0f));
                    canvas.drawPoint(emaVar3.a, emaVar3.b, fmaVar.c);
                }
            }
        }
        boolean z = this.h;
        int i5 = !z ? 1 : 10;
        int size2 = arrayList.size();
        int i6 = 40;
        ArrayList arrayList2 = this.m;
        if (size2 < s2) {
            int i7 = 0;
            while (i7 < i5) {
                if (arrayList.size() < s2) {
                    SecureRandom secureRandom = Utilities.b;
                    if (secureRandom.nextFloat() > 0.7f) {
                        int i8 = pm.m;
                        float nextFloat = secureRandom.nextFloat() * view.getMeasuredWidth();
                        float nextFloat2 = !z ? (secureRandom.nextFloat() * tm6.B(20.0f, view.getMeasuredHeight(), i8)) + i8 : secureRandom.nextFloat() * view.getMeasuredHeight();
                        double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                        s = s2;
                        float cos = (float) Math.cos(nextInt);
                        float sin = (float) Math.sin(nextInt);
                        if (arrayList2.isEmpty()) {
                            emaVar = new ema(this);
                        } else {
                            emaVar = (ema) arrayList2.get(0);
                            arrayList2.remove(0);
                        }
                        emaVar.a = nextFloat;
                        emaVar.b = nextFloat2;
                        emaVar.c = cos;
                        emaVar.d = sin;
                        emaVar.f = 0.0f;
                        emaVar.h = 0.0f;
                        emaVar.i = secureRandom.nextFloat() * 1.2f;
                        emaVar.j = secureRandom.nextInt(2);
                        if (z) {
                            emaVar.g = secureRandom.nextInt(2000) + 3000;
                        } else {
                            emaVar.g = secureRandom.nextInt(100) + 2000;
                        }
                        emaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                        arrayList.add(emaVar);
                        i7++;
                        s2 = s;
                    }
                }
                s = s2;
                i7++;
                s2 = s;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long min2 = Math.min(17L, currentTimeMillis - this.k);
        int size3 = arrayList.size();
        while (i < size3) {
            ema emaVar4 = (ema) arrayList.get(i);
            float f7 = emaVar4.h;
            float f8 = emaVar4.g;
            if (f7 >= f8) {
                if (arrayList2.size() < i6) {
                    arrayList2.add(emaVar4);
                }
                arrayList.remove(i);
                i--;
                size3--;
            } else {
                if (z) {
                    if (f7 < 200.0f) {
                        emaVar4.f = pm.G.getInterpolation(f7 / 200.0f);
                    } else {
                        float f9 = f8 - f7;
                        if (f9 < 2000.0f) {
                            emaVar4.f = pm.F.getInterpolation(f9 / 2000.0f);
                        }
                    }
                } else if (f7 < 200.0f) {
                    emaVar4.f = pm.G.getInterpolation(f7 / 200.0f);
                } else {
                    emaVar4.f = 1.0f - pm.F.getInterpolation((f7 - 200.0f) / (f8 - 200.0f));
                }
                float f10 = emaVar4.a;
                float f11 = emaVar4.c;
                float f12 = emaVar4.e;
                float f13 = min2;
                emaVar4.a = tm6.f(f11 * f12, f13, 500.0f, f10);
                emaVar4.b = (((emaVar4.d * f12) * f13) / 500.0f) + emaVar4.b;
                emaVar4.h += f13;
            }
            i++;
            i6 = 40;
        }
        this.k = currentTimeMillis;
        view.invalidate();
    }

    public final void c() {
        int i = this.g;
        if (i == 0) {
            i = eve.v0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
