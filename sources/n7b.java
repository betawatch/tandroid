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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n7b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public v9c l;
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
    public n7b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new m7b(this));
        }
        int M = ul.M(10.0f);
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
        paint.setColor(svb.r1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT < 29) {
            this.l = null;
            this.m = null;
            return;
        }
        v9c v9cVar = new v9c(i2);
        this.l = v9cVar;
        float width = createBitmap.getWidth();
        float height = createBitmap.getHeight();
        for (int i5 = 0; i5 < v9cVar.b; i5++) {
            v9c.d((float[]) v9cVar.d, i5, 0.0f, 0.0f, width, height);
        }
        this.m = t4.a(createBitmap);
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (wc6.e(131072)) {
            int i2 = this.j;
            ArrayList arrayList = this.b;
            int min = Math.min(i2, arrayList.size());
            float f2 = 2.0f;
            if (this.l != null) {
                Bitmap bitmap = this.d;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                for (int i3 = 0; i3 < min; i3++) {
                    m7b m7bVar = (m7b) arrayList.get(i3);
                    float f3 = m7bVar.i * m7bVar.e * f;
                    float f4 = (width / 2.0f) * f3;
                    float f5 = (height / 2.0f) * f3;
                    v9c v9cVar = this.l;
                    float f6 = m7bVar.a;
                    float f7 = m7bVar.b;
                    v9c.d((float[]) v9cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                    this.l.s(i3, qo2.o(i, (int) (Utilities.l(m7bVar.h * f) * 255.0f)));
                }
                t4.c(canvas, this.l, min, this.m);
            } else {
                if (this.e != i) {
                    this.e = i;
                    this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
                int i4 = 0;
                while (i4 < min) {
                    m7b m7bVar2 = (m7b) arrayList.get(i4);
                    float f8 = m7bVar2.h * f;
                    n7b n7bVar = m7bVar2.j;
                    Paint paint = n7bVar.f;
                    Rect rect = n7bVar.g;
                    Bitmap bitmap2 = n7bVar.d;
                    paint.setAlpha((int) (f8 * 255.0f));
                    float f9 = f2;
                    rect.set((int) iq1.h((bitmap2.getWidth() / f2) * m7bVar2.i, m7bVar2.e, f8, m7bVar2.a), (int) iq1.h((bitmap2.getHeight() / f2) * m7bVar2.i, m7bVar2.e, f8, m7bVar2.b), (int) f10.x((bitmap2.getWidth() / f2) * m7bVar2.i, m7bVar2.e, f8, m7bVar2.a), (int) f10.x((bitmap2.getHeight() / f9) * m7bVar2.i, m7bVar2.e, f8, m7bVar2.b));
                    canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                    i4++;
                    f2 = f9;
                }
            }
            this.k = false;
        }
    }

    public final void c(m7b m7bVar, long j, boolean z) {
        m7bVar.f = j;
        bcd bcdVar = Utilities.c;
        long W1 = (long) (ul.W1(bcdVar.nextFloat(), 500, 2500) * this.i);
        m7bVar.g = W1;
        if (z) {
            m7bVar.f -= (long) (Utilities.l(bcdVar.nextFloat()) * W1);
        }
        RectF rectF = this.c;
        m7bVar.a = ul.T1(rectF.left, rectF.right, bcdVar.nextFloat());
        m7bVar.b = ul.T1(rectF.top, rectF.bottom, bcdVar.nextFloat());
        if (this.a == 0) {
            m7bVar.c = ul.M(ul.T1(-7.0f, -18.0f, bcdVar.nextFloat()));
            m7bVar.d = ul.M(ul.T1(-2.0f, 2.0f, bcdVar.nextFloat()));
        } else {
            m7bVar.c = rectF.centerX() - m7bVar.a;
            m7bVar.d = rectF.centerY() - m7bVar.b;
            float M = ul.M(ul.T1(1.0f, 4.0f, bcdVar.nextFloat()));
            float f = m7bVar.c;
            float f2 = m7bVar.d;
            float sqrt = M / ((float) Math.sqrt((f2 * f2) + (f * f)));
            m7bVar.c *= sqrt;
            m7bVar.d *= sqrt;
        }
        m7bVar.i = ul.T1(0.4f, 1.0f, bcdVar.nextFloat());
        m7bVar.e = ul.T1(0.8f, 1.2f, bcdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        if (wc6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (Math.min(this.o - currentTimeMillis, 16L) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                m7b m7bVar = (m7b) arrayList.get(i);
                long j = m7bVar.g;
                float f = j <= 0 ? 2.0f : (currentTimeMillis - m7bVar.f) / j;
                if (f > 1.0f) {
                    c(m7bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                m7bVar.a = (m7bVar.c * min) + m7bVar.a;
                m7bVar.b = (m7bVar.d * min) + m7bVar.b;
                float f2 = 4.0f * f;
                m7bVar.h = f2 - (f * f2);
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
            m7b m7bVar = (m7b) arrayList.get(i);
            if (!this.c.contains((int) m7bVar.a, (int) m7bVar.b)) {
                c(m7bVar, currentTimeMillis, this.k);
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
