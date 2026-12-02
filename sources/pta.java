// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pta {
    public final b8c a;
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
    public final int f = xtb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public pta(int i) {
        this.h = i;
        short s = i == 0 ? (short) 100 : (short) 300;
        this.i = s;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(ol.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(ol.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new b8c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new ota(this));
        }
    }

    public static Bitmap a(boolean z) {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(ol.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        Bitmap createBitmap = Bitmap.createBitmap(z ? ol.M(20.0f) : ol.M(10.0f), ol.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = ol.O(2.0f) * 2.0f;
        float f = (-ol.O(0.57f)) * 2.0f;
        float O2 = ol.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M = ol.M(5.0f);
        float M2 = ol.M(5.0f);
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
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) op8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) op8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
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
            paint2.setStrokeWidth(ol.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(ol.M(15.0f), ol.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        short s;
        ota otaVar;
        float f;
        float f2;
        if (view == null || canvas == null || !gc6.e(32)) {
            return;
        }
        c();
        short s2 = this.i;
        b8c b8cVar = this.a;
        int i = 0;
        ArrayList arrayList = this.l;
        if (b8cVar != null) {
            int min = Math.min((int) s2, arrayList.size());
            int M = ol.M(10.0f);
            for (int i2 = 0; i2 < min; i2++) {
                ota otaVar2 = (ota) arrayList.get(i2);
                float f3 = otaVar2.a;
                float f4 = otaVar2.b;
                if (otaVar2.j == 0) {
                    f = M / 2.0f;
                    f2 = M;
                } else {
                    f = (M / 2.0f) * otaVar2.i;
                    f2 = 0.0f;
                }
                b8cVar.s(i2, lo2.o(this.n, (int) (otaVar2.f * 255.0f)));
                b8c.d((float[]) b8cVar.c, i2, f3 - f, f4 - f, f3 + f, f4 + f);
                float f5 = M;
                b8c.d((float[]) b8cVar.d, i2, f2, 0.0f, f2 + f5, f5);
            }
            t4.b(canvas, b8cVar, min, this.b);
        } else {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ota otaVar3 = (ota) arrayList.get(i3);
                int i4 = otaVar3.j;
                pta ptaVar = otaVar3.k;
                if (i4 != 0) {
                    Bitmap bitmap = ptaVar.j;
                    Paint paint = ptaVar.e;
                    if (bitmap == null) {
                        ptaVar.j = a(false);
                    }
                    paint.setAlpha((int) (otaVar3.f * 255.0f));
                    canvas.save();
                    float f6 = otaVar3.i;
                    canvas.scale(f6, f6, otaVar3.a, otaVar3.b);
                    canvas.drawBitmap(ptaVar.j, otaVar3.a, otaVar3.b, paint);
                    canvas.restore();
                } else {
                    ptaVar.c.setAlpha((int) (otaVar3.f * 255.0f));
                    canvas.drawPoint(otaVar3.a, otaVar3.b, ptaVar.c);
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
                        int i8 = ol.m;
                        float nextFloat = secureRandom.nextFloat() * view.getMeasuredWidth();
                        float nextFloat2 = !z ? (secureRandom.nextFloat() * ny6.x(20.0f, view.getMeasuredHeight(), i8)) + i8 : secureRandom.nextFloat() * view.getMeasuredHeight();
                        double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                        s = s2;
                        float cos = (float) Math.cos(nextInt);
                        float sin = (float) Math.sin(nextInt);
                        if (arrayList2.isEmpty()) {
                            otaVar = new ota(this);
                        } else {
                            otaVar = (ota) arrayList2.get(0);
                            arrayList2.remove(0);
                        }
                        otaVar.a = nextFloat;
                        otaVar.b = nextFloat2;
                        otaVar.c = cos;
                        otaVar.d = sin;
                        otaVar.f = 0.0f;
                        otaVar.h = 0.0f;
                        otaVar.i = secureRandom.nextFloat() * 1.2f;
                        otaVar.j = secureRandom.nextInt(2);
                        if (z) {
                            otaVar.g = secureRandom.nextInt(2000) + 3000;
                        } else {
                            otaVar.g = secureRandom.nextInt(100) + 2000;
                        }
                        otaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                        arrayList.add(otaVar);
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
            ota otaVar4 = (ota) arrayList.get(i);
            float f7 = otaVar4.h;
            float f8 = otaVar4.g;
            if (f7 >= f8) {
                if (arrayList2.size() < i6) {
                    arrayList2.add(otaVar4);
                }
                arrayList.remove(i);
                i--;
                size3--;
            } else {
                if (z) {
                    if (f7 < 200.0f) {
                        otaVar4.f = ol.G.getInterpolation(f7 / 200.0f);
                    } else {
                        float f9 = f8 - f7;
                        if (f9 < 2000.0f) {
                            otaVar4.f = ol.F.getInterpolation(f9 / 2000.0f);
                        }
                    }
                } else if (f7 < 200.0f) {
                    otaVar4.f = ol.G.getInterpolation(f7 / 200.0f);
                } else {
                    otaVar4.f = 1.0f - ol.F.getInterpolation((f7 - 200.0f) / (f8 - 200.0f));
                }
                float f10 = otaVar4.a;
                float f11 = otaVar4.c;
                float f12 = otaVar4.e;
                float f13 = min2;
                otaVar4.a = ny6.d(f11 * f12, f13, 500.0f, f10);
                otaVar4.b = (((otaVar4.d * f12) * f13) / 500.0f) + otaVar4.b;
                otaVar4.h += f13;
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
            i = xtb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
