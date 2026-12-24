// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uja {
    public final tja[] a = new tja[vu8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final t55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public uja() {
        int i = 0;
        while (true) {
            tja[] tjaVarArr = this.a;
            if (i >= tjaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new t55();
                this.f = xw7.E1;
                this.i = 1.0f;
                cp7.o0.put(new sja(this), Boolean.TRUE);
                return;
            }
            tjaVarArr[i] = new tja();
            i++;
        }
    }

    public static boolean d(tja tjaVar) {
        Bitmap bitmap;
        return (!tjaVar.j || (bitmap = tjaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        t55 t55Var;
        int i2;
        tja i3 = i(i);
        boolean d = d(i3);
        t55 t55Var2 = i3.b;
        u55 u55Var = i3.c;
        u55 u55Var2 = i3.d;
        if (d) {
            b(i3);
            t55Var = t55Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            t55Var = u55Var;
        } else {
            u55Var2.a(fp2.l(i2, u55Var.b));
            t55Var = u55Var2;
        }
        t55Var.d(paint, f, f2, f3, f4, t55Var == t55Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(tja tjaVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = tjaVar.i;
        Paint paint = tjaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = tjaVar.l;
        int i3 = this.j;
        if (i2 == i3 && tjaVar.m == generationId && tjaVar.n != null) {
            return;
        }
        tjaVar.l = i3;
        tjaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = tjaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || tjaVar.n.getHeight() != max2) {
            tjaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            tjaVar.o = new Canvas(tjaVar.n);
            tjaVar.b.b(tjaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(xw7.d4);
        paint.setXfermode(this.d);
        Bitmap bitmap4 = this.h;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && Build.VERSION.SDK_INT >= 26) {
                Bitmap.Config config2 = bitmap5.getConfig();
                config = Bitmap.Config.HARDWARE;
            }
            bitmap = this.h;
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                tjaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            tjaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || tjaVar == this.a[2]) {
            }
            tjaVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        tjaVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = bm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        tja i3 = i(i);
        float[] array = colorMatrix != null ? colorMatrix.getArray() : null;
        i3.k = i2 / 255.0f;
        if (Arrays.equals(array, i3.a)) {
            return;
        }
        i3.a = array != null ? (float[]) array.clone() : null;
        i3.j = colorMatrix != null;
        i3.e.setColorFilter(colorMatrix != null ? new ColorMatrixColorFilter(colorMatrix) : null);
        i3.l = -1;
    }

    public final void g(int i, Bitmap bitmap, s55 s55Var) {
        tja i2 = i(i);
        i2.h = s55Var;
        t55 t55Var = i2.b;
        if (s55Var == null) {
            s55Var = t55.s;
        }
        t55Var.d = s55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, s55 s55Var) {
        for (int i : vu8.G(3)) {
            g(i, bitmap, s55Var);
        }
    }

    public final tja i(int i) {
        return this.a[vu8.F(i)];
    }
}
