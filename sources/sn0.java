// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ tn0 d;

    public sn0(tn0 tn0Var) {
        this.d = tn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        tn0 tn0Var = this.d;
        Paint paint = tn0Var.w;
        if (tn0Var.f == null) {
            tn0Var.f = new Bitmap[2];
            tn0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? tn0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = tn0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || tn0Var.f[i2].getWidth() != i) && (bitmap = tn0Var.f[i2]) != null)) {
                bitmap.recycle();
                tn0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = tn0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    tn0Var.i[i2] = new Canvas(tn0Var.f[i2]);
                    tn0Var.i[i2].scale(i / tn0Var.e[i2].getWidth(), i3 / tn0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = tn0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(fqd.u0(fqd.X5, tn0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(q28.d4);
            Utilities.stackBlurBitmap(tn0Var.e[i2], 15);
            Canvas canvas = tn0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(tn0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        an.h3(new f00(this, (byte) 14));
    }
}
