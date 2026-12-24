// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class em0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ fm0 d;

    public em0(fm0 fm0Var) {
        this.d = fm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        fm0 fm0Var = this.d;
        Paint paint = fm0Var.w;
        if (fm0Var.f == null) {
            fm0Var.f = new Bitmap[2];
            fm0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? fm0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = fm0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || fm0Var.f[i2].getWidth() != i) && (bitmap = fm0Var.f[i2]) != null)) {
                bitmap.recycle();
                fm0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = fm0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    fm0Var.i[i2] = new Canvas(fm0Var.f[i2]);
                    fm0Var.i[i2].scale(i / fm0Var.e[i2].getWidth(), i3 / fm0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = fm0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(p0c.u0(p0c.X5, fm0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(xw7.d4);
            Utilities.stackBlurBitmap(fm0Var.e[i2], 15);
            Canvas canvas = fm0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(fm0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        bm.g3(new vz(this, (byte) 13));
    }
}
