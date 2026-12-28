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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bha {
    public final aha[] a = new aha[vs8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final y65 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public bha() {
        int i = 0;
        while (true) {
            aha[] ahaVarArr = this.a;
            if (i >= ahaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new y65();
                this.f = yv7.E1;
                this.i = 1.0f;
                wn7.o0.put(new zga(this), Boolean.TRUE);
                return;
            }
            ahaVarArr[i] = new aha();
            i++;
        }
    }

    public static boolean d(aha ahaVar) {
        Bitmap bitmap;
        return (!ahaVar.j || (bitmap = ahaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        y65 y65Var;
        int i2;
        aha i3 = i(i);
        boolean d = d(i3);
        y65 y65Var2 = i3.b;
        z65 z65Var = i3.c;
        z65 z65Var2 = i3.d;
        if (d) {
            b(i3);
            y65Var = y65Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            y65Var = z65Var;
        } else {
            z65Var2.a(ro2.l(i2, z65Var.b));
            y65Var = z65Var2;
        }
        y65Var.g(paint, f, f2, f3, f4, y65Var == y65Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(aha ahaVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = ahaVar.i;
        Paint paint = ahaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = ahaVar.l;
        int i3 = this.j;
        if (i2 == i3 && ahaVar.m == generationId && ahaVar.n != null) {
            return;
        }
        ahaVar.l = i3;
        ahaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = ahaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || ahaVar.n.getHeight() != max2) {
            ahaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            ahaVar.o = new Canvas(ahaVar.n);
            ahaVar.b.b(ahaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(yv7.d4);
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
                ahaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            ahaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || ahaVar == this.a[2]) {
            }
            ahaVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        ahaVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = nm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        aha i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, x65 x65Var) {
        aha i2 = i(i);
        i2.h = x65Var;
        y65 y65Var = i2.b;
        if (x65Var == null) {
            x65Var = y65.s;
        }
        y65Var.d = x65Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, x65 x65Var) {
        for (int i : vs8.G(3)) {
            g(i, bitmap, x65Var);
        }
    }

    public final aha i(int i) {
        return this.a[vs8.F(i)];
    }
}
