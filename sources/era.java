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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class era {
    public final dra[] a = new dra[g19.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final ab5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public era() {
        int i = 0;
        while (true) {
            dra[] draVarArr = this.a;
            if (i >= draVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new ab5();
                this.f = e38.E1;
                this.i = 1.0f;
                zu7.o0.put(new cra(this), Boolean.TRUE);
                return;
            }
            draVarArr[i] = new dra();
            i++;
        }
    }

    public static boolean d(dra draVar) {
        Bitmap bitmap;
        return (!draVar.j || (bitmap = draVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        ab5 ab5Var;
        int i2;
        dra i3 = i(i);
        boolean d = d(i3);
        ab5 ab5Var2 = i3.b;
        bb5 bb5Var = i3.c;
        bb5 bb5Var2 = i3.d;
        if (d) {
            b(i3);
            ab5Var = ab5Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            ab5Var = bb5Var;
        } else {
            bb5Var2.a(gr2.l(i2, bb5Var.b));
            ab5Var = bb5Var2;
        }
        ab5Var.e(paint, f, f2, f3, f4, ab5Var == ab5Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(dra draVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = draVar.i;
        Paint paint = draVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = draVar.l;
        int i3 = this.j;
        if (i2 == i3 && draVar.m == generationId && draVar.n != null) {
            return;
        }
        draVar.l = i3;
        draVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = draVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || draVar.n.getHeight() != max2) {
            draVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            draVar.o = new Canvas(draVar.n);
            draVar.b.b(draVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(e38.d4);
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
                draVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            draVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || draVar == this.a[2]) {
            }
            draVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        draVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = an.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        dra i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, za5 za5Var) {
        dra i2 = i(i);
        i2.h = za5Var;
        ab5 ab5Var = i2.b;
        if (za5Var == null) {
            za5Var = ab5.s;
        }
        ab5Var.d = za5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, za5 za5Var) {
        for (int i : g19.G(3)) {
            g(i, bitmap, za5Var);
        }
    }

    public final dra i(int i) {
        return this.a[g19.F(i)];
    }
}
