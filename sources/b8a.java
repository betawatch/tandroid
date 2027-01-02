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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b8a {
    public final a8a[] a = new a8a[qm8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final j25 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public b8a() {
        int i = 0;
        while (true) {
            a8a[] a8aVarArr = this.a;
            if (i >= a8aVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new j25();
                this.f = jq7.E1;
                this.i = 1.0f;
                gi7.o0.put(new z7a(this), Boolean.TRUE);
                return;
            }
            a8aVarArr[i] = new a8a();
            i++;
        }
    }

    public static boolean d(a8a a8aVar) {
        Bitmap bitmap;
        return (!a8aVar.j || (bitmap = a8aVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        j25 j25Var;
        int i2;
        a8a i3 = i(i);
        boolean d = d(i3);
        j25 j25Var2 = i3.b;
        k25 k25Var = i3.c;
        k25 k25Var2 = i3.d;
        if (d) {
            b(i3);
            j25Var = j25Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            j25Var = k25Var;
        } else {
            k25Var2.a(im2.l(i2, k25Var.b));
            j25Var = k25Var2;
        }
        j25Var.d(paint, f, f2, f3, f4, j25Var == j25Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(a8a a8aVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = a8aVar.i;
        Paint paint = a8aVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = a8aVar.l;
        int i3 = this.j;
        if (i2 == i3 && a8aVar.m == generationId && a8aVar.n != null) {
            return;
        }
        a8aVar.l = i3;
        a8aVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = a8aVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || a8aVar.n.getHeight() != max2) {
            a8aVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            a8aVar.o = new Canvas(a8aVar.n);
            a8aVar.b.b(a8aVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(jq7.d4);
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
                a8aVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            a8aVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || a8aVar == this.a[2]) {
            }
            a8aVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        a8aVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = pm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        a8a i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, i25 i25Var) {
        a8a i2 = i(i);
        i2.h = i25Var;
        j25 j25Var = i2.b;
        if (i25Var == null) {
            i25Var = j25.s;
        }
        j25Var.d = i25Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, i25 i25Var) {
        for (int i : qm8.G(3)) {
            g(i, bitmap, i25Var);
        }
    }

    public final a8a i(int i) {
        return this.a[qm8.F(i)];
    }
}
