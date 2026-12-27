// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Random;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pze {
    public static final int[] f = {-16106272, -16754689, -14779393, -13326081, -10235137, -6559233};
    public final ArrayList a = new ArrayList();
    public final Random b = new Random();
    public final Paint c = new Paint(1);
    private final Path d;
    public long e;

    public pze() {
        Path path = new Path();
        this.d = path;
        path.moveTo(0.0f, -1.0f);
        path.quadTo(0.12f, -0.12f, 1.0f, 0.0f);
        path.quadTo(0.12f, 0.12f, 0.0f, 1.0f);
        path.quadTo(-0.12f, 0.12f, -1.0f, 0.0f);
        path.quadTo(-0.12f, -0.12f, 0.0f, -1.0f);
        path.close();
    }

    public final oze a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            this.e = SystemClock.uptimeMillis();
        }
        oze ozeVar = new oze();
        ozeVar.l = 1.0f;
        ozeVar.a = f2;
        ozeVar.b = f3;
        double d = f4;
        ozeVar.c = ((float) Math.cos(d)) * f5;
        ozeVar.d = ((float) Math.sin(d)) * f5;
        ozeVar.e = f6;
        ozeVar.f = f7;
        ozeVar.g = f8;
        ozeVar.k = f[this.b.nextInt(6)];
        ozeVar.h = e(0.0f, 90.0f);
        ozeVar.i = e(-180.0f, 180.0f);
        arrayList.add(ozeVar);
        return ozeVar;
    }

    public final void b(float f2, float f3) {
        float f4 = an.p;
        for (int i = 0; i < 28; i++) {
            a(f2, f3, e(0.0f, 6.2831855f), e(60.0f, 300.0f) * f4, e(2.5f, 6.0f) * f4, e(0.5f, 0.9f), 3.0f);
        }
    }

    public final void c(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = Math.min(0.033f, (uptimeMillis - this.e) / 1000.0f);
        this.e = uptimeMillis;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            oze ozeVar = (oze) arrayList.get(size);
            float f2 = ozeVar.j + min;
            ozeVar.j = f2;
            if (f2 >= 0.0f) {
                if (f2 >= ozeVar.f) {
                    arrayList.remove(size);
                } else {
                    float exp = (float) Math.exp((-ozeVar.g) * min);
                    float f3 = ozeVar.c * exp;
                    ozeVar.c = f3;
                    float f4 = ozeVar.d * exp;
                    ozeVar.d = f4;
                    ozeVar.a = (f3 * min) + ozeVar.a;
                    ozeVar.b = (f4 * min) + ozeVar.b;
                    ozeVar.h = (ozeVar.i * min) + ozeVar.h;
                    float f5 = ozeVar.j / ozeVar.f;
                    float j = rw2.j(f5, 0.35f, 0.65f, 1.0f, 0.0f);
                    float min2 = (1.0f - ((3.0f - (j * 2.0f)) * (j * j))) * Math.min(1.0f, 8.0f * f5) * ozeVar.l;
                    float B = uwb.B(f5, 0.5f, 1.0f, ozeVar.e);
                    int save = canvas.save();
                    canvas.translate(ozeVar.a, ozeVar.b);
                    canvas.rotate(ozeVar.h);
                    canvas.scale(B, B);
                    int i = ozeVar.k;
                    Paint paint = this.c;
                    paint.setColor(i);
                    paint.setAlpha(Math.round(20.4f * min2));
                    canvas.drawCircle(0.0f, 0.0f, 1.4f, paint);
                    paint.setAlpha(Math.round(min2 * 255.0f));
                    canvas.drawPath(this.d, paint);
                    canvas.restoreToCount(save);
                }
            }
        }
    }

    public final boolean d() {
        return !this.a.isEmpty();
    }

    public final float e(float f2, float f3) {
        return jl4.z(f3, f2, this.b.nextFloat(), f2);
    }

    public final void f() {
        this.a.clear();
        float f2 = an.p;
        for (int i = 0; i < 48; i++) {
            int i2 = -1;
            while (i2 <= 1) {
                pze pzeVar = this;
                oze a = pzeVar.a(0.0f, (this.e(-3.0f, 3.0f) * f2) + 0.0f, this.e(-0.6f, 0.6f) + (i2 < 0 ? 3.1415927f : 0.0f), this.e(150.0f, 310.0f) * f2, this.e(1.3f, 3.2f) * f2, this.e(0.65f, 1.05f), 1.8f);
                a.k = -6562049;
                a.l = pzeVar.e(0.3f, 1.0f);
                a.j = (-i) * 0.006f;
                i2 += 2;
                this = pzeVar;
            }
        }
    }

    public final void g(float f2, float f3) {
        float f4 = an.p;
        a(f2, f3, e(0.0f, 6.2831855f), e(0.0f, 28.0f) * f4, e(1.5f, 3.5f) * f4, e(0.35f, 0.6f), 2.0f);
    }
}
