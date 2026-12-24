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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mra {
    public final lra[] a = new lra[j19.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final gb5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public mra() {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.a;
            if (i >= lraVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new gb5();
                this.f = j38.E1;
                this.i = 1.0f;
                dv7.o0.put(new kra(this), Boolean.TRUE);
                return;
            }
            lraVarArr[i] = new lra();
            i++;
        }
    }

    public static boolean d(lra lraVar) {
        Bitmap bitmap;
        return (!lraVar.j || (bitmap = lraVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        gb5 gb5Var;
        int i2;
        lra i3 = i(i);
        boolean d = d(i3);
        gb5 gb5Var2 = i3.b;
        hb5 hb5Var = i3.c;
        hb5 hb5Var2 = i3.d;
        if (d) {
            b(i3);
            gb5Var = gb5Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            gb5Var = hb5Var;
        } else {
            hb5Var2.a(or2.l(i2, hb5Var.b));
            gb5Var = hb5Var2;
        }
        gb5Var.f(paint, f, f2, f3, f4, gb5Var == gb5Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(lra lraVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = lraVar.i;
        Paint paint = lraVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = lraVar.l;
        int i3 = this.j;
        if (i2 == i3 && lraVar.m == generationId && lraVar.n != null) {
            return;
        }
        lraVar.l = i3;
        lraVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = lraVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || lraVar.n.getHeight() != max2) {
            lraVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            lraVar.o = new Canvas(lraVar.n);
            lraVar.b.b(lraVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(j38.d4);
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
                lraVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            lraVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || lraVar == this.a[2]) {
            }
            lraVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        lraVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = cn.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        lra i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, fb5 fb5Var) {
        lra i2 = i(i);
        i2.h = fb5Var;
        gb5 gb5Var = i2.b;
        if (fb5Var == null) {
            fb5Var = gb5.s;
        }
        gb5Var.d = fb5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, fb5 fb5Var) {
        for (int i : j19.G(3)) {
            g(i, bitmap, fb5Var);
        }
    }

    public final lra i(int i) {
        return this.a[j19.F(i)];
    }
}
