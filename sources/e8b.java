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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e8b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public jac l;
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
    public e8b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new d8b(this));
        }
        int M = am.M(10.0f);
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
        paint.setColor(jwb.r1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT < 29) {
            this.l = null;
            this.m = null;
            return;
        }
        jac jacVar = new jac(i2);
        this.l = jacVar;
        float width = createBitmap.getWidth();
        float height = createBitmap.getHeight();
        for (int i5 = 0; i5 < jacVar.b; i5++) {
            jac.d((float[]) jacVar.d, i5, 0.0f, 0.0f, width, height);
        }
        this.m = t4.a(createBitmap);
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (ae6.e(131072)) {
            int i2 = this.j;
            ArrayList arrayList = this.b;
            int min = Math.min(i2, arrayList.size());
            float f2 = 2.0f;
            if (this.l != null) {
                Bitmap bitmap = this.d;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                for (int i3 = 0; i3 < min; i3++) {
                    d8b d8bVar = (d8b) arrayList.get(i3);
                    float f3 = d8bVar.i * d8bVar.e * f;
                    float f4 = (width / 2.0f) * f3;
                    float f5 = (height / 2.0f) * f3;
                    jac jacVar = this.l;
                    float f6 = d8bVar.a;
                    float f7 = d8bVar.b;
                    jac.d((float[]) jacVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                    this.l.s(i3, vo2.o(i, (int) (Utilities.l(d8bVar.h * f) * 255.0f)));
                }
                t4.c(canvas, this.l, min, this.m);
            } else {
                if (this.e != i) {
                    this.e = i;
                    this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
                int i4 = 0;
                while (i4 < min) {
                    d8b d8bVar2 = (d8b) arrayList.get(i4);
                    float f8 = d8bVar2.h * f;
                    e8b e8bVar = d8bVar2.j;
                    Paint paint = e8bVar.f;
                    Rect rect = e8bVar.g;
                    Bitmap bitmap2 = e8bVar.d;
                    paint.setAlpha((int) (f8 * 255.0f));
                    float f9 = f2;
                    rect.set((int) kq1.h((bitmap2.getWidth() / f2) * d8bVar2.i, d8bVar2.e, f8, d8bVar2.a), (int) kq1.h((bitmap2.getHeight() / f2) * d8bVar2.i, d8bVar2.e, f8, d8bVar2.b), (int) j10.x((bitmap2.getWidth() / f2) * d8bVar2.i, d8bVar2.e, f8, d8bVar2.a), (int) j10.x((bitmap2.getHeight() / f9) * d8bVar2.i, d8bVar2.e, f8, d8bVar2.b));
                    canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                    i4++;
                    f2 = f9;
                }
            }
            this.k = false;
        }
    }

    public final void c(d8b d8bVar, long j, boolean z) {
        d8bVar.f = j;
        mcd mcdVar = Utilities.c;
        long X1 = (long) (am.X1(mcdVar.nextFloat(), 500, 2500) * this.i);
        d8bVar.g = X1;
        if (z) {
            d8bVar.f -= (long) (Utilities.l(mcdVar.nextFloat()) * X1);
        }
        RectF rectF = this.c;
        d8bVar.a = am.U1(rectF.left, rectF.right, mcdVar.nextFloat());
        d8bVar.b = am.U1(rectF.top, rectF.bottom, mcdVar.nextFloat());
        if (this.a == 0) {
            d8bVar.c = am.M(am.U1(-7.0f, -18.0f, mcdVar.nextFloat()));
            d8bVar.d = am.M(am.U1(-2.0f, 2.0f, mcdVar.nextFloat()));
        } else {
            d8bVar.c = rectF.centerX() - d8bVar.a;
            d8bVar.d = rectF.centerY() - d8bVar.b;
            float M = am.M(am.U1(1.0f, 4.0f, mcdVar.nextFloat()));
            float f = d8bVar.c;
            float f2 = d8bVar.d;
            float sqrt = M / ((float) Math.sqrt((f2 * f2) + (f * f)));
            d8bVar.c *= sqrt;
            d8bVar.d *= sqrt;
        }
        d8bVar.i = am.U1(0.4f, 1.0f, mcdVar.nextFloat());
        d8bVar.e = am.U1(0.8f, 1.2f, mcdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        if (ae6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (Math.min(this.o - currentTimeMillis, 16L) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                d8b d8bVar = (d8b) arrayList.get(i);
                long j = d8bVar.g;
                float f = j <= 0 ? 2.0f : (currentTimeMillis - d8bVar.f) / j;
                if (f > 1.0f) {
                    c(d8bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                d8bVar.a = (d8bVar.c * min) + d8bVar.a;
                d8bVar.b = (d8bVar.d * min) + d8bVar.b;
                float f2 = 4.0f * f;
                d8bVar.h = f2 - (f * f2);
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
            d8b d8bVar = (d8b) arrayList.get(i);
            if (!this.c.contains((int) d8bVar.a, (int) d8bVar.b)) {
                c(d8bVar, currentTimeMillis, this.k);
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
