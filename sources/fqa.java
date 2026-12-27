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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fqa {
    public final eqa[] a = new eqa[g09.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final za5 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public fqa() {
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.a;
            if (i >= eqaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new za5();
                this.f = q28.E1;
                this.i = 1.0f;
                lu7.o0.put(new dqa(this), Boolean.TRUE);
                return;
            }
            eqaVarArr[i] = new eqa();
            i++;
        }
    }

    public static boolean d(eqa eqaVar) {
        Bitmap bitmap;
        return (!eqaVar.j || (bitmap = eqaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        za5 za5Var;
        int i2;
        eqa i3 = i(i);
        boolean d = d(i3);
        za5 za5Var2 = i3.b;
        ab5 ab5Var = i3.c;
        ab5 ab5Var2 = i3.d;
        if (d) {
            b(i3);
            za5Var = za5Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            za5Var = ab5Var;
        } else {
            ab5Var2.a(fr2.l(i2, ab5Var.b));
            za5Var = ab5Var2;
        }
        za5Var.e(paint, f, f2, f3, f4, za5Var == za5Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(eqa eqaVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = eqaVar.i;
        Paint paint = eqaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = eqaVar.l;
        int i3 = this.j;
        if (i2 == i3 && eqaVar.m == generationId && eqaVar.n != null) {
            return;
        }
        eqaVar.l = i3;
        eqaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = eqaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || eqaVar.n.getHeight() != max2) {
            eqaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            eqaVar.o = new Canvas(eqaVar.n);
            eqaVar.b.b(eqaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(q28.d4);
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
                eqaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            eqaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || eqaVar == this.a[2]) {
            }
            eqaVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        eqaVar.o.drawBitmap(bitmap2, rect22, rect, paint);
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
        eqa i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, ya5 ya5Var) {
        eqa i2 = i(i);
        i2.h = ya5Var;
        za5 za5Var = i2.b;
        if (ya5Var == null) {
            ya5Var = za5.s;
        }
        za5Var.d = ya5Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, ya5 ya5Var) {
        for (int i : g09.G(3)) {
            g(i, bitmap, ya5Var);
        }
    }

    public final eqa i(int i) {
        return this.a[g09.F(i)];
    }
}
