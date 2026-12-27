// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class iib {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public s4e l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    /* JADX WARN: Multi-variable type inference failed */
    public iib(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new hib(this));
        }
        int M = an.M(10.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        this.d = createBitmap;
        Path path = new Path();
        float f = M >> 1;
        int i4 = (int) (0.85f * f);
        path.moveTo(0.0f, f);
        float f2 = i4;
        path.lineTo(f2, f2);
        path.lineTo(f, 0.0f);
        float f3 = M - i4;
        path.lineTo(f3, f2);
        float f4 = M;
        path.lineTo(f4, f);
        path.lineTo(f3, f3);
        path.lineTo(f, f4);
        path.lineTo(f2, f3);
        path.lineTo(0.0f, f);
        path.close();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(fqd.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT < 29) {
            this.l = null;
            this.m = null;
            return;
        }
        s4e s4eVar = new s4e(i2);
        this.l = s4eVar;
        float width = createBitmap.getWidth();
        float height = createBitmap.getHeight();
        for (int i5 = 0; i5 < s4eVar.b; i5++) {
            s4e.d(0.0f, 0.0f, width, height, i5, (float[]) s4eVar.d);
        }
        this.m = t4.a(createBitmap);
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (gl6.e(131072)) {
            int i2 = this.j;
            ArrayList arrayList = this.b;
            int min = Math.min(i2, arrayList.size());
            float f2 = 2.0f;
            if (this.l != null) {
                Bitmap bitmap = this.d;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                for (int i3 = 0; i3 < min; i3++) {
                    hib hibVar = (hib) arrayList.get(i3);
                    float f3 = hibVar.i * hibVar.e * f;
                    float f4 = (width / 2.0f) * f3;
                    float f5 = (height / 2.0f) * f3;
                    s4e s4eVar = this.l;
                    float f6 = hibVar.a;
                    float f7 = hibVar.b;
                    s4e.d(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) s4eVar.c);
                    this.l.t(i3, fr2.p(i, (int) (Utilities.l(hibVar.h * f) * 255.0f)));
                }
                t4.b(canvas, this.l, min, this.m);
            } else {
                if (this.e != i) {
                    this.e = i;
                    this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
                int i4 = 0;
                while (i4 < min) {
                    hib hibVar2 = (hib) arrayList.get(i4);
                    float f8 = hibVar2.h * f;
                    iib iibVar = hibVar2.j;
                    Paint paint = iibVar.f;
                    Rect rect = iibVar.g;
                    Bitmap bitmap2 = iibVar.d;
                    paint.setAlpha((int) (f8 * 255.0f));
                    float f9 = f2;
                    rect.set((int) wr1.f((bitmap2.getWidth() / f2) * hibVar2.i, hibVar2.e, f8, hibVar2.a), (int) wr1.f((bitmap2.getHeight() / f2) * hibVar2.i, hibVar2.e, f8, hibVar2.b), (int) w50.y((bitmap2.getWidth() / f2) * hibVar2.i, hibVar2.e, f8, hibVar2.a), (int) w50.y((bitmap2.getHeight() / f9) * hibVar2.i, hibVar2.e, f8, hibVar2.b));
                    canvas.drawBitmap(bitmap2, (Rect) null, rect, iibVar.f);
                    i4++;
                    f2 = f9;
                }
            }
            this.k = false;
        }
    }

    public final void c(hib hibVar, long j, boolean z) {
        hibVar.f = j;
        i9f i9fVar = Utilities.c;
        long Y1 = (long) (an.Y1(i9fVar.nextFloat(), 500, 2500) * this.i);
        hibVar.g = Y1;
        if (z) {
            hibVar.f -= (long) (Utilities.l(i9fVar.nextFloat()) * Y1);
        }
        RectF rectF = this.c;
        hibVar.a = an.V1(rectF.left, rectF.right, i9fVar.nextFloat());
        hibVar.b = an.V1(rectF.top, rectF.bottom, i9fVar.nextFloat());
        if (this.a == 0) {
            hibVar.c = an.M(an.V1(-7.0f, -18.0f, i9fVar.nextFloat()));
            hibVar.d = an.M(an.V1(-2.0f, 2.0f, i9fVar.nextFloat()));
        } else {
            hibVar.c = rectF.centerX() - hibVar.a;
            hibVar.d = rectF.centerY() - hibVar.b;
            float M = an.M(an.V1(1.0f, 4.0f, i9fVar.nextFloat()));
            float f = hibVar.c;
            float f2 = hibVar.d;
            float sqrt = M / ((float) Math.sqrt((f2 * f2) + (f * f)));
            hibVar.c *= sqrt;
            hibVar.d *= sqrt;
        }
        hibVar.i = an.V1(0.4f, 1.0f, i9fVar.nextFloat());
        hibVar.e = an.V1(0.8f, 1.2f, i9fVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        if (gl6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (Math.min(this.o - currentTimeMillis, 16L) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                hib hibVar = (hib) arrayList.get(i);
                long j = hibVar.g;
                float f = j <= 0 ? 2.0f : (currentTimeMillis - hibVar.f) / j;
                if (f > 1.0f) {
                    c(hibVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                hibVar.a = (hibVar.c * min) + hibVar.a;
                hibVar.b = (hibVar.d * min) + hibVar.b;
                float f2 = 4.0f * f;
                hibVar.h = f2 - (f * f2);
                i++;
            }
            this.o = currentTimeMillis;
            long j2 = this.n;
            if (j2 == 0 || j2 - currentTimeMillis >= 66) {
                this.n = currentTimeMillis;
                return true;
            }
        }
        return false;
    }

    public final void e() {
        if (this.a != 2) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            hib hibVar = (hib) arrayList.get(i);
            if (!this.c.contains((int) hibVar.a, (int) hibVar.b)) {
                c(hibVar, currentTimeMillis, this.k);
            }
            i++;
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.c.set(i, i2, i3, i4);
        e();
    }

    public final void g(RectF rectF) {
        this.c.set(rectF);
        e();
    }
}
