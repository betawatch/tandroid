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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oca {
    public final nca[] a = new nca[qp8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final f45 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public oca() {
        int i = 0;
        while (true) {
            nca[] ncaVarArr = this.a;
            if (i >= ncaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new f45();
                this.f = ws7.E1;
                this.i = 1.0f;
                vk7.o0.put(new mca(this), Boolean.TRUE);
                return;
            }
            ncaVarArr[i] = new nca();
            i++;
        }
    }

    public static boolean d(nca ncaVar) {
        Bitmap bitmap;
        return (!ncaVar.j || (bitmap = ncaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        f45 f45Var;
        int i2;
        nca i3 = i(i);
        boolean d = d(i3);
        f45 f45Var2 = i3.b;
        g45 g45Var = i3.c;
        g45 g45Var2 = i3.d;
        if (d) {
            b(i3);
            f45Var = f45Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            f45Var = g45Var;
        } else {
            g45Var2.a(en2.l(i2, g45Var.b));
            f45Var = g45Var2;
        }
        f45Var.d(paint, f, f2, f3, f4, f45Var == f45Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(nca ncaVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = ncaVar.i;
        Paint paint = ncaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = ncaVar.l;
        int i3 = this.j;
        if (i2 == i3 && ncaVar.m == generationId && ncaVar.n != null) {
            return;
        }
        ncaVar.l = i3;
        ncaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = ncaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || ncaVar.n.getHeight() != max2) {
            ncaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            ncaVar.o = new Canvas(ncaVar.n);
            ncaVar.b.b(ncaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(ws7.d4);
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
                ncaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            ncaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || ncaVar == this.a[2]) {
            }
            ncaVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        ncaVar.o.drawBitmap(bitmap2, rect22, rect, paint);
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
        nca i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, e45 e45Var) {
        nca i2 = i(i);
        i2.h = e45Var;
        f45 f45Var = i2.b;
        if (e45Var == null) {
            e45Var = f45.s;
        }
        f45Var.d = e45Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, e45 e45Var) {
        for (int i : qp8.G(3)) {
            g(i, bitmap, e45Var);
        }
    }

    public final nca i(int i) {
        return this.a[qp8.F(i)];
    }
}
