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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sha {
    public final rha[] a = new rha[zs8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final f55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public sha() {
        int i = 0;
        while (true) {
            rha[] rhaVarArr = this.a;
            if (i >= rhaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new f55();
                this.f = ov7.E1;
                this.i = 1.0f;
                un7.o0.put(new qha(this), Boolean.TRUE);
                return;
            }
            rhaVarArr[i] = new rha();
            i++;
        }
    }

    public static boolean d(rha rhaVar) {
        Bitmap bitmap;
        return (!rhaVar.j || (bitmap = rhaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        f55 f55Var;
        int i2;
        rha i3 = i(i);
        boolean d = d(i3);
        f55 f55Var2 = i3.b;
        g55 g55Var = i3.c;
        g55 g55Var2 = i3.d;
        if (d) {
            b(i3);
            f55Var = f55Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            f55Var = g55Var;
        } else {
            g55Var2.a(hp2.k(i2, g55Var.b));
            f55Var = g55Var2;
        }
        f55Var.t(paint, f, f2, f3, f4, f55Var == f55Var2 ? i3.k * f5 : f5);
    }

    public final void b(rha rhaVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = rhaVar.i;
        Paint paint = rhaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i = rhaVar.l;
        int i2 = this.j;
        if (i == i2 && rhaVar.m == generationId && rhaVar.n != null) {
            return;
        }
        rhaVar.l = i2;
        rhaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = rhaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || rhaVar.n.getHeight() != max2) {
            rhaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            rhaVar.o = new Canvas(rhaVar.n);
            rhaVar.b.c(rhaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(ov7.d4);
        paint.setXfermode(this.d);
        Bitmap bitmap4 = this.h;
        Bitmap bitmap5 = (bitmap4 == null || bitmap4.isRecycled() || ((bitmap = this.h) != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE)) ? null : this.h;
        Rect rect2 = this.b;
        if (bitmap5 != null) {
            rect2.set(0, 0, bitmap5.getWidth(), bitmap5.getHeight());
            rhaVar.o.drawBitmap(bitmap5, rect2, rect, paint);
            paint.setXfermode(null);
            paint.setAlpha(Math.round(this.i * 255.0f));
        }
        rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        rhaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
        paint.setXfermode(null);
        int i3 = this.g;
        if (i3 == 0 || rhaVar == this.a[2]) {
            return;
        }
        rhaVar.o.drawColor(i3);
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
        rha i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, e55 e55Var) {
        rha i2 = i(i);
        i2.h = e55Var;
        f55 f55Var = i2.b;
        if (e55Var == null) {
            e55Var = f55.x;
        }
        f55Var.d = e55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, e55 e55Var) {
        for (int i : zs8.G(3)) {
            g(i, bitmap, e55Var);
        }
    }

    public final rha i(int i) {
        return this.a[zs8.F(i)];
    }
}
